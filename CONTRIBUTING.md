# Contributing to TicTacToe Java Project

Thank you for considering contributing to this repository! Below are some guidelines to help you get started.

## Getting the Code

```bash
# Clone the repository
git clone https://github.com/your-username/your-repo.git

# Change into the project directory
cd your-repo
```

## Building the Project

The project is a simple Java application. You can compile and run it using the JDK:

```bash
# Compile all Java files
javac -d out $(find . -name "*.java")

# Run the game
java -cp out mshfq.kn.tictactoe.GameRunner
```

If you prefer using a build tool like Maven or Gradle, you can add the appropriate configuration files.

## Making Changes

1. **Create a branch** for your feature or bug fix.
   ```bash
   git checkout -b my-feature
   ```
2. **Make your changes** and ensure the code still compiles.
3. **Write tests** if applicable (currently the project does not have a test suite, but adding tests is welcome).
4. **Commit** your changes with clear messages.
   ```bash
   git commit -m "Add feature X"
   ```
5. **Push** your branch to your fork.
   ```bash
   git push origin my-feature
   ```

## Submitting a Pull Request

- Open a pull request (PR) against the `main` branch.
- Provide a clear title and description of what your PR does.
- Reference any related issues (e.g., `closes #5`).
- Ensure the PR passes any CI checks (if configured).

## Code Style

- Follow standard Java naming conventions.
- Keep lines under 100 characters where possible.
- Use spaces for indentation (4 spaces per level).

## Reporting Issues

If you encounter a bug or have a suggestion, please open an issue with a detailed description and steps to reproduce.

---

Happy coding!
