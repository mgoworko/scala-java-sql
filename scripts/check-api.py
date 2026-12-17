#!/usr/bin/env python3
"""Lists public members of the JDK's java.sql which this library doesn't have.

Run after `sbt compile`, with JAVA_HOME set to JDK 21. The exit code is 1 if something unexpected is missing.
"""
import os
import pathlib
import re
import subprocess
import sys

JAVAP = os.path.join(os.environ["JAVA_HOME"], "bin", "javap")
IGNORED = {
    # Deprecated or useless without a security manager
    "java.sql.SQLPermission",
    "java.sql.DriverManager.getLogStream",
    "java.sql.DriverManager.setLogStream",
    # Not public
    "java.sql.DriverInfo",
    # Inherited
    "java.sql.Date.setTime",
    "java.sql.Time.setTime",
    "java.sql.RowId.equals",
    "java.sql.RowId.hashCode",
    "java.sql.RowId.toString",
}


def members(arguments):
    output = subprocess.run([JAVAP, "-public", *arguments], capture_output=True, text=True, check=True).stdout
    result = set()
    for line in output.splitlines():
        line = re.sub(r"<[^()]*>(?=[ (,)\[.])", "", line.strip().rstrip(";"))
        match = re.match(r"public .*?([\w.$]+)\((.*?)\)", line)
        if match:
            result.add((match[1].split(".")[-1], re.sub(r"\s", "", match[2])))
        else:
            match = re.match(r"public (?:static )?(?:final )?[\w.\[\]$]+ (\w+)$", line)
            if match:
                result.add((match[1], None))
    return result


root = pathlib.Path(__file__).resolve().parent.parent
classes = next(p for p in root.glob("java-sql/native/target/scala-*/classes") if (p / "java/sql").exists())
listing = subprocess.run([JAVAP.replace("javap", "jimage"), "list", "--include", "/java.sql/java/sql/**",
                          os.path.join(os.environ["JAVA_HOME"], "lib", "modules")], capture_output=True, text=True, check=True).stdout
names = ["java.sql." + n for n in re.findall(r"^\s+java/sql/(\w+)\.class$", listing, re.M)]
names += ["javax.sql.DataSource", "javax.sql.CommonDataSource"]
if len(names) < 50:
    sys.exit("Could not list the classes of java.sql")
missing = []
checked = 0
for name in sorted(names):
    if name in IGNORED:
        continue
    path = classes / (name.replace(".", "/") + ".class")
    if not path.exists():
        missing.append(name)
        continue
    simple = name.split(".")[-1]
    ours = members([str(path)])
    companion = path.with_name(simple + "$.class")
    if companion.exists():
        ours |= members([str(companion)])
    ours_names = {n for n, _ in ours}
    for member, parameters in sorted(members([name]), key=str):
        checked += 1
        found = (member, parameters) in ours or (parameters is None and member in ours_names)
        if not found and f"{name}.{member}" not in IGNORED:
            missing.append(f"{name}.{member}" + ("" if parameters is None else f"({parameters})"))
print("\n".join(missing) or "Nothing is missing")
print(f"Checked {checked} members of {len(names)} classes", file=sys.stderr)
sys.exit(1 if missing else 0)
