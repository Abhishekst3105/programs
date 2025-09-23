 import java.util.Scanner;
class Numbers
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the number");
int n=sc.nextInt();
boolean rs=isNumbers(n);
if(rs)
System.out.println(n+"is a maximum");
System.out.println(n+"is a minimum");
}
Static boolean isNumbers(int x)
{
int max=-9,min=9;
do{
int d=n%10;
if(d>max)
max=d;
if(d<min)
min=d;
n=n/10;
}while(n!=0);
return max-min;
}
}



