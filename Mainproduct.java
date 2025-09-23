class Product
{
int id;
String name;
double price;
Product(int id,String name,double price)
{
this.id=id;
this.name=name;
this.price=price;
}
void ProductInfo()
{
System.out.println("product id is:"+id);
System.out.println("product name is:"+name);
System.out.println("product price is:"+price);

}
public class Mainproduct
{
public static void main(String [] args){

System.out.println("Main method started");
Product prd1=new Product(001,"mobile",10000.00);
Product prd2=new Product(002,"laptop",38000.00);
Product prd3=new Product(003,"bag",5432.00);

/*prd1.ProductInfo();
System.out.println("Product mobile is:"+mobile);
prd2.ProductInfo();
System.out.println("Product laptop is:"+laptop);
prd3.ProductInfo();
System.out.println("Product bag is:"+bag);*/
}
}
}
