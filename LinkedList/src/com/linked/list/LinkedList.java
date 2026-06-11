
/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/


public class LinkedList
{
	class Node{
    int key;
    Node next;
    Node(int key){
        this.key=key;
        next=null;
        }
    }
	Node head;
	void push(int new_data){
	    Node new_node=new Node(new_data);
	    new_node.next=head;
	    head=new_node;
	}
	void insertAfter(Node prev_node,int new_data){
	    if(prev_node==null){
	        System.out.println("prev node is null");
	        return;
	    }
	    Node new_node=new Node(new_data);
	    new_node.next=prev_node.next;
	    prev_node.next=new_node;
	}
	void append(int new_data){
	    if(head==null){
	        head=new Node(new_data);
	        return;
	    }
	    Node new_node=new Node(new_data);
	    new_node.next=null;
	    
	    Node last=head;
	    while(last.next !=null){
	        last=last.next;
	    }
	    last.next=new_node;
	}
	void printList(){
	    Node tnode=head;
	    while(tnode.next!=null){
	        System.out.println(tnode.key);
	        tnode=tnode.next;
	    }
	}
	
	public static void main(String[] args) {
		LinkedList ll=new LinkedList();
		ll.append(7);
		ll.push(8);
		ll.push(1);
		ll.append(6);
		ll.insertAfter(ll.head.next,4);
		ll.printList();
		//System.out.println(obj.key);
	}
}
