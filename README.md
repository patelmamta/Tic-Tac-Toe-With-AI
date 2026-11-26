# Tic-Tac-Toe

## Can you review SRC folder structure and and let me know the code improvement with reason

Searched for files matching `**/src/main/java/**/*.java`, 25 matches

### SRC folder review

The separation into `models`, `strategies`, `factories`, and `validators` is a good starting point. However, the package structure and implementation need improvements.

### Critical fixes

1. **Fix `Human.makeMove()` validation**

   `ValidateCell.validate()` always returns `true`, and `Human.makeMove()` can access an invalid cell before checking occupancy.

   **Reason:** It can generate `IndexOutOfBoundsException`, accept occupied cells, and allow negative indices.

   **Improve by:**
   - Checking `row` and `col` are within the board.
   - Rejecting `FILLED` cells.
   - Returning `null` or an exception after invalid input.
   - Printing and handling invalid input consistently.

2. **Fix null move handling order**

   In `Game.makeMove()`, `move.getPlayer()` is accessed before checking whether `move` is `null`.

   **Reason:** The null check is unreachable and may cause a `NullPointerException`.

3. **Make undo update winning state**

   `undoLastMove()` does not reverse the row, column, or diagonal counters used by winning strategies.

   **Reason:** After undoing a move, a later move may incorrectly detect a win.

   It also calls `getLast()`, which can fail on older Java versions or when no moves exist.

4. **Fix the column strategy**

   `ColumnWiningStrategy` creates only three counter lists regardless of board size:

   ```java
   for (int i = 0; i < 3; i++)
   ```

   **Reason:** The strategy fails or throws an index error for boards larger or smaller than 3×3.

5. **Complete or remove medium/hard bot implementations**

   `MediumDifficultLevelStrategy` and `HardDifficultLevelStrategy` currently return `null`.

   **Reason:** The bot constructor may return a move with no cell, preventing normal game execution.

6. **Fix the diagonal and corner strategies**
   - `DiagonalWiningStrategy` checks only the main diagonal.
   - `CornerWiningStrategy` incorrectly mixes corner and diagonal logic.

   **Reason:** It misses anti-diagonal wins and may report incorrect corner wins.

   A counter-based implementation should be maintained as independent from the board or derived directly from the board. Direct board inspection is generally easier to undo correctly.

### Package and naming improvements

- Rename misspelled types and classes:
  - `WiningStrategy` → `WinningStrategy`
  - `WiningStrategyType` → `WinningStrategyType`
  - `WiningStartegyFactory` → `WinningStrategyFactory`
  - `DifficultType` → `DifficultyType`
  - `DifficultLevelStrategy` → `DifficultyLevelStrategy`

- Packages should use standard Java names. The source currently declares packages such as `main.java.com.models`, so all package declarations and imports should be changed to `com.models`, `com.strategies`, and similar names.

- Renaming `DifficultLevelFactory.strategy` removes an unnecessary static field. Factories should create and return objects without retaining shared mutable state.

### Encapsulation and design improvements

- Make fields `private` in `Player` instead of `public`.
- Avoid public setters for `Board`, `Game`, and `Player` state where the object should control state changes.
- Move scanner input into `Human` or a dedicated input class instead of storing a separate scanner in every `Player`. One shared input source is sufficient.
- Give `Symbol` a constructor and mark it immutable:

  ```java
  public record Symbol(char value) {}
  ```

  or create a small immutable class with correct `equals()` and `hashCode()`.

- Make `Move` immutable if it represents a completed move.

- `Human` contains unused `email` and `password` fields and constructor comments. Remove these until authentication is actually required.

- `EasyDifficultLevelStrategy` has excessive debug output. Remove it and implement bot move selection as a separate, testable method.

### Builder validation

`Game.GameBuilder.build()` should validate:

- Board dimension is at least 3.
- Exactly two or more players exist.
- Player symbols are unique.
- At least one winning strategy exists.

**Reason:** Preventing invalid configuration at construction time is safer than failing later during gameplay.

### Input improvements

- Use `Scanner.nextLine()` consistently instead of mixing `nextInt()` and `nextLine()`.
- Configure the game to close its scanner or use try-with-resources.
- Remove unused imports and commented-out code.

### Testing and build structure

The project currently has no visible test folder or build script.

Recommended structure:

```text
src/
  main/java/com/
  test/java/com/
```

Add unit tests for:

- Each winning strategy.
- Human move validation.
- Undo behavior.
- Draw detection.
- Easy, medium, and hard bot moves.
- Board and builder validation.

### Priority order

1. Fix board validation and move null handling.
2. Fix undo and winning counters.
3. Fix all winning strategies.
4. Implement bot difficulty strategies.
5. Rename packages and classes.
6. Add validation and unit tests.
