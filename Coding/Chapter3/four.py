def calculate(a, b):
    sum = a + b
    diff = a - b
    product = a * b
    rem = a % b
    quo = a // b
    
    return sum, diff, product, rem, quo


# main code
while True:
    x = float(input('Enter any number: '))
    y = float(input('Enter any number: '))
    
    s, d, p, r, q = calculate(x, y)
    print(f'sum = {s}')
    print(f'difference = {d}')
    print(f'Product = {p}')
    print(f'Remainder = {r}')
    print(f'Quotient = {q}')
    print(f'sum = {rem}')
    ch = input('Press Y/y to do arithmetic calulation another pair of numbers: ')
    if ch in ('Y', 'y'):
        continue
    else:
        print('Good Bye! have a nice day!')
        break