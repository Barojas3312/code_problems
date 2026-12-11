"""
A bank account starts with an initial balance "S". Then receives n movements
in an array in order: a positive number is a deposit, a negative number is a withdrawal.

Return:
- The final balance
- The lowest balance reached after any movement (deposit or withdrawal)
- On which movement the lowest balance was reached

Extra rules:
- If there's a tie for the lowest balance, return the first movement that reached it
- If n = 0, return the final balance and the message "No movements"

Example:
S = 500
movements = [200, -450, -300, 100, -50]

final_balance = 0
lowest_balance = -50
movement_index = 3
"""

def bank_account(S, movements):
    if not movements:
        return S, "No movements"
    else:
        final_balance, lowest_balance, indexmov = S, S+movements[0], 0
        for i, movement in enumerate(movements): 
            final_balance += movement
            if final_balance < lowest_balance:
                lowest_balance = final_balance
                indexmov = i
        return f"Final balance: {final_balance}\nLowest balance: {lowest_balance}\nreached at movement {indexmov+1}"

print(bank_account(500, [200, -450, -300, 100, -50]))  # Example usage

# enumerate lets you check the index and the value at the same time. So you can track the index of the movement easily.
# In this problem the idea was to sum all the movements even if they are negative (for example 1 + (-2) = 1 - 2)
