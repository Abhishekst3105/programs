import java.util.Scanner;
class Circle
{
public static double areaofCircle(int r)
{
double area = 3.14*r*r;
return area;
}
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
double area = 0;
for(int i=1;i<=3;i++)
{
System.out.println("Enter r and r");
int height = sc.nextInt();
int base = sc.nextInt();
area = area + areaofCircle(r,r);
}
System.out.println("area of Circle:"+area);
}
}