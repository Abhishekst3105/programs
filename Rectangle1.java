import java.util.Scanner;
class Rectangle1
{
	public static void main(String [] arg)
	{
Scanner kb= new Scanner (System.in);

System.out.println("Enter the length");
double length = kb.nextDouble();
System.out.println("Enter the breadth");
double bredth = kb.nextDouble();
double area =length*bredth;
System.out.println("Area of the rectangle is"+area);
}
}


