class Employe
{
int id;
String name;
double sal;
Employe(int id,String name,double sal)
{
this.id=id;
this.name=name=;
this.sal=sal
}
Employe(String name,double sal,int id)
{
this.name=name;
this.sal=sal;
this.id=id;
}
Employe(double sal, String name,int id)
{
this.sal=sal;
this.name=name;
this.id=id;
}
void EmployeInfo()
{
System.out.println("id is:"+id);
System.out.println("name is:"+name);
System.out.println("sal is:"+sal);
}
class MainEmploye
{
public static void main(String[] args)
{
Employe e1=new employe(001,"Abhi",50000.0);
e1.EmployeInfo();
Employe e2=new employe("Basava",50000.0,002);
e2.EmployeInfo();
Employe e3=new employe(50000.0,"Abhi",003);
e3.EmployeInfo();
}
}





