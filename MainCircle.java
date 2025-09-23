class Circle
{
 double PI=3.143;
double radius;
Circle(double radius)
{
radius=radius;
}
void CircleInfo()
{
System.out.println("Radius is:"+radius);
System.out.println("Area is:"+PI*radius*radius);
System.out.println("Circumference is:"+2*PI*radius);
}
}
class Maincircle
{
public static void main(String[] args)
{
Circle c1=new Circle(7.8);
Circle c2=new Circle(3.8);
c1.CircleInfo();
c2.CircleInfo();
}
}
