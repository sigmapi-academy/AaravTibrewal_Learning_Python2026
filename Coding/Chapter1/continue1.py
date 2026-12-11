for i in range(1, 100):
    if i % 3 == 0 or i % 5 == 0 or i % 7 == 0:
        continue
    print(i, end=' ') #this statement will be skipped when condition is true