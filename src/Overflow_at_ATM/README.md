# M5 - Overflow at the ATM

### Problem Statement

An ATM keeps track of the **total amount withdrawn today** using an `int` variable.

However, an `int` has a limited storage range. If the value exceeds its maximum limit, an integer overflow occurs.

Write a Java program to:

1. Predict what `Integer.MAX_VALUE + 1` will print. Write your prediction before running the code.
2. Execute the program and observe the actual output.
3. Explain why the actual output differs from the expected mathematical result.
4. Fix the total withdrawn counter using `long` so that it can handle much larger withdrawal amounts.

---

### Input

No user input is required.

The program uses predefined values:

| Variable | Data Type | Description |
| --- | --- | --- |
| `a` | `int` | Stores the maximum integer value |
| `b` | `long` | Stores the maximum integer value plus 1 |
| `totalWithdrawn` | `long` | Stores the total amount withdrawn |
| `withdraw` | `long` | Stores the additional withdrawal amount |

---

### Output

Display:

- Maximum value of an `int`.
- Result of adding 1 to `Integer.MAX_VALUE`.
- Result using the `long` data type.
- Updated total withdrawn amount.

---

### Rules to Follow

1. **Integer Maximum Value:** Use `Integer.MAX_VALUE` to obtain the maximum value an `int` can store.
2. **Integer Overflow:** Adding 1 to `Integer.MAX_VALUE` causes overflow because the result exceeds the maximum range of an `int`.
3. **Prediction:** Write down your predicted output before executing the program.
4. **Type Casting:** Convert the integer value to `long` before adding 1.
5. **Counter Fix:** Use `long` instead of `int` for the total withdrawn counter.
6. **Large Withdrawals:** Use `long` to support much larger values than `int`.

---

### Integer Overflow Explanation

**Integer Range:**

| Data Type | Minimum Value | Maximum Value |
| --- | ---: | ---: |
| `int` | -2,147,483,648 | 2,147,483,647 |
| `long` | -9,223,372,036,854,775,808 | 9,223,372,036,854,775,807 |

**Example:**

```java
int a = Integer.MAX_VALUE;
System.out.println(a + 1);
```

- Maximum integer value = 2,147,483,647
- Adding 1 exceeds the maximum limit.
- The result wraps around to the minimum integer value.

**Actual Output:**

```text
-2147483648
```

**Solution:**

Use the `long` data type to store larger values.

```java
long b = (long) Integer.MAX_VALUE + 1;
```

This produces:

```text
2147483648
```

---

### Sample Runs to Submit

#### 1. Normal Run – Integer Overflow

```text
int a = 2147483647
a + 1 = -2147483648
long b = 2147483648
Total withdrawn today = 2147488647
```

#### 2. Edge Case Run – Maximum Integer Value

```text
int a = 2147483647
a + 1 = -2147483648
long b = 2147483648
```

#### 3. Fixed Counter Run – Large Withdrawal

```text
Total withdrawn today = 2147488647
```

---

### Conclusion

- An `int` can store values only up to 2,147,483,647.
- Adding 1 to the maximum integer value causes integer overflow.
- Java wraps the result around to the minimum integer value.
- Using `long` provides a much larger storage range and fixes the counter's integer overflow limitation.
