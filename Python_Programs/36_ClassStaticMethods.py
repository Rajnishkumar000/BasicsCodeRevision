class Test:
    @classmethod
    def clsmeth(cls): print('class method')
    @staticmethod
    def stmeth(): print('static method')
Test.clsmeth(); Test.stmeth()
