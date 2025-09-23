import java.util.Scanner;
class Circlec2
{
	public static void main(String[] arg)
	{
		System.out.println("Enter The radius");
		Scanner kb=new Scanner(System.in);
		double radius= kb.nextDouble();
		double area=3.143*radius*radius;
		double cir=2*3.143*radius;
		System.out.println("Radius is"+radius);
		System.out.println("area is"+area);

		System.out.println("circumference is"+cir);



}
}
