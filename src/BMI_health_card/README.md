# M5 - Overflow at the ATM

An ATM keeps track of "total withdrawn today" using an `int`.

1. Predict what `Integer.MAX_VALUE + 1` will print. Write your prediction first, then run the code and see what actually happens. Explain the difference.

2. Fix the "total withdrawn today" counter so it never goes wrong, even after very large withdrawals.