# iFogSim2-fidelity
A Toolkit for Modeling and Simulation of Resource Management Techniques in Internet of Things, Edge and Fog Computing Environments with the following customizations:
* hardware state (e.g., CPU utilization, RAM usage) of real-world edge devices can be integrated into the simulation with periodic live updates


# How to Install and Run iFogSim2 in IntelliJ IDEA (with a Dev Container)

Setting up **iFogSim2** inside a Dev Container gives you a clean, repeatable environment so you do not have to install or juggle Java dependencies directly on your host machine. Follow the steps in order—starting outside the container in IntelliJ, then finishing the project setup inside the container.

---

## How to Install

### Part 1: Launch the Dev Container from IntelliJ (Host / Outside Dev Container)

1. **Start the container:** Open the project in IntelliJ IDEA (outside the Dev Container), right-click `.devcontainer/devcontainer.json` in the Project tool window, and select **Dev Containers -> Create Dev Container and Mount Sources**.
2. **Wait for setup to finish:** IntelliJ will build or pull the container environment, mount your source code into it, and run any container creation commands. Once the IDE reopens connected to the Dev Container, move on to Part 2.

### Part 2: Configure SDK, Libraries, and Modules (Inside Dev Container)

Once IntelliJ is running inside the Dev Container, open **Project Structure** (`Ctrl+Alt+Shift+S` on Windows/Linux, or `Cmd+;` on macOS) and complete these three checks:

1. **Select the Project SDK:**
   * Go to **Project Structure -> Project**.
   * Under **SDK**, choose one of the JDKs detected inside the Dev Container. This tells IntelliJ which Java compiler and runtime inside the container to use for your project.
2. **Verify the Libraries:**
   * Go to **Project Structure -> Libraries**.
   * Check that **`commons-math3-3.5`** and **`jars`** are listed here. These entries provide the external dependencies (including `commons-math3-3.5` and the JARs from your `jars` directory) that iFogSim2 and CloudSim need to compile and run. If either is missing, add it from your project's libraries/JARs folder before continuing.
3. **Configure the Module and Attach Libraries:**
   * Go to **Project Structure -> Modules**.
   * Open the module's **Sources** tab and select your **project root** as the module root. Verify your source folder, such as `src/main/java`, is recognized as a Sources Root so `.java` files compile properly). Also verify that `src/test/java` is marked as test sources root.
   * Open the module's **Dependencies** tab and make sure **`commons-math3-3.5`** and **`jars`** are added as module dependencies (for example, via **+ -> Library**), then click **Apply** and **OK**.

---

## How to Run an Example

### Classical iFogSim2 Example

1. **Open a sample simulation class:** In the Project view, browse to an example file that contains a `main()` method—for example: `src/main/java/org/fog/test/perfeval/TranslationServiceFog_Clustering.java`
2. **Run the simulation:** Click the **green play arrow** in the left gutter next to the class declaration or `public static void main(String[] args)` method, then select **Run**. IntelliJ will compile the project using your configured SDK and libraries and print the simulation output to the **Run** console at the bottom of the window.
