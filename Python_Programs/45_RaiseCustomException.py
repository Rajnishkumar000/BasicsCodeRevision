class MyEx(Exception): pass
def f(x):
    if x<0: raise MyEx('Negative')
try:
    f(-1)
except MyEx as e:
    print(e)
