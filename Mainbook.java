class Book
{
String name;
double price;
int pages;
Book(String name,double price,int pages)
{
this.name=name;
this.price=price;
this.pages=pages;
}
void BookInfo()
{
System.out.println("Book name is="+name);
System.out.println("Book price is="+price);
System.out.println("Book pages is="+pages);
}
}
class Mainbook
{
public static void main(String[] args)
{
System.out.println("Main method started");
Book bk1=new Book("tru",145.56,145);
bk1.BookInfo();
Book bk2=new Book("freedom",765.56,245);
bk2.BookInfo();

Book bk3=new Book("abhi",645.56,295);
bk3.BookInfo();
}
}



