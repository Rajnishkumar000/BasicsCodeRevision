from multiprocessing import Process
def f(i): print('proc', i)
if __name__ == '__main__':
    p = Process(target=f, args=(1,)); p.start(); p.join()
