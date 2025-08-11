def factorial(n):
    return 1 if n <= 1 else n * factorial(n-1)
n = int(input("Enter non-negative integer: "))
if n < 0:
    print("Undefined for negative numbers")
else:
    print(f"{n}! = {factorial(n)}")
