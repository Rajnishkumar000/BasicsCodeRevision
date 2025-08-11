n = int(input("Enter integer: "))
n = abs(n)
s = 0
while n:
    s += n % 10
    n //= 10
print("Sum of digits:", s)
