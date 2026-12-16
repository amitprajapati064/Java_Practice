# M1 - UPI Split-Bill

## Question
Read bill total (rupees) and number of friends.
Print each share to 2 decimals and leftover paise if split in whole rupees.
Watch integer vs double division.


### Inputs
- `bill` - total bill amount in rupees (int)
- `friend` - number of friends to split between (int)

Taken using `Scanner`:


## 🧪 Sample Runs

### ✅ 1. Normal Case
> Bill splits unevenly - leftover paise exists

```text
Enter the Bill: 1000
Number of friend: 3
Share : 333.33
Whole Share : 333
Remainder Paise : 100
*💡 Why?* `1000 / 3 = 333.33` | `1000 % 3 = 1 rupee = 100 paise`

``` 

### 🎯 2. Edge Case
> Only 1 friend - no split needed

```text
Enter the Bill: 500
Number of friend: 1
Share : 500.00
Whole Share : 500
Remainder Paise : 0
*💡 Why?* `500 / 1 = 500.00` | `500 % 1 = 0` - Perfect split!
```

### ❌ 3. Invalid Case

```text
Friends = 0 - Cannot divide by zero!
Enter the Bill: 1000
Number of friend: 0
Invalid Input
*💡 Why?* Division by `0` is not allowed in maths or Java.
```

## 🔑 Key Concept - Integer vs Double Division
Operation | Example | Result | Meaning
```text
`int / int` | `1000 / 3` | `333` | ❌ Decimal lost
`int / (double)int` | `1000 / (double)3` | `333.33` | ✅ Correct share
`int % int` | `1000 % 3` | `1` | 💰 Remainder / Leftover
```

### 📌 Golden Rule
> 
> Use *double division* for exact share, use *`%`* for leftover paise.


## ▶️ How to Run
### Compile
javac UPI_Split_Bill.java
### Run
java UPI_Split_Bill

