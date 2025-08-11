import csv
with open('/mnt/data/sample.csv','w',newline='') as f:
    writer = csv.writer(f); writer.writerow(['a','b']); writer.writerow([1,2])
with open('/mnt/data/sample.csv','r') as f:
    reader = csv.reader(f)
    for row in reader: print(row)
