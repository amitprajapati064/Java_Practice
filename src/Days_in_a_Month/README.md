## M7 - Days in a Month

### Problem Statement
Write a program to read month and year and print the number of days in that month.

It should work for February in leap years, and for invalid input.

Make the decisions using logical operators only.

---

### Input
| Input | Type | Description |
| --- | --- | --- |
| Month | `int` | 1 to 12 |
| Year | `int` | e.g. 1900, 2000, 2024 |

### Output
Number of days in that month.

---

### Rules to Follow

1.  **Invalid Input:** If month is `< 1` or `> 12`, print `Invalid input`.
2.  **February:** 28 days normally, 29 days in a leap year.
3.  **30-Day Months:** April (4), June (6), September (9), November (11).
4.  **31-Day Months:** January (1), March (3), May (5), July (7), August (8), October (10), December (12).
5.  **Decisions:** Use logical operators `&&`, `||`, `!` only.

---

### Leap Year Logic

A year is a leap year if:

> `(year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)`

| Year | Leap? | Why |
| --- | --- | --- |
| 1900 | No | Divisible by 100, but not by 400 |
| 2000 | Yes | Divisible by 400 |
| 2024 | Yes | Divisible by 4, not by 100 |

---

### Sample Runs to Submit

#### 1. Normal Run
```
Enter month (1-12): 4
Enter year: 2024
Month 4 Year 2024 has 30 days
```

#### 2. Edge Case - February
```
Enter month (1-12): 2
Enter year: 1900
Month 2 Year 1900 has 28 days
Enter month (1-12): 2
Enter year: 2000
Month 2 Year 2000 has 29 days
Enter month (1-12): 2
Enter year: 2024
Month 2 Year 2024 has 29 daysjavascript
```

#### 3. Invalid Input RunEnter month (1-12): 13
```
Enter year: 2024
Invalid input
```