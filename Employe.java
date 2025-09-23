class Employe
{
int id;
String name;
long phonenumber;
Employe(int id,String name,long phonenumber)
{
this.id=id;
this.name=name;
this.phonenumber=phonenumber;
}
void EmployeInfo()
{
System.out.println("Employe id is:"+id);
System.out.println("Employe name is:"+name);
System.out.println("Employe phonenumber is:"+phonenumber);
}
}
class Mainemploye
{
public static void main(String[] args)
{
System.out.println("Main method started");
Employe Emp1=new Employe(101,"Abhi",7795047015l);
Emp1.EmployeInfo();
Employe Emp2=new Employe(102,"basya",8317332787l);
Emp2.EmployeInfo();

Employe Emp3=new Employe(103,"dfgk",7896541233l);
Emp3.EmployeInfo();
}
}

