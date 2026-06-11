package com.arrays;

public class SortingExample {

	static void sort(int[] arr) {
		int length = arr.length;
		int[] result = new int[length];
		
		int i=0, j=length-1;
		
		for(int k=0;k<length;k++) {
			if(arr[k] == 0) {
				result[i] = arr[k];
				i++;
			}else if(arr[k] == 1) {
				result[j] = arr[k];
				j--;
			}
		}
		
		for(int k=0;k<length;k++) {
			System.out.println(result[k]);
		}
	}
	
	public static void main(String[] args) {
		
		int[] array = {1,0,0,1,0,1,1,0,0,1};

		SortingExample.sort(array);
		
	}

}
