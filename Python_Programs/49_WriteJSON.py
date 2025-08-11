import json
data = {'name':'Rajnish','age':24}
with open('/mnt/data/out.json','w') as f: json.dump(data,f)
print('Wrote out.json')
