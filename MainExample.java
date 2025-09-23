class Example
{
void Example(int x,double y)
{
System.out.println(+x+"int and double"+y);
}
void Example(double x,int y)
{
System.out.println(+x+"double and int"+y);
}
}
class MainExample
{
public static void main(String [] args)
{
Example e1=new Example();
e1.Example(8,2.5);
e1.Example(2.5,7);
e1.Example((int)2.3, 2.3);
}
}
