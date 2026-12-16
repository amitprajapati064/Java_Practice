# M3 - Cab Fare Estimator

## Question
A cab charges ₹50 for first 2 km, then ₹12/km after.
At night (22:00-04:59), add 20% surcharge.
Read km and hour (0-23). Print an itemised fare. Handle invalid inputs.

### Inputs
- `km` - total kilometres travelled (int)
- `hour` - hour of travel, 0-23 (int)

Taken using `Scanner`:

## 🧪 Sample Runs

### ✅ 1. Normal Case
Day ride - more than 2 km, no surcharge

```
Enter the number of Kilometers: 5
Enter the Hour (0-23): 14


--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (3 km x 12): 36.00
Night Surcharge (20%): 0.00
Total Fare: 86.00
*💡 Why?* `50 + (5-2)*12 = 50 + 36 = 86` | `Hour 14` = Day, so no surcharge!
```

### 🌙 2. Edge Case - Night + Minimum Fare
```
Night ride, exactly 2 km - surcharge on base fare only
Enter the number of Kilometers: 2
Enter the Hour (0-23): 23

--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (0 km x 12): 0.00
Night Surcharge (20%): 10.00
Total Fare: 60.00
*💡 Why?* `50 + 0 = 50` | `50 * 20% = 10` | `Total = 60` | `Hour 23 >= 22` = Night!

```

### 🌙 3. Edge Case - Night + Long Ride
```
Night ride, long distance
Enter the number of Kilometers: 10
Enter the Hour (0-23): 3
--- Itemised Fare ---
Base Fare (first 2 km): 50.00
Extra Km (8 km x 12): 96.00
Night Surcharge (20%): 29.20
Total Fare: 175.20
*💡 Why?* `50 + (10-2)_12 = 146` | `146 _ 20% = 29.20` | `Total = 175.20` | `Hour 3 < 5` = Night!

```

### ❌ 4. Invalid Case
```
Km negative + Hour out of range!
Enter the number of Kilometers: -5
Enter the Hour (0-23): 25
Invalid Input
*💡 Why?* `km < 0` is invalid AND `hour` must be `0-23`. Validation uses `||`, not `&&`.

```

### ❌ 5. Invalid Case - Hour Only
```
Hour = 24 is not a valid hour
Enter the number of Kilometers: 5
Enter the Hour (0-23): 24
Invalid Input
*💡 Why?* Hour range is `0-23` only. `24` = next day!
```

## 🔑 Key Concept - Night Check + Validation

Operation | Example | Result | Meaning
`hour >= 22 || hour < 5` | `hour = 23` | `true` | 🌙 Night - Surcharge!
`hour >= 22 || hour < 5` | `hour = 14` | `false` | ☀️ Day - No surcharge
`km < 0 || hour < 0 || hour > 23` | `km=-5, hour=25` | `true` | ❌ Invalid
`km < 0 && hour < 0 && hour > 23` | `km=-5, hour=25` | `false` | ❌ WRONG - Never true!
`(km - 2) * 12` | `km = 5` | `36` | 💰 Extra fare


### 📌 Golden Rule
```
Night = *`hour >= 22 OR hour < 5`* - use `||`, not `&&`.
Invalid = *`km < 0 OR hour < 0 OR hour > 23`* - use `||`, not `&&`.
Surcharge = *20% on TOTAL* `(Base + Extra)`, not just on base!
```
## ▶️ How to Run
### Compile
javac CabFareEstimator.java
### Run
java CabFareEstimator
