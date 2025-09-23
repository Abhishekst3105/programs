class Laptop
{
String brand;
String color;
double price;
Laptop(String brand,String color,double price)
{
this.brand=brand;
this.color=color;
this.price=price;
}
void LaptopInfo()
{
System.out.println("Laptop brand is:"+brand);
System.out.println("Laptop color is:"+color);
System.out.println("Laptop price is:"+price);
}
}
class Mainlaptop
{
public static void main(String[] args)
{
System.out.println("Main method started");
Laptop lpt1=new Laptop("HP","black",50000.00);
lpt1.LaptopInfo();
Laptop lpt2=new Laptop("DELL","silver",325000.00);
lpt2.LaptopInfo();
Laptop lpt3=new Laptop("lenevo","black",11000.00);
lpt3.LaptopInfo();
}
}







