import sqlite3
conn = sqlite3.connect('/mnt/data/test.db')
c = conn.cursor()
c.execute('CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY, name TEXT)')
c.execute('INSERT INTO users(name) VALUES(?)', ('Rajnish',))
conn.commit()
for row in c.execute('SELECT * FROM users'): print(row)
conn.close()
