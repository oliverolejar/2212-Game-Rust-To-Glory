# Rust to Glory

Rust to Glory is a pet game created as a final project for CS2212 at Western University. It was created by **Arjun Krishnatry**, **Oliver Olejar**, **John Macphie**, **Max Taillon**, and **Gian Repaso** in the Winter 2025 term. In the game, you can select a truck to keep as a pet and you have to keep it alive by doing various actions to increase its happiness, fullness, health, and sleep. You use some items acquired from a minigame in the game to use in certain actions, however, others do not require these items. You can save and load previously made pets to continue your journey. Parental Controls are available to control and monitor your child's usage of the game.

---

## Required Libraries

No external libraries are required for the game as all of the libraries used are part of the Java language itself. The game is built using **Java SE 23+**. Ensure you have the correct version of Java installed before proceeding.

---

## Building the Software (Compiling from Source Code)

Follow these steps to build the game from the source code:

1. download the ZIP file of the project and extract it.

2. Open a terminal or command prompt and navigate to the project directory:
     cd /path/to/rust-to-glory

3. **Compile the Source Code:**
   - Use the `javac` command to compile the source code. Run the following command:
     ```bash
     javac -d bin -sourcepath src src/*.java
     ```
   - This will compile all the `.java` files in the `src` directory and place the compiled `.class` files in the `bin` directory.

4. **Package the Application (Optional):**
   - To create a runnable JAR file, use the `jar` command:
     ```bash
     jar cfe RustToGlory.jar GameFrame -C bin .
     ```
   - This will create a `RustToGlory.jar` file in the project directory.

---

## Running the Software

<<<<<<< HEAD
**Steps**
- In order to Run the software, simply 
=======
### Running the Compiled JAR File:
1. **Ensure Java is Installed:**
   - Verify that Java is installed by running:
     ```bash
     java -version
     ```
   - Ensure the version is **Java SE23** or higher.

2. **Run the JAR File:**
   - Navigate to the directory containing the `RustToGlory.jar` file and run:
     ```bash
     java -jar RustToGlory.jar
     ```

### Running from Source Code:
1. **Navigate to the Project Directory:**
   - Open a terminal or command prompt and navigate to the project directory:
     ```bash
     cd /path/to/rust-to-glory
     ```

2. **Run the Main Class:**
   - Use the `java` command to run the main class:
     ```bash
     java -cp bin GameFrame
     ```
>>>>>>> 9ca91a19ffce23b08cebe0d9c1e4e1a6e99ff235

---

## User Guide

### Main Menu:
- **Tutorial:** Access the tutorial to learn how to play the game.
- **Settings:** Adjust the brightness and volume of the game.
- **Start New Game:** Begin a new game by selecting a pet and a save slot.
- **Load Game:** Load a previously saved game.
- **Credits:** View the credits for the game.

### Gameplay:
- **Pet Management:**
  - Perform actions such as feeding, playing, washing, and resting to keep your truck pet alive and happy.
  - Use items from your inventory to perform certain actions.
- **Minigame:**
  - Play the racing minigame to earn items for your truck.
  - Press the SPACE key to move your truck forward and beat the opponents.
- **Parental Controls:**
  - Access parental controls to set time restrictions and monitor playtime.
  - The default password is `Robert`. You can change it from the Parental Controls screen.

### Saving and Loading:
- Save your progress at any time using the **Save Game** button.
- Load a previously saved game from the **Load Game** button in the Main Menu.

---

## Parental Controls Access

To open up Parental Controls, the initial password is `Robert`. From inside the Parental Controls screen, you can change the password to whatever you want.

---

## Additional Notes for the TA

**Testing the Game:**
   - Ensure that Java SE 23 or higher is installed on your machine.
   - Follow the instructions in the "Running the Software" section to run the game.

## Credits

- **Arjun Krishnatry** 
- **Oliver Olejar** 
- **John Macphie**
- **Max Taillon** 
- **Gian Repaso** 


