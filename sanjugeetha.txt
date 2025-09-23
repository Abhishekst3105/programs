import java.util.Scanner;
class sanjugeetha
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n=sc.nextInt();
if(n%3==0 && n%5==0)
System.out.println("sanju weds geetha");
else if (n%3==0)
System.out.println("sanju");
else if (n%5==0)
System.out.println("geetha");
else
System.out.println("break up");
}
}
