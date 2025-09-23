import java.util.Scanner;
class age
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the age of a person");
int age=sc.nextInt();
if(age>=18)
System.out.println("eligible to vote");
else
System.out.println("not eligible to vote");
}
}