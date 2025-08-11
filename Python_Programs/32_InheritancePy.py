class Animal:
    def eat(self): print('eating')
class Dog(Animal):
    def bark(self): print('bark')
d = Dog(); d.eat(); d.bark()
