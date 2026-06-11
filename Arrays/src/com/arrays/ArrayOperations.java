package com.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class ArrayOperations {

	public static void print(int[] arr) {

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public static int[] rotate(int[] arr, int k) {
		int l = arr.length;

		if (k == 0) {
			return arr;
		}

		for (int j = 0; j < k; j++) {
			int last = arr[l - 1];

			for (int i = l - 1; i > 0; i--) {
				arr[i] = arr[i - 1];
			}

			arr[0] = last;
		}
		return arr;
	}

	public static void twoSum(int[] arr, int target) {
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			Integer diff = (Integer) (target - arr[i]);

			if (map.containsKey(diff)) {
				System.out.println((map.get(diff) + 1) + "," + (i + 1));
			}

			map.put(arr[i], i);
		}
	}

	public static boolean isValid(String str) {
		Stack<Character> stack = new Stack<>();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch == '(' || ch == '{' || ch == '[') {
				stack.push(ch);
			} else if (ch == ')') {
				if (stack.peek() != '(') {
					return false;
				}
				stack.pop();
			} else if (ch == '}') {
				if (stack.peek() != '{') {
					return false;
				}
				stack.pop();
			} else if (ch == ']') {
				if (stack.peek() != '[') {
					return false;
				}
				stack.pop();
			}
		}

		return stack.isEmpty();
	}

	public static void minMax(int[] arr) {
		int l = arr.length;

		for (int i = 0; i < l - 1; i++) {

			for (int j = 0; j < l - i - 1; j++) {

				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println("Min:" + arr[0] + " Max: " + arr[l - 1]);
	}

	public static int findMaxConsecutiveOnes(int[] a) {
		// Hint: Initialise and declare a variable here to
		// keep track of how many 1's you've seen in a row.
		int maxcount = 0, count = 0;

		for (int i = 0; i < a.length; i++) {
			// Do something with element nums[i].
			if (a[i] == 1) {
				count = 0;
				for (int j = i; j < a.length; j++) {

					if (a[j] == 0) {
						break;
					}
					count++;
				}
			}
			if (count > maxcount) {
				maxcount = count;
			}
		}
		return maxcount;
	}

	public static int[] merge(int[] nums1, int m, int[] nums2, int n) {
		int j = 0;

		for (int i = 0; i < nums1.length; i++) {

			if (i < n && nums2[j] < nums1[i]) {
				int temp = nums1[i];
				nums1[i] = nums2[j];
				nums2[j] = temp;
			} else if (i >= n && nums2[j] != 0) {
				nums1[i] = nums2[j];
				j++;
			}

		}
		return nums1;
	}

	public static int removeDuplicates(int[] nums) {
		int k = 0;
		nums[k++] = nums[0];

		for (int i = 1; i < nums.length; i++) {
			boolean flag = false;
			for (int j = i - 1; j >= 0; j--) {
				if (nums[i] == nums[j]) {
					flag = true;
					break;
				}
			}
			if (!flag) {
				nums[k++] = nums[i];
			}
		}
		return k;
	}

	public static int pivotIndex(int[] nums) {
		int l = nums.length;
		int[] sumL = new int[l];
		int[] sumR = new int[l];
		int pivot = -1;

		for (int i = 0; i < l; i++) {
			sumL[i] = sumLeft(i, nums);
			sumR[i] = sumRight(i, nums);

			if (sumL[i] == sumR[i]) {
				pivot = i;
			}
		}
		return pivot;
	}

	public static int sumRight(int index, int[] nums) {
		int l = nums.length - 1;

		if (index == l) {
			return 0;
		}

		int sum = 0;

		for (int i = index + 1; i <= l; i++) {
			sum += nums[i];
		}
		return sum;
	}

	public static int sumLeft(int index, int[] nums) {

		if (index == 0) {
			return 0;
		}

		int sum = 0;

		for (int i = index - 1; i >= 0; i--) {
			sum += nums[i];
		}
		return sum;
	}

	public static List<Integer> spiralOrder(int[][] matrix) {
		if (matrix.length == 0 || matrix[0].length == 0) {
			return new ArrayList<Integer>();
		}

		int m = matrix.length;
		int n = matrix[0].length;
		ArrayList<Integer> list = new ArrayList<>();
		int top = 0, left = 0;
		int bottom = m - 1, right = n - 1;
		int i = 0;

		while (top <= bottom && left <= right) {
			for (i = left; i <= right; i++) {
				list.add(matrix[top][i]);
			}

			top++;

			for (i = top; i <= bottom; ++i) {
				list.add(matrix[i][right]);
			}
			right--;

			if (top <= bottom) {
				for (i = right; i >= left; i--) {
					list.add(matrix[bottom][i]);
				}
				bottom--;
			}
			if (left <= right) {
				for (i = bottom; i >= top; i--) {
					list.add(matrix[i][left]);
				}
				left++;
			}
		}

		return list;
	}

	public static List<Integer> getRow(int index) {
		ArrayList<Integer> list = new ArrayList<>(index + 1);
		for (int i = 0; i <= index; ++i) {
			list.add(1);
			for (int j = i - 1; j > 0; --j) {
				list.set(j, list.get(j) + list.get(j - 1));
			}
		}
		return list;
	}

	// Sum of n largest elements from m elements
	public static int sumOfNLargestElements(int[] arr, int m) {
		int sum = 0;
		int l = arr.length;

		Arrays.sort(arr);

		for (int i = l - 1; i > m; i--) {
			sum += arr[i];
		}
		return sum;
	}

	public static int binarySearch(int[] arr, int key) {
		int n = arr.length;

		if (n == 0) {
			System.out.println("Empty array found");
			return -1;
		}

		int mid = n / 2;

		if (key == arr[mid])
			return mid;

		if (key > arr[0] && key < arr[mid]) {
			for (int i = 0; i < mid; i++) {
				if (key == arr[i])
					return i;
			}
		} else {
			for (int i = mid + 1; i < n; i++) {
				if (key == arr[i])
					return i;
			}
		}
		return -1;
	}

	public static char find(int n, int m) {
		ArrayList<String> list = new ArrayList<>();
		for(int i=1;i<n+1;i++) {
			if(list.isEmpty()) {
				list.add("a");
			}else if(list.size() == 1) {
				list.add("ab");
			}else {
				ArrayOperations.addElement(list);
			}
		}
		String s = list.get(n-1);
		return s.charAt(m-1);
	}
	
	public static void addElement(ArrayList<String> list) {
		String s = list.get(list.size()-1);
		String[] arr = s.split("");
		String res = "";
		
		for(String ch:arr) {
			if(ch.equals("a"))
				res+="ab";
			else if(ch.equals("b"))
			res+="ba";	
		}
		list.add(res);
	}
	
	public static int hammingWeight(long n) {
        int count = 0;
        while(n > 0){
            long r = n % 10;
            if(r == 1)
                count+=1;
            n = n/10;
        }
        return count;
    }

	public static ArrayList<int[]> printPermutations(int[] nums){
		ArrayList<int[]> res = new ArrayList<>();
		permutations(res,nums,0,nums.length-1);
		return res;
	}
	
	public static void permutations(ArrayList<int[]> res, int[] nums, int l, int h) {
		if(l == h)
			res.add(Arrays.copyOf(nums, nums.length));
		
		for(int i=l;i<=h;i++) {
			swap(nums, l, i);
			permutations(res, nums, l+1, h);
			swap(nums, l, i);
		}
	}
	public static void swap(int[] nums, int i, int j) {
		int temp = nums[i];
		nums[i] = nums[j];
		nums[j] = temp;
	}
	
	public static void main(String[] args) {
//		int[] arr = new int[] { 3, 5, 12, 9, 10, 14, 7 };
//
//		ArrayOperations.twoSum(arr, 17);
//
//		String str = "[[]][]()"; 
//		boolean valid = ArrayOperations.isValid(str);
//		
//		System.out.println(valid);
//		ArrayOperations.minMax(arr);
//		
//		int[] a = new int[] {0,0,1,0,1,1,1,0,0,1,0,1,1};
//        
//        int num = findMaxConsecutiveOnes(a);
//        System.out.println(num);

//		int[] nums1 = new int[] {1};
//		int[] nums2 = new int[] {0};
//		
//		nums1 = ArrayOperations.merge(nums1, 1, nums2, 0);
//		
//		ArrayOperations.print(nums1);
//		
//		int[] nums = new int[] {1,1,2};
//		int k = ArrayOperations.removeDuplicates(nums);
//		
//		System.out.println(k);

//		int[] nums = new int[] {2,1,-1};
//		int k = ArrayOperations.pivotIndex(nums);
//		
//		System.out.println(k);

//		int[][] matrix = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
//		List<Integer> list = ArrayOperations.spiralOrder(matrix);
//
//		for (Integer i : list) {
//			System.out.println(i);
//		}

//		List<Integer> row = ArrayOperations.getRow(4);
//		for (Integer i : row) {
//			System.out.println(i);
//		}
//		int[] arr = { 11, 4, 8, 34, 1, 6, 9 };
////		int sum = ArrayOperations.sumOfNLargestElements(arr, 3);
////		System.out.println(sum);
//		Arrays.sort(arr);
//		int binarySearch = ArrayOperations.binarySearch(arr, 8);
//		System.out.println(binarySearch);
		
//		System.out.println(ArrayOperations.find(3, 2));
		
//		System.out.println(ArrayOperations.hammingWeight(1110001));
		ArrayList<int[]> list = ArrayOperations.printPermutations(new int[]{1,2,3});
		for(int[] i:list) {
			for(int j : i) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}

}
