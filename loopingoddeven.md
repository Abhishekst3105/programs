import java.util.Scanner;

class loopingoddeven

{

public static void main(String\[]args)

{



Scanner sc = new Scanner(System.in);



System.out.println("Enter the value of n");

int n=sc.nextInt();

int esum=0 , osum=0;

while (n>0)

{

if (n%2==0)

esum=osum+n;

else

esum=osum+n;

n--;

}

System out.println("sum of even"+esum);

System out.println("sum of odd"+eodd);

}

}

