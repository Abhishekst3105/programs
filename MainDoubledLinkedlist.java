class DoubledLinkedlist
{
class Node
{
int data;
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
head=new Node(data);
return;
}
 temp=head;
while(temp.next!=null)
{
temp=temp.next;
}
Node n=new Node(data);
temp next=n;
n.prev=temp;
}
}
class MainDoubledLinkedlist
{
public static void main(String []args)
{
Doublelinkedlist d1=new DoubleLinkedlist();

d1.add(28);
d1.add(56);
d1.add(18);

d1.add(39);
}
}