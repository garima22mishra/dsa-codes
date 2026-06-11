
public class NewList {

	static class Node{
		int data;
		Node next;
	};

	static Node insert(Node node,int data) {
		if(node==null) {
			node=new Node();
			node.data=data;
			node.next=null;
			return node;
		}
		Node last=node;
		while(last.next!=null) {
			last=last.next;
		}
		Node new_node=new Node();
		last.next=new_node;
		new_node.next=null;
		return new_node;
	}
	
	static Node maxList(Node node1,Node node2) {
		
		Node ptr1=node1,ptr2=node2;
		
		Node root=null,ptr,temp=null;
		
		while(ptr1!=null) {
			temp=new Node();
			temp.next=null;
			if(ptr1.data >ptr2.data)
				temp.data=ptr1.data;
			else
				temp.data=ptr2.data;
			if(root==null)
				root=temp;
			else {
				ptr=root;
				while(ptr.next!=null) {
					ptr=ptr.next;
				}
				ptr.next=temp;
			}
			ptr1 = ptr1.next;  
	        ptr2 = ptr2.next; 
			
	        
		}
		return root;
	}
	static void display(Node node) {
		Node last=node;
		while(last.next!=null) {
			System.out.print(last.data+"->");
			last=last.next;
		}
			
	}
	public static void main(String[] args) {
		Node root1=null,root2=null,root3=null;
		
		root1=insert(root1,5);
		root1=insert(root1,2);
		root1=insert(root1,3);
		root1=insert(root1,8);
		
		root2=insert(root2,1);
		root2=insert(root2,7);
		root2=insert(root2,4);
		root2=insert(root2,5);
		
		root3=maxList(root1,root2);
		display(root3);
	}

}
