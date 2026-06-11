package com.arrays;

public class HeapOperations {

	static int[] heap;
	static int capacity;
	static int size;
	
	public HeapOperations(int _capacity) {
		capacity = _capacity;
		size = 0;
		heap = new int[capacity];
	}
	
	public void insert(int value) {
		if(size == capacity) {
			System.out.println("Heap is full");
			return;
		}
		
		size = size+1;
		heap[size] = value;
		heapify(size);
	}
	
	public void heapify(int index) {
		int parent = index/2;
		
		while(heap[index] > heap[parent] && index > 1) {
			int temp = heap[index];
			heap[index] = heap[parent];
			heap[parent] = temp;
			
			index = parent;
			parent = index/2;
		}
	}
	
	public void delete(int index) {
		heap[index] = heap[size];
		heap[size] = 0;
		size = size-1;
		int i = index;
		while(i < size) {
			int l = 2 * i;
			int r = l + 1;
			int largest = (heap[l] > heap[r])? l : r;
			
			if(heap[largest] > heap[i]) {
				int temp = heap[largest];
				heap[largest] = heap[i];
				heap[i] = temp;
				i = largest;
			}else {
				return;
			}
		}
	}

	public void printHeap() {
		for(int i=1;i<= size;i++) {
			System.out.println(heap[i]);
		}
	}
	
	public static void main(String[] args) {

		HeapOperations obj = new HeapOperations(10);
		heap[1] = 50;
		heap[2] = 40;
		heap[3] = 45;
		heap[4] = 30;
		heap[5] = 20;
		heap[6] = 35;
		heap[7] = 10;
		size = 7;
//		obj.printHeap();
		
		obj.insert(60);
		
		obj.printHeap();
		System.out.println("After deletion");
		obj.delete(1);
		obj.printHeap();
	}

}
