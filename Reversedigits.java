import java.util.Scanner;
class ReverseDigit
{
public static void main(String [] args)
{
Scanner sc=new Scanner (System.in);
System.out.println("Enter the number to be reversed");
int n=sc.nextInt();
int result=reverseDigit(n);
System.out.println("Reverse of"+n+":"+result);
}
Static int reverseDigit(int n)
{
int reverse=0;
while(n!=0)
{
int d=n%10;
reverse=reverse*10+d;
n=n/10;
}
retrun reverse;
}
}