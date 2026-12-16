# M2 - Reel Boost Check

## Question
Read followers, views, likes and shares.
Creator gets a boost if followers >= 1000 AND (likes/views >= 10% OR shares >= 50).
Print decision and reason that triggered it.

### Inputs
- `followers` - total followers of creator (int)
- `views` - total views on reel (int)
- `likes` - total likes on reel (int)
- `shares` - total shares on reel (int)

Taken using `Scanner`:

## 🧪 Sample Runs

### ✅ 1. Normal Case
> Boosted by high engagement - likes/views is good

```
Enter the number of Followers: 1500
Enter the number of Views: 10000
Enter the number of Likes: 1200
Enter the number of Shares: 10
Likes/Views: 12.00%
Creators deserve a boost
*💡 Why?* `1200 / 10000 = 12% >= 10%` | `Followers 1500 >= 1000` - Both conditions met!
```

### 🎯 2. Edge Case
```
Boosted by shares - even though likes are low
Enter the number of Followers: 1000
Enter the number of Views: 10000
Enter the number of Likes: 500
Enter the number of Shares: 50
Likes/Views: 5.00%
Creators deserve a boost
*💡 Why?* `500 / 10000 = 5% < 10%` BUT `Shares 50 >= 50` - Saved by shares! | `Followers 1000 >= 1000` - Exactly on boundary!
```
### ❌ 3. Invalid Case
```
Views = 0 - Cannot divide by zero!
Enter the number of Followers: 500
Enter the number of Views: 0
Enter the number of Likes: 100
Enter the number of Shares: 10
Invalid Input
*💡 Why?* Division by `0` is not allowed in maths or Java. Views must be > 0.
```
### ❌ 4. No Boost Case
```
Followers OK but engagement too low
Enter the number of Followers: 1500
Enter the number of Views: 10000
Enter the number of Likes: 200
Enter the number of Shares: 10
Likes/Views: 2.00%
Hard Luck!!!
*💡 Why?* `200 / 10000 = 2% < 10%` AND `Shares 10 < 50` - No reason to boost!
```
## 🔑 Key Concept - Likes/Views Ratio vs Followers
Operation | Example | Result | Meaning
`int / int` | `1200 / 10000` | `0` | ❌ Decimal lost
`(double)int / int` | `(double)1200 / 10000` | `0.12` | ✅ Correct ratio = 12%
`likes >= followers * 0.1` | `200 >= 150` | `true` | ❌ WRONG - Uses followers, not views
### 📌 Golden Rule
``` 
Use *`(double)likes / views`* for engagement ratio, NOT `likes / followers`.
Boost = *Followers >= 1000* AND *(Ratio >= 10% OR Shares >= 50)*
```
## ▶️ How to Run
### Compile
javac Reel_Boost_Check.java
### Run
java Reel_Boost_Check
