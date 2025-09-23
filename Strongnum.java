import java.util.Scanner;
class Strongnum
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n=sc.nextInt();
Boolean rs=isStrong(n);
if(rs)
System.out.println(n+"is a Strong");
else
System.out.println(n+"is a not Strong");
}

static boolean isStrong (int x)
{
int sum=0,t=x;
do{
int d=x%10;
sum=sum+fact(d);
x=x/10;
}while(x!=0);
return sum==t;
}
static int fact(int n)
{
int fact=1;
while(n>1)
{
fact=fact*n;
n--;
}
return fact;
}
}
