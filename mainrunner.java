class Books
{
String cname;
double price;
int pages;
}
class MainRunner
{
public static void main(String[] args)
{
Books p1=new Books();
    p1.cname="Artline";
    p1.price=50;
    p1.pages=145;
Books p2=new Books();
    p2.cname="Camal";
    p2.price=25;
    p2.pages=154;
System.out.println("ArtLine Books Info");
System.out.println(p1.cname+","+p1.price+","+p1.pages);

System.out.println("camal Books Info");
System.out.println(p2.cname+","+p2.price+","+p2.pages);
}
}
