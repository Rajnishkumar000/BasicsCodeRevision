import json
d = {'a':1,'b':2}
with open('/mnt/data/sample.json','w') as f: json.dump(d,f)
with open('/mnt/data/sample.json','r') as f: print(json.load(f))
