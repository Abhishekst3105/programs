class Example
{
public static void main(String[] args)
{
operation op=new operation();
op.number=8976;
System.out.println("sum of digits is:"+op.countDigits());
System.out.println("sum of digits is:"+op.sumofdigits());
System.out.println("sum of digits is:"+op.avgofdigits());
System.out.println("product of digits is:"+op.productofdigits());
System.out.println("biggest digits is:"+op.getbigdigits());
System.out.println("Smallest digit id:"+op.getSmalldigit());
}
}
class operation
{
int number;
int countDigits()
{
int count=0,temp=number;
do{
temp=temp/10;
count ++;
} while(temp!=0);
return count;
}
int productofdigits()
{
int prod=1,temp=number;
do{
prod=prod*temp%10;
temp=temp/10;
}
while (temp!=0);
return prod;
}
double avgofdigits()
{
return(double)Sumofdigits()/countDigits();
}
int getbigdigits()
{
int big=-9,temp=number;
do{
int d=temp%10;
if(d>big)
big=d;
temp=temp/10;
}
while (temp!=0);
return big;
}
int getsmalldigits()
{
int small=9,temp=number;
do{
int d=temp%10;
if (d<small)
small=d;
temp=temp/10;
}
while(temp!=0);
return small;
}
}

