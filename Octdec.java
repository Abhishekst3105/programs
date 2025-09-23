import java.util.Scanner;
class Octdec
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the value");
Octdec(sc.nextInt());
}
public static void Octdec(int n)
{
int p = 0;
int dec = 0;
while(n!=0)
{
int rem = n%10;
dec = dec+rem*power(8,p++);
n /=10;
}

System.out.println(dec);
}
public static int power(int b,int p)
{

int power = 1;
for (int i=1;i<=p;i++)
{

}
return power;

}
}