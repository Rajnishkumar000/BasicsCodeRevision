l = [4,2,7,1]
key = int(input('key: '))
idx = -1
for i,v in enumerate(l):
    if v==key: idx = i; break
print('Index:', idx)
