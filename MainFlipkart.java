class Flipkart
{
String username;
String password;

public Flipkart(String username,String password)
{
this:username=username;
this:password=password;
}
void FlipkartInfo()
{
System.out.println("username:"+username);
System.out.println("password:"+password);
}
public void makepayment(String card)
{
System.out.println("payment is useing card:");
}
public void makepayment(String upi)
{
 System.out.println("payment is useing upi ID:");

{
System.out.println("payment is useing cash:");
}
class MainFlipkart
{
public static void main(String [] args)
{
 Flipkart user1 = new Flipkart("abhi_st", "abhi@123");

user1.makepayment("card");
user1.makepayment("779504715@ybl");
user1.makepayment();
}
}
}



