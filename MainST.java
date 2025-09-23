import java.util.Scanner;

 class MainST
{
    public static void main(String[] args)
 {
 Scanner sc = new Scanner(System.in);
        System.out.println("Enter the n value");
int n = sc.nextInt();
String st="non-Zero";
if(n==0)
st="Zero";
System.out.println(n+"is a"+st);
}
}




