# M6 - BMI Health Card

### Problem Statement

Write a Java program to calculate the Body Mass Index (BMI) using weight in kilograms and height in centimeters.

The program should:

1. Take weight and height as input.
2. Convert height from centimeters to meters.
3. Calculate BMI using the given formula.
4. Display BMI rounded to 1 decimal place.
5. Display the health category based on the calculated BMI.
6. Handle invalid input.

---

### Input

| Input | Type | Description |
| --- | --- | --- |
| Weight | `double` | Weight in kilograms (kg) |
| Height | `double` | Height in centimeters (cm) |

---

### Output

Display the calculated BMI rounded to 1 decimal place, followed by the corresponding health category.

If the weight or height is less than or equal to zero, print `Invalid input`.

---

### Rules to Follow

1. **Invalid Input:** If weight is less than or equal to 0 or height is less than or equal to 0, print `Invalid input`.
2. **Height Conversion:** Convert height from centimeters to meters by dividing it by 100.
3. **BMI Calculation:** Calculate BMI using the formula:

   \[
   BMI = \frac{Weight}{Height \times Height}
   \]

4. **BMI Formatting:** Display BMI rounded to 1 decimal place.
5. **Underweight:** If BMI is less than 18.5, print `Underweight`.
6. **Normal:** If BMI is less than 25, print `Normal`.
7. **Overweight:** If BMI is less than 30, print `Overweight`.
8. **Obese:** If BMI is 30 or greater, print `Obese`.

---

### BMI Calculation

**Formula:**

\[
BMI = \frac{Weight (kg)}{Height (m) \times Height (m)}
\]

**Example:**

For weight = 70 kg and height = 175 cm:

- Height in meters = 175 / 100 = 1.75 m
- BMI = 70 / (1.75 × 1.75)
- BMI = 22.9

Health Category = **Normal**

---

### BMI Categories

| BMI Range | Health Category |
| --- | --- |
| BMI less than 18.5 | Underweight |
| 18.5 to less than 25 | Normal |
| 25 to less than 30 | Overweight |
| 30 or above | Obese |

---

### Sample Runs to Submit

#### 1. Normal Run

```text
Enter weight (kg): 70
Enter height (cm): 175
BMI: 22.9
Normal
```

#### 2. Edge Case Run – Boundary Value

```text
Enter weight (kg): 81
Enter height (cm): 180
BMI: 25.0
Overweight
```

#### 3. Invalid Input Run

```text
Enter weight (kg): 0
Enter height (cm): 170
Invalid input
```

---
