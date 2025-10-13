#Solution to problem 4A
def main():
    w=int(input())
    w1=w/2
    if 1<=w<=100 and w%2==0 and w!=2:
        print("YES")
    else:
        print("NO")

if __name__=="__main__":
    main()