import java.util.Scanner;
class midalvalue
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("enter the a value");
int a=sc.nextInt();
System.out.println("enter the b value");
int b=sc.nextInt();

System.out.println("enter the c value");
int c=sc.nextInt();
if(a>b && a<c)
System.out.println(a+" is the middle");
else 
if(b>a && b<c)
System.out.println(b+" is the middle");
else
System.out.println(c+" is the middle");
}
}






