package com.linked.list;

public class InsertAtN {

	Node head;
	
	class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
			this.next = null;
		}
	}
	
	public InsertAtN() {
	}

	public InsertAtN(Node head) {
		super();
		this.head = head;
	}

	void insert(int data, int pos) {
		
		if(head == null) {
			head = new Node(data);
		}
		
		Node new_node = new Node(data);
		
		Node temp = head;
		
		for(int i=1;i<pos-1;i++) {
			temp = temp.next;
		}
		
		if(temp.next == null) {
			temp.next = new_node;
		}
		
		Node temp2 = temp.next;
		temp.next = new_node;
		new_node.next = temp2;
	}

	void insert(int data) {
		
		if(head == null) {
			head = new Node(data);
		}
		
		Node new_node = new Node(data);
		
		Node temp = head;
		
		while(temp.next != null) {
			temp = temp.next;
		}
		
		temp.next = new_node;
	}
	
	
	public static void main(String[] args) {
		InsertAtN obj = new InsertAtN();
		
		obj.head = obj.new Node(1);
		obj.insert(2);
		obj.insert(3);
		obj.insert(4);
		obj.insert(5);
		obj.insert(7, 2);
		
		Node temp = obj.head;
		
		while(temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}

	}

}
