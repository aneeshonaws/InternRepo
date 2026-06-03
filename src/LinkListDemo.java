
class Node
{
	Employee data;
	Node next;   
	Node prev;
	public Node(Employee data) 
	{
		this.data=data;
		this.next=null;
		this.prev=null;
	}	
}

public class LinkListDemo {

	public static void main(String[] args) {
	
		Employee e1=new Employee(1001, "Badri", 34);
		Employee e2=new Employee(1002, "Ajit", 22);
		Employee e3=new Employee(1003, "Mira", 23);
		
		
		Node head=new Node(e1);
		head.next=new Node(e2);
		head.next.next=new Node(e3);
		
		while(head!=null)
		{
			System.out.println(head.data);
			head=head.next;
		}
		
		
	}

}
