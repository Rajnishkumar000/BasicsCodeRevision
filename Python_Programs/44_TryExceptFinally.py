try:
    x = 1/0
except ZeroDivisionError as e:
    print('Caught', e)
finally:
    print('Finally')
