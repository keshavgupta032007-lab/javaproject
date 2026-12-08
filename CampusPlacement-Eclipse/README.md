# Campus Placement Interview Scheduler — Eclipse edition

This Eclipse Java project contains all 14 original Java classes from CampusPlacement. The source files are unchanged and use the default package. It is a console-based, in-memory application; no database, Maven or external libraries are required.

## Import into Eclipse (macOS or Windows)

1. Extract the repository ZIP.
2. Open Eclipse IDE for Java Developers with JDK 17 or a compatible newer JDK configured.
3. Select File > Import > General > Existing Projects into Workspace.
4. Select the extracted CampusPlacement-Eclipse folder as the root directory.
5. Select CampusPlacement and click Finish.
6. Expand src > (default package), right-click Main.java > Run As > Java Application.
7. Enter menu choices in the Console. Choose 9 to exit.

If the JRE System Library is unbound, go to Eclipse Settings/Preferences > Java > Installed JREs and add a JDK. In project Properties > Java Build Path > Libraries, select an appropriate JRE, preferably JavaSE-17.

## Terminal alternative
From CampusPlacement-Eclipse:
```sh
mkdir -p bin
javac --release 17 -encoding UTF-8 -d bin src/*.java
java -cp bin Main
```

## Notes
- Application records are lost when the program exits.
- The original source is preserved in the repository's CampusPlacement folder.
- The Eclipse edition is isolated in a separate branch; no changes to main are needed.
- See the root README for features and sample inputs. Use a future date for interview slots.
