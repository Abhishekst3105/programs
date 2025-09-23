import java.util.Scanner;
class integernumber
{

public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a value");
int a = sc.nextInt();
 System.out.println("Enter the b value");
int b = sc.nextInt();
 System.out.println("Enter the c value");
int c = sc.nextInt();
System.out.println("Enter the d value");
int d = sc.nextInt();
int big=a;
if(b>big)
big=b;
if(c>big)
big=c;
if(d>big)
big=d;


System.out.println("biggest is"+big);

}

}