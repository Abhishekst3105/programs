class Mobile
{
String brand;
String color;
double price;
Mobile(String brand,String color,double price)
{
this.brand=brand;
this.color=color;
this.price=price;
}
void MobileInfo()
{
System.out.println("Mobile brand is:"+brand);
System.out.println("Mobile color is:"+color);
System.out.println("Mobile price is:"+price);
}
}
class Mainmobile
{
public static void main(String[] args)
{
System.out.println("Main method started");
Mobile mbl1=new Mobile("nothing","black",30000.00);
mbl1.MobileInfo();
Mobile mbl2=new Mobile("samsung","blue",325000.00);
mbl2.MobileInfo();
Mobile mbl3=new Mobile("realme","black",11000.00);
mbl3.MobileInfo();
}
}







