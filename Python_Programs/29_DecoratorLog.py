def log(f):
    def wrapper(*a,**k):
        print('Calling', f.__name__)
        return f(*a,**k)
    return wrapper
@log
def hi(): print('hi')
hi()
