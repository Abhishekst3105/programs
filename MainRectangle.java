class Rectangle
{
double length;
double breadth;
Rectangle (double len,double brd)
{
length=len;
breadth=brd;
}
void displayInfo()
{
System.out.println("length is: "+length);
System.out.println("breadth is: "+breadth);
}
}
class MainRectangle
{
public static void main(String[] args)
{
Rectangle r1=new Rectangle(4.3,6.7);
Rectangle r2=new Rectangle(7.8,4.7);
r1.displayInfo();
System.out.println("first Rectangle is");
r2.displayInfo();
System.out.println("second Rectangle is");
}
}