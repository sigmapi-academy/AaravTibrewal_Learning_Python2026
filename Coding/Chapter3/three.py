def areaOfRectangle(length:float, breadth:float):
    return length * breadth


# main code
while True:
    length = float(input('enter length of rectangle: '))
    breadth = float(input('enter breadth of rectangle: '))
    area = areaOfRectangle(length, breadth)
    print(f'Area of rectangle: {area:.2f} sq.units')
    ch = input('Enter y/y to calculate another rectangle: ')
    if ch in ('Y', 'y'):
        continue
    else:
        break
    