import sys

def double(x: int) -> int:
    '''Return twice the input value'''
    return x * 2

if __name__ == '__main__':
    x: int = int(sys.argv[1])
    print(double(x))
