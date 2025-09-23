import java.util.Scanner;
class Diserium
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n=sc.nextInt();
boolean rs=isDiserium(n);
if(rs)
System.out.println(n+"is a Diserium");
else
System.out.println(n+"is a not Diserium");
}

static boolean isDiserium(int x)
{
int ct = countDigits(x);
int sum=0,t=x;
do{ 
int d=x%10;
sum=sum+getpow(d,ct);
ct--;
x=x/10;
}while(x!=0);
return sum==t;
}
Static int countDigits(int n)
{
int count=0;
do
{
count++;
n=n/10;
}
while(n!=0);
return count;
}
Static int countpow(int n)
{
int prod=1;
while(p>0)
{
prod+ prod n;
p--;
return prod;
}
}
