class Car:
    def __init__(self, make, model): self.make=make; self.model=model
    def display(self): print(self.make, self.model)
c = Car('Honda','City'); c.display()
