class LL{
 Node head;
class Node{

String data;
Node next;

 Node(String data){
this.data = data;
this.next =null;
}
}

void insertAtFirst(String data)
{
	Node newnode= new Node(data);
	
	if(head==null){
		head = newnode;
		return;
	}
	newnode.next = head;
	head =newnode;
	
	
}

void insertAtLast(String data){
	Node newnode= new Node(data);
        if(head==null){
		head = newnode;
		return;	
		}
	Node Currnode = head;
	while(Currnode.next!= null)
	{
		Currnode = Currnode.next;
	}
	 Currnode.next= newnode;
	 
}

void print(){
		
	Node Currnode = head;
	while(Currnode!= null)
	{
		System.out.print(Currnode.data + " -->");
		Currnode = Currnode.next;
	}
	System.out.print("Null");
	 
}




public static void main(String []args)
{
	LL obj= new LL();
	
	obj.insertAtFirst("a");
	obj.insertAtFirst("is");
	obj.insertAtLast("List");
	obj.insertAtFirst("This");
	obj.print();
}
}