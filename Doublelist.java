class Doublelist
{
class Node
{
int data
Node preq;
Node next;
Node(int data)
{
this.data=data;
}
}
Node head;
void add(int data)
{
if(head==null)
{
head=new Node(data)
return;
}
Nodetemp=head;
while(temp.next!=null)
{
temp=temp.next;
}
Node n=new Node(data);
temp next=n;
n.prev=temp;
}
}
class MainDoublelist
{
public static void main(String []args)
{
Doublelinkeslist d1=new DoubleLinkedlist();

dl.add(28);

dl.add(56);

dl.add(18);

dl.add(39);
}
}