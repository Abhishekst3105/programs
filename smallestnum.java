import java.util.Scanner;
class smallestnum
{
public static void main(String[]args)
{

Scanner sc = new Scanner(System.in);

System.out.println("Enter the value of n");
int n=sc.nextInt();
int bigd=-9;
do{
int d=n%10;
if (d>bigd)
bigd=d;
n=n/10;
}while (n!=0);
System.out.println("Biggest digit is"+bigd);
}
}
