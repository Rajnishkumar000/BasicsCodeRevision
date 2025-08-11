import threading
lock = threading.Lock()
counter = 0
def inc():
    global counter
    for _ in range(1000):
        with lock:
            counter += 1
t1 = threading.Thread(target=inc); t2 = threading.Thread(target=inc)
t1.start(); t2.start(); t1.join(); t2.join()
print('Counter=', counter)
