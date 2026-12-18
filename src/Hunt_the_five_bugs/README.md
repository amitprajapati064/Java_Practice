# M4 - Hunt the Five Bugs

## Buggy Snippet (from board)
```
1f (marks = 40) pass; else if marks > 75 prInt("Dist") .
```
## The 5+ Bugs

### 1. `1f` instead of `if`
*Compile-time:* `1` is a digit, not a letter, so Java does not recognize `1f` as a keyword.

### 2. `marks = 40` instead of `marks == 40`
*Compile-time:* `=` is assignment and returns an `int`, but `if()` needs a `boolean`, so it will not compile in Java.

### 3. `pass;`
*Compile-time:* `pass` is a Python keyword, in Java there is no such statement, so it gives "cannot find symbol" error.

### 4. `else if marks > 75` - missing `()`
*Compile-time:* Condition in `if / else if` must always be inside parentheses `()`, otherwise it will not compile.

### 5. `prInt("Dist")`
*Compile-time:* Java is case-sensitive, `prInt` does not exist, the correct method is `System.out.println()`.

### 6. Missing `;` and `.` at end
*Compile-time:* Every Java statement must end with `;`, a `.` is not a valid terminator.

### 7. Logic Bug - Wrong order + Wrong condition
*Logic (runs but gives wrong answer):* You checked `== 40` for Pass first, so marks like `50` would not print Pass, and Distinction must be checked *first* with `>= 75`, otherwise the ladder logic is wrong.

## Sample Runs
Input: 80 -> Dist
Input: 50 -> Pass
Input: 30 -> Fail
