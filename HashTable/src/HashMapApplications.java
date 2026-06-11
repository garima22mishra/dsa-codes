import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

public class HashMapApplications {
	public static boolean isIsomorphic(String s, String t) {
        int l1 = s.length(), l2 = t.length();

        if(l1 != l2) return false;

        HashMap<Character, Character> map = new HashMap<>();
        for(int i=0;i<l1;i++){
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if(map.containsKey(ch1) || map.containsValue(ch2)){
                if( map.get(ch1) == null || map.get(ch1) != ch2){
                    return false;
                }
            }

            map.put(ch1,ch2);
        }
        return true;
        
	}
	
	 public static int firstUniqChar(String s) {
	        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

	        for(int i=0;i<s.length();i++){
	            char ch = s.charAt(i);
	            if(map.containsKey(ch)){
	                map.put(ch, map.get(ch)+1);
	            }else{
	                map.put(ch, 1);
	            }
	        }
	        char ch = '0';
	        for(Character c : map.keySet()){
	            if(map.get(c) == 1){
	                ch = c;
	                break;
	            }
	        }
	        for(int i=0;i<s.length();i++){
	            if(s.charAt(i) == ch){
	                return i;
	            }
	        }
	        return -1;
	    }
	
	 public static List<List<String>> groupAnagrams(String[] strs) {
	        HashMap<String, ArrayList<String>> map = new HashMap<>();

	        for(String s : strs){
	            char[] ch = s.toCharArray();
	            Arrays.sort(ch);
	            ch.toString();
	            String key = new String(ch);
	            ArrayList<String> list = new ArrayList<>();
	            
	            if(map.containsKey(key)){
	                list = map.get(key);
	            }

	            list.add(s);
	            map.put(key, list); 
	        }
	        List<List<String>> result = new ArrayList<>();

	        for(String s : map.keySet()){
	            result.add(map.get(s));
	        }
	        return result;
	    }

	 public static int numJewelsInStones(String jewels, String stones) {
	        int count = 0;
	        for(int i=0;i<stones.length();i++){
	            char ch = stones.charAt(i);
	            if(jewels.contains(""+ch)){
	                count++;
	            }
	            
	        }
	        return count;
	    }
	 
	 public static int lengthOfLongestSubstring(String s) {
	        HashSet<Character> set = new HashSet<>();
	        int currCount = 0;
	        int maxCount = Integer.MIN_VALUE;

	        for(int i=0;i<s.length();i++) {
	        	if(set.add(s.charAt(i))) {
	        		currCount+=1;
	        	}else {
	        		if(currCount > maxCount) {
	        			maxCount = currCount;
	        		}
	        		currCount = 0;
	        		set.clear();
	        		set.add(s.charAt(i));
	        		currCount+=1;
	        	}
	        }
	        
	        if(currCount > maxCount) {
    			maxCount = currCount;
    		}
	        return maxCount;
	    }
	public static void main(String[] args) {
//		String s = "badc";
//		String t = "baba";
//		boolean isomorphic = HashMapApplications.isIsomorphic(s, t);
//		System.out.println(isomorphic);
//		s = "loveleetcode";
//		int firstUniqChar = HashMapApplications.firstUniqChar(s);
//		System.out.println(firstUniqChar);
//		String[] strs = {"eat","tea","tan","ate","nat","bat"};
//		List<List<String>> groupAnagrams = HashMapApplications.groupAnagrams(strs);
//		
//		
//		
//		for(List<String> i : groupAnagrams) {
//			boolean isFirst = true;
//			System.out.print("[");
//			for(String str : i) {
//				if(isFirst) {
//					isFirst = false;
//					System.out.print(str);
//				}else {
//					System.out.print(", "+str);
//				}
//			}
//			System.out.print("]");
//			System.out.println();
//		}
		
//		String j = "aA";
//		String stones = "aAAbbbb";
//		
//		int numJewelsInStones = HashMapApplications.numJewelsInStones(j, stones);
//		System.out.println(numJewelsInStones);
		
		String substring = "aab";
		int lengthOfLongestSubstring = HashMapApplications.lengthOfLongestSubstring(substring);
		System.out.println(lengthOfLongestSubstring);
		
	}
}
