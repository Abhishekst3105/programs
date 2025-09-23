class BinaryToDecimal
{
public static void main(String[] args)
{
BinaryToDecimal(1010);
}
public static void BinaryToDecimal(long n)
{
int count = 0;
long dec = 0;
while(n>0)
{
long rem = n%10;
dec = dec + rem * power(2,count);
n /= 10;
count++;
}
System.out.println(dec);
}
public static int power(int n,int p)
{
int pow = 1;
while(p>0)
{
pow = pow* n;
p--;
}
return pow;
}
}

