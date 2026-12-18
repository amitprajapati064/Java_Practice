# M6 - BMI Health Card

Write a program that takes weight in kg and height in cm as input.

1. Calculate BMI using the formula:
   BMI = weight / (height in meters * height in meters)
   Note: Convert height from cm to meters first.

2. Print the BMI rounded to 1 decimal place.

3. Print the health category based on BMI:
    - BMI < 18.5 -> Underweight
    - BMI < 25 -> Normal
    - BMI < 30 -> Overweight
    - Otherwise -> Obese

4. Handle invalid input: If weight <= 0 or height <= 0, print "Invalid input".

Show 3 sample runs: one Normal case, one edge case, and one invalid case.