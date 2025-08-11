import threading
def process_item(x): print('processed',x)
items = [1,2,3,4]
threads = [threading.Thread(target=process_item,args=(i,)) for i in items]
for t in threads: t.start()
for t in threads: t.join()
