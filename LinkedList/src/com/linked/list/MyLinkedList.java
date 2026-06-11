package com.linked.list;

public class MyLinkedList {

	Node head;
	int length;

	class Node {
		int val;
		Node next;

		Node(int _val) {
			this.val = _val;
		}
	}

	public MyLinkedList() {
		this.head = null;
		this.length = 0;
	}

	public int get(int index) {
		if (index >= length)
			return -1;
		Node node = head;
		int i = 0;
		for (i = 0; i < index; i++) {
			node = node.next;
		}
		return node.val;
	}

	public void addAtHead(int val) {
		Node curr = new Node(val);
		curr.next = head;
		head = curr;
		length++;
	}

	public void addAtTail(int val) {
		if (head == null) {
			addAtHead(val);
		}
		Node node = head;
		while (node.next != null) {
			node = node.next;
		}
		Node curr = new Node(val);
		node.next = curr;
		length++;
	}

	public void addAtIndex(int index, int val) {
		if (index > length)
			return;
		if (index == 0)
			addAtHead(val);
		Node temp = head;
		for (int i = 1; i < index; i++) {
			temp = temp.next;
		}

		Node curr = new Node(val);
		Node next = temp.next;
		temp.next = curr;
		curr.next = next;
		length++;
	}

	public void deleteAtIndex(int index) {
		if (index >= length)
			return;
		if (index == 0) {
			head = head.next;
			length--;
		}
		Node node = head;
		for (int i = 1; i < index; i++) {
			node = node.next;
		}
		node.next = node.next.next;
		length--;
	}

	public static void main(String[] args) {
		MyLinkedList obj = new MyLinkedList();
		obj.addAtHead(1);
		obj.addAtTail(3);
		obj.addAtIndex(1, 2);
		int param = obj.get(1);
		System.out.println(param);
		obj.deleteAtIndex(1);
		param = obj.get(1);
		System.out.println(param);

	}
}
