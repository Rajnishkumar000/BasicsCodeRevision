n = int(input("Enter integer: "))
neg = n < 0
n = abs(n)
rev = 0
while n:
    rev = rev*10 + n%10
    n //= 10
if neg: rev = -rev
print("Reversed:", rev)
