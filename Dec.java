import java.util.Scanner;
class Decoct
{
public static void main(String[] args)
{
Scanner sc=new Scasnner(System.in);
System.out.println("enter the value");
Dec(sc.nextInt());
}
public static void Dec(int n)
{
String Oct "";
while (n!=0)
{
int rem=n%8;
Oct=rem+Oct;
n/=8;
}
System.out.println(Oct)
}
}