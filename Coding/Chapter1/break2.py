# Program two input and number and find. That number is prime or not.
num = int(input('Enter any number: '))
isPrime = True
if num == 1 or (num > 2 and num % 2 == 0):
    isPrime = False
else:
    for i in range(3, int(num ** 0.5) + 1, 2):
        if num % i == 0:
            isPrime = False
            break
        
if isPrime :
    print(f'{num} is a prime number')
else:
    print(f'{num} is not a prime number')