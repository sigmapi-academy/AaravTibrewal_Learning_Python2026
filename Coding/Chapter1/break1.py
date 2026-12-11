# Program to demonstrate the use of break statement in a loop 
num = 0
for num in range(10):
    num = num + 1
    if num % 5 == 0  :
        break
    print(f'num = {num}')
print('Encounterd break!! Out of the loop')