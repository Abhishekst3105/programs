import java.util.Scanner;
class Numberdec
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
String dec ="";
System.out.println("enter the number");
while(n!=0);
{
int rem = n%2;
dec = rem + dec;
n/=2;
}
System.out.println(dec);
}
}