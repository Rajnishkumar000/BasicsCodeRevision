import asyncio
async def say(i):
    await asyncio.sleep(0.1)
    print('say', i)
async def main():
    await asyncio.gather(*(say(i) for i in range(3)))
asyncio.run(main())
