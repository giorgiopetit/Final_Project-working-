# Final Project Starter

An importable Eclipse Java project scaffold for CS1. It includes a small `main` class and a planning checklist; it does not assume a project topic or supply assignment solutions.

## Project layout

- `EclipseWorkSpace/FinalProject/FinalProject.java` — starter class in the default package, following the class setup guide.
- `EclipseWorkSpace/FinalProject/.project` and `.classpath` — Eclipse project metadata kept in Git so Eclipse can import the project.
- `Assignments/`, `Class Resources/`, and `Tech Docs/` — course material folders from the Git and GitHub Desktop guide.

## Open in Eclipse

1. In Eclipse, choose **File → Import → General → Existing Projects into Workspace**.
2. Choose the `EclipseWorkSpace/FinalProject` folder as the root directory and select **Finish**. Leave **Copy projects into workspace** unchecked so the tracked project stays in this repository.
3. In Package Explorer, open `FinalProject.java`. The package is intentionally blank.
4. Select **Run**. Eclipse saves and builds automatically; output appears in the Console.

If creating the project through **File → New → Java Project** instead, use the project name `FinalProject` (no spaces), select the installed Java SE 25 JDK, and choose **Use project folder as root for sources and class files** if that option is available.

## Build your project plan

Before replacing the starter output, fill in these decisions in this README:

- **Project goal:** What will the program help someone do?
- **User flow:** What does the user enter, and what should the program show or save?
- **Inputs and outputs:** List the data the program reads and produces.
- **First milestone:** Implement one small end-to-end behavior.
- **Next classes:** Add a class only when it has a clear responsibility; create each class with **File → New → Class** and the public `main` method only for the program entry point.
- **Checks:** Try normal, boundary, and invalid inputs. Use Eclipse's Problems and Console views to diagnose errors and warnings.

## Eclipse workflow from the course guides

- Create classes inside the selected project. Keep the package blank for the first class unless the assignment asks for packages.
- Select **public**, **public static void main(String[] args)** for the entry class, and **Generate comments** in the New Class dialog.
- Run with the toolbar or **Run → Run**. Use breakpoints and **Debug** to step through code and inspect variables.
- Format code with **Source → Format**. The cheat sheet also shows how to configure brace placement and Save Actions.
- Add changes in GitHub Desktop, write a short commit summary, commit locally, then push when you are ready to back them up.

## Git safety

`.gitignore` excludes compiled `.class` files and Eclipse workspace metadata while keeping `.project` and `.classpath` versioned. Keep coursework private when publishing class solutions, as the course Git guide recommends.
