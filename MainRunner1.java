class Animal
{
int x=10;
Animal()
{

System.out.println("i am animal");
}
}
class Dog extends Animal
{
int Y=20;
Dog()
{

System.out.println("i am Dog");
}
}
class Mainrunner1
{
public static void main(String[] args)
{
System.out.println("----------");
Dog d1=new Dog();
}
}