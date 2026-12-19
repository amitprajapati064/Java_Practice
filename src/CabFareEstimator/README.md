# M3 - Cab Fare Estimator

### Problem Statement

Write a Java program to calculate the cab fare based on the total distance travelled and the hour of travel.

The cab charges ₹50 for the first 2 km and ₹12 for every additional kilometre.

During night hours (22:00 to 04:59), an additional 20% surcharge is applied to the total fare.

The program should:

1. Read the total distance travelled in kilometres.
2. Read the hour of travel (0–23).
3. Calculate the base fare and extra distance fare.
4. Check whether the journey falls under night hours.
5. Apply a 20% night surcharge if applicable.
6. Display an itemised fare.
7. Handle invalid inputs.

---

### Input

| Input | Type | Description |
| --- | --- | --- |
| Kilometres (`km`) | `int` | Total distance travelled |
| Hour (`hour`) | `int` | Hour of travel (0–23) |

Both inputs are taken using `Scanner`.

---

### Output

Display the itemised cab fare, including:

- Base fare for the first 2 km.
- Extra kilometre charges.
- Night surcharge (if applicable).
- Total fare.

If the input is invalid, print `Invalid Input`.

---

### Rules to Follow

1. **Base Fare:** The first 2 km cost ₹50.
2. **Extra Distance:** Every kilometre after the first 2 km costs ₹12.
3. **Minimum Distance:** If the distance is 2 km or less, no extra kilometre charge is applied.
4. **Night Hours:** Night hours are from 22:00 to 04:59.
5. **Night Surcharge:** Apply an additional 20% surcharge to the total fare (base fare + extra fare).
6. **Day Hours:** No surcharge is applied during daytime.
7. **Invalid Distance:** If `km` is less than 0, print `Invalid Input`.
8. **Invalid Hour:** If `hour` is less than 0 or greater than 23, print `Invalid Input`.
9. **Input Validation:** Use the logical OR (`||`) operator to check invalid conditions.
10. **Input Type Validation:** Use `hasNextInt()` to ensure the entered values are integers.

---

### Cab Fare Calculation

**Formula:**

**1. Base Fare**

- First 2 km = ₹50.

**2. Extra Kilometre Fare**

\[
ExtraFare = (km - 2) \times 12
\]

If `km` is less than or equal to 2, extra fare = ₹0.

**3. Night Surcharge**

\[
Surcharge = (BaseFare + ExtraFare) \times 0.20
\]

**4. Total Fare**

\[
TotalFare = BaseFare + ExtraFare + Surcharge
\]

---

### Night Hour Logic

A journey is considered a night ride if:

```java
hour >= 22 || hour < 5
```

| Hour | Night? | Explanation |
| --- | --- | --- |
| 3 | Yes | Before 5 AM |
| 4 | Yes | Before 5 AM |
| 5 | No | Daytime starts |
| 14 | No | Daytime |
| 21 | No | Before 10 PM |
| 22 | Yes | Night starts |
| 23 | Yes | Night |

---

### Input Validation Logic

```java
km < 0 || hour < 0 || hour > 23
```

If any one of these conditions is true, the input is invalid.

**Example:**

| km | hour | Result |
| ---: | ---: | --- |
| -5 | 25 | Invalid Input |
| 5 | 24 | Invalid Input |
| 5 | -1 | Invalid Input |
| 5 | 14 | Valid Input |

---

### Sample Runs to Submit

#### 1. Normal Run – Day Ride

```text
Enter the number of Kilometers: 5
Enter the Hour (0-23): 14
--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (3 km x 12): 36.00
Night Surcharge (20%): 0.00
Total Fare: 86.00
```

**Why?**

- Base fare = ₹50
- Extra fare = (5 - 2) × 12 = ₹36
- Hour 14 is daytime, so no surcharge.
- Total = ₹50 + ₹36 = ₹86.

#### 2. Edge Case Run – Night + Minimum Fare

```text
Enter the number of Kilometers: 2
Enter the Hour (0-23): 23
--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (0 km x 12): 0.00
Night Surcharge (20%): 10.00
Total Fare: 60.00
```

**Why?**

- Base fare = ₹50
- Extra fare = ₹0
- Hour 23 is night.
- Surcharge = ₹50 × 20% = ₹10.
- Total = ₹50 + ₹10 = ₹60.

#### 3. Edge Case Run – Night + Long Ride

```text
Enter the number of Kilometers: 10
Enter the Hour (0-23): 3
--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (8 km x 12): 96.00
Night Surcharge (20%): 29.20
Total Fare: 175.20
```

**Why?**

- Base fare = ₹50
- Extra fare = (10 - 2) × 12 = ₹96
- Total before surcharge = ₹146
- Surcharge = ₹146 × 20% = ₹29.20
- Total = ₹146 + ₹29.20 = ₹175.20.

#### 4. Invalid Input Run – Negative Distance and Invalid Hour

```text
Enter the number of Kilometers: -5
Enter the Hour (0-23): 25
Invalid Input
```

**Why?**

- Distance cannot be negative.
- Hour must be between 0 and 23.
- Both conditions are checked using `||`.

#### 5. Invalid Input Run – Hour Only

```text
Enter the number of Kilometers: 5
Enter the Hour (0-23): 24
Invalid Input
```

**Why?**

Hour 24 is invalid because the accepted range is 0–23.

---

### Key Concepts

| Expression | Meaning |
| --- | --- |
| `hour >= 22 || hour < 5` | Checks whether it is night |
| `km < 0 || hour < 0 || hour > 23` | Checks invalid input |
| `(km - 2) * 12` | Calculates extra distance fare |
| `totalBeforeSurcharge * 0.20` | Calculates 20% surcharge |
| `hasNextInt()` | Validates integer input |
| `?:` | Ternary operator for conditional assignment |

---

### Golden Rules

1. **Night Check:** `hour >= 22 || hour < 5` — use `||`, not `&&`.
2. **Invalid Input:** `km < 0 || hour < 0 || hour > 23` — use `||`, not `&&`.
3. **Surcharge:** Apply 20% on the **total fare (Base + Extra)**, not just the base fare.
4. **Minimum Fare:** The first 2 km always cost ₹50, even if the distance is less than 2 km.

---

