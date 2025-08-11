class C:
    def __init__(self,v): self._v = v
    @property
    def v(self): return self._v
print(C(5).v)
