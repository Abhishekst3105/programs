import java.util.Scanner;

 class smallest
{
    public static void main(String[] args)
 {
 Scanner sc = new Scanner(System.in);
        System.out.println("Enter the a value");
int a = sc.nextInt();
 System.out.println("Enter the b value");
int b = sc.nextInt();
int small=a;
if(b<small)
small=b;
System.out.println("smallest is"+small);
}
}