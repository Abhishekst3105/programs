class MainRunner1
{
public static void main(String []args)
{
pen p1=new pen();
p1.cname="Art line";
p1.price="20.50";
p1.colour="black";

pen p2=new pen();
p2.cname="camel";
p2.price="25.50";
p2.colour="black";

System.out.println("Artline info");
System.out.println("p1.cname");
System.out.println("p1.price");
System.out.println("p1.colour");

System.out.println("camel info");
System.out.println("p2.cname");
System.out.println("p2.price");
System.out.println("p2.colour");
}
}
class Pen
{
String cname;
double price;
String colour;
}



