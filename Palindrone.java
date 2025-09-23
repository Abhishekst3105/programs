import java.util.Scanner;
class Palindrone
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n=sc.nextInt();
Boolean rs=isPalindrone(n);
if(rs)
System.out.println(n+"is a Palindrone");
else
System.out.println(n+"is a not Palindrone");
}

static boolean isPalindrone (int x)
{
int rev=0,t=x;
do{
int d= x%10;
rev=rev*10+d;
x=x/10;
}
while(x!=0);
return rev==t;
}
}
