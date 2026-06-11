package com.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MaximumFrequency {

	public static int maxFrequency(int[] nums, int k) {
		int maxFreq = 0;
		long sum = 0;
		
		Arrays.sort(nums);
		
		for(int left=0,right=0;right<nums.length;++right) {
			sum+= nums[right];
			
			while(sum+k < (long)nums[right]*(right-left+1)) {
				sum-=nums[left];
				left++;
			}
			
			maxFreq = Math.max(maxFreq, right-left+1);
		}
		return maxFreq;
	}
	
	public static List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        int m = l.length;
        List<Integer>[] list = new ArrayList[m];
        for(int i=0;i<m;i++){
            int li = l[i];
            int ri = r[i];
            List<Integer> temp = new ArrayList<>();
            for(int j=li;j<=ri;j++){
                temp.add(nums[j]);
                list[i] = temp;
            }
        }
        List<Boolean> result = new ArrayList<>();
        boolean flag = true;
        for(int i=0;i<m;i++){
            List<Integer> temp = list[i];
            Collections.sort(temp);
            int diff = temp.get(1) - temp.get(0);
            for(int j=2;j<temp.size();j++){
                if(temp.get(j) - temp.get(j-1) != diff){
                    flag = false;
                    break;
                }
            }
            if(flag){
                result.add(true);
            }else{
                result.add(false);
            }
        }
        return result;
    }
	
	public static void main(String[] args) {
//		int [] nums = {1,4,8,13};
		
//		int maxFrequency = MaximumFrequency.maxFrequency(nums, 5);
//		System.out.println(maxFrequency);
		
		int[] nums = {4,6,5,9,3,7};
		int[] l = {0,0,2};
		int[] r = {2,3,5};
		
		List<Boolean> list = MaximumFrequency.checkArithmeticSubarrays(nums, l, r);
		
		System.out.println(list);
	}
}
