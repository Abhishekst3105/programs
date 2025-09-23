import java.util.Scanner;
class digitnum
{
public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
int n =sc.nextInt();
if(n>99 && n<1000)
System.out.println(n +"is a three  digit number");
else
System.out.println(n +" is not three digit numbrt");
}
}