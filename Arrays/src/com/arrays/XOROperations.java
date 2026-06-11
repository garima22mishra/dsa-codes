package com.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeSet;

public class XOROperations {

	private String str;

	class InnerClass {
		XOROperations o = new XOROperations();
	}

	public static int onlyNonRepeatingElement(int[] arr) {
		int l = arr.length;
		int res = 0;

		for (int i = 0; i < l; i++) {
			res = res ^ arr[i];
		}

		return res;
	}

	public static void twoNonRepeatingElements(int[] arr) {
		int l = arr.length;
		int res = 0;

		for (int i = 0; i < l; i++) {
			res = res ^ arr[i];
		}

		res = res & (-res);

		int res1 = 0;
		int res2 = 0;

		for (int i = 0; i < l; i++) {

			if ((arr[i] & res) > 0) {
				res1 = res1 ^ arr[i];
			} else {
				res2 = res2 ^ arr[i];
			}
		}

		System.out.println("twoNonRepeatingElements: " + res1 + ", " + res2);
	}

	// Given an integer A, count and return the number of trailing zeroes.
	public static int solve(int n) {
		int result = 0;

		for (int i = 0; i < n; i++) {
			int mask = 1 << i;

			if ((n & mask) == mask) {
				result = i;
				break;
			}
		}
		return result;
	}

	public static int kNonRepeatingElement(int[] arr, int k) {
		int n = arr.length;

		HashMap<Integer, Integer> countMap = new HashMap<>();

		for (int i = 0; i < n; i++) {
			if (countMap.containsKey(arr[i])) {
				countMap.put(arr[i], countMap.get(arr[i]) + 1);
			} else {
				countMap.put(arr[i], 1);
			}
		}

		for (Integer key : countMap.keySet()) {
			if (countMap.get(key) == 1)
				return key;
		}
		return 0;
	}

	public static int cntBits(ArrayList<Integer> A) {
		int sum = 0;
		int l = A.size();

		for (int i = 0; i < l; i++) {
			int j = 0;
			while (j < l) {
				int xor = (int) (A.get(i) ^ A.get(j));
				System.out.println(A.get(i) + "^" + A.get(j) + "=" + xor);

				if (xor != 0) {
					sum += countSetBits(xor);
					System.out.println("Sum is: " + sum);
				}
				j++;
			}
		}

		return sum;
	}

	// Different Bits Sum Pairwise
	public static int countSetBits(int a) {

		int count = 0;

		while (a > 0) {
			a = a & (a - 1);
			count += 1;
		}
		return count;
	}

	public static int findMinXor(ArrayList<Integer> A) {
		Collections.sort(A);

        int min = Integer.MAX_VALUE;
        
        for(int i=0;i<A.size()-1;i++){
                min = Math.min(min, (A.get(i) ^ A.get(i+1)));
            }

        return min;
	}

	public static int countSetBitsTillA(int A) {
        int count = 1;
        int i = A;
        
        if(i == 1){
            return count;
        }
        
        while(i > 0){
            i = i & (i-1);
            count+=1;
        }
        
        solve(--A);
        
        return count;
    }
	
	public static void main(String[] args) {
		int[] arr = { 5, 4, 1, 4, 3, 5, 1, 2 };
//
//		int element = XOROperations.onlyNonRepeatingElement(arr);
//
//		System.out.println("onlyNonRepeatingElement: " + element);
//
		XOROperations.twoNonRepeatingElements(arr);
//
////		        System.out.println("Hello, World!");
////		        HashMap<Object, Integer> m = new HashMap<Object, Integer>();
////		        Object o1 = new Object();
////		        Object o2 = o1;
////		        
////		        m.put(o1,1);
////		        m.put(o2,2);
////		        
////		        System.out.println(m.get(o1));
////
////		        ArrayList<Integer> l = new ArrayList<>(2);
////		        l.add(1);
////		        l.add(1);
////		        l.add(1);
////		        System.out.println(l.size());
//		int[] arr2 = { 2, 2, 1, 5, 1, 1, 2 };
//		element = XOROperations.kNonRepeatingElement(arr2, 3);
//		System.out.println("kNonRepeatingElement : " + element);
//
//		int solve = XOROperations.solve(18);
//		System.out.println(solve);
//
//		ArrayList<Integer> a = new ArrayList<>();
//
//		// 3, 2, 13, 1, 5, 13, 0, 13, 13 
//		a.add(3);
//		a.add(2);
//		a.add(13);
//		a.add(1);
//		a.add(5);
//		a.add(13);
//		a.add(0);
//		a.add(13);
//		a.add(13);
//
//		XOROperations.cntBits(a);
//		
//		System.out.println(XOROperations.findMinXor(a));
//		System.out.println(XOROperations.countSetBits(4));
	}

}
