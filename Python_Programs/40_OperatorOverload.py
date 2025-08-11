class P:
    def __init__(self,x): self.x=x
    def __add__(self,other): return P(self.x+other.x)
    def __str__(self): return str(self.x)
print(P(2)+P(3))
