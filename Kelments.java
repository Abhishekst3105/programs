class Kelments
{
public void rotateleft(int k)
{
k=k%size();
if(k==0)
return;
node tail=head,found=null;
while (tail.next!=null)
{
if(k==1)
{
found=tail;
}
tail=tail.next;
k--;
}
tail.next=head;
head=found.next;
found.next=null;
}
}