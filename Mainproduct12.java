class Product1
{
int id;
String name;
double price;
Product1(int id,String name,double price)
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
}
public class Mainproduct12
{
public static void main(String [] args){

System.out.println("Main method started");
Product1 prd1=new Product1(001,"mobile",10000.00);
prd1.ProductInfo();
Product1 prd2=new Product1(002,"laptop",38000.00);
prd2.ProductInfo();
Product1 prd3=new Product1(003,"bag",5432.00);
prd3.ProductInfo();

}

}
