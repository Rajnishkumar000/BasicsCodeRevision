class Person:
    def __init__(self,name): self.__name = name
    def get_name(self): return self.__name
p = Person('R'); print(p.get_name())
