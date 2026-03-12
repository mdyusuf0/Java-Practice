 class Node{
   String Value;
     Node next;
 }

class LL{
   Node head;
   Node temp = new Node();
	  
   public void InsertFirst(String Value){
	   Node node =  new Node();
	   node.Value = Value;
	   node.next = head;
	   head =node; 
   }
   
   public void InsertLast(String Value){
	  Node node = new Node();
	  node.Value= Value;
	  node.next= null;
	  if (head==null){
		  head=node;
		  return;
	  }
	  
	   temp=head;
	   while(temp.next != null){
		   temp =temp.next;
	   }
	    temp.next = node;
   }
   
   public void Print(){
	   
	   if(head.next == null){
		   System.out.println(head.Value);
		   return;
	   }
	   
		   temp = head;
	   while(temp !=null){
		   System.out.println(temp.Value);
		   temp = temp.next;
	    
	   }
   }
   
    //  public static void Delete(String Value){
    //}
}
public class Linked{
	public static void main(String...a){
		LL list = new LL();
		list.InsertFirst("30");
		list.InsertFirst("20");
		list.InsertFirst("10");
		list.InsertLast("40");
		list.Print();
	}
}