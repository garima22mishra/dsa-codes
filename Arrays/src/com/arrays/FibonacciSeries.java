package com.arrays;

public class FibonacciSeries {
// 0,1,1,2,3,5
	public static void main(String[] args) {
		int prev = 0;
		int curr = 1;
		int next = 0;
		
		System.out.print(prev+",");
		
		for(int i=0;i<50; i++) {
			
			if(next < 50) {
				
			next = prev+curr; // 2
			System.out.print(next+",");
			prev = curr; // 1
			curr = next;
			}
		}

	}

}
