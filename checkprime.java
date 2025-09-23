import java.util.Scanner;
class Checkprime
{
public static void main(String [] args)
{
Scanner sc=new Scanner (System.in);
System.out.println("Enter the value of n");
int n=sc.nextInt();
boolean result=isprime(n);
System.out.println("given number"+n+"is prime"+result);
}
Static boolean isprime(int n){
int factor = 0;
for(int i = 1;i <=n; i++)
{
if(n % i ==0)
{
factor++;
}
}
retrun factor == 2;
}

