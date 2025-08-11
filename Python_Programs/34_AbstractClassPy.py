from abc import ABC, abstractmethod
class Shape(ABC):
    @abstractmethod
    def area(self): pass
class Circle(Shape):
    def __init__(self,r): self.r=r
    def area(self): return 3.1415*self.r*self.r
print(Circle(2).area())
