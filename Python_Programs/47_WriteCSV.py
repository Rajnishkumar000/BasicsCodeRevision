import csv
with open('/mnt/data/out.csv','w',newline='') as f:
    writer = csv.writer(f); writer.writerow(['x','y']); writer.writerow([9,8])
print('Wrote out.csv')
