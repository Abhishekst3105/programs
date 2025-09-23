import java.util.Scanner;
class Sumdigits
{
public static void main(String [] args)
{
Scanner sc=new Scanner (System.in);
System.out.println("enter the value of n");
int n=sc.nextInt();
int sd=GetSumOfDigits(n);
System.out.println("Sum Of Digits of"+n+"is"+sd);
}
Static int GetSumOfDigits (int x)
{
int sum=0;
while(x!=0)
{
sum=sum+x%10;
x=x/10;
}
retrun sum;
}
}
