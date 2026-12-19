# M8 - Stadium Ticket Price

### Problem Statement

Write a Java program to calculate the stadium ticket price based on the following conditions:

- **Stand:** A, B, or C.
- **Age:** Children below 12 years get a 50% discount (half price).
- **Membership:** Members get an additional 10% discount.

Use `if-else-if` conditions to calculate the ticket price.

The condition order should be sensible:
1. Check whether the stand is valid.
2. Calculate the base ticket price according to the stand.
3. Apply the children's discount if applicable.
4. Apply the membership discount if applicable.

---

### Input

| Input | Type | Description |
| --- | --- | --- |
| Stand | `char` | A, B, or C |
| Age | `int` | Age of the ticket holder |
| Member | `boolean` | `true` if a member, otherwise `false` |

---

### Output

Display the final stadium ticket price.

If the stand is invalid, print `Invalid stand`.

---

### Rules to Follow

1. **Stand A:** Ticket price is Rs.500.
2. **Stand B:** Ticket price is Rs.300.
3. **Stand C:** Ticket price is Rs.150.
4. **Children:** If age is below 12, the ticket price is reduced by 50%.
5. **Membership:** Members receive an additional 10% discount.
6. **Condition Order:** Validate the stand first, then apply age and membership discounts.
7. **Invalid Input:** If the stand is not A, B, or C, print `Invalid stand` and terminate the program.

---

### Ticket Price Calculation

| Stand | Base Price |
| --- | ---: |
| A | Rs.500 |
| B | Rs.300 |
| C | Rs.150 |

**Discount Logic:**

- Children below 12 years pay half the base ticket price.
- Members receive an additional 10% discount on the already discounted price.
- Both discounts can be applied together.

**Example:**

For Stand A, age 10, and membership `true`:

- Base price = Rs.500
- Children's discount = Rs.500 / 2 = Rs.250
- Membership discount = Rs.250 × 0.9 = Rs.225

Final ticket price = **Rs.225.0**

---

### Sample Runs to Submit

#### 1. Normal Run

```text
Enter stand (A/B/C): B
Enter age: 25
Is member? (true/false): false
Ticket Price: Rs.300.0
```

#### 2. Edge Case Run – Children + Membership

```text
Enter stand (A/B/C): A
Enter age: 11
Is member? (true/false): true
Ticket Price: Rs.225.0
```

#### 3. Invalid Input Run

```text
Enter stand (A/B/C): D
Enter age: 25
Is member? (true/false): false
Invalid stand
```

---

**Note:** The sample runs follow your current Java implementation.