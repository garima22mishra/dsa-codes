

public class ArraysDemo {
	
	public static void main(String[] args) {
		//ArraysDemo obj=new ArraysDemo();
		int [] arr= {0, 1, 0, 1, 0, 0, 1, 1, 1, 0};
		int n=arr.length;
		int left=0;
		for(int i=0;i<n;i++) {
			if(arr[i]==0) {
				int temp=arr[i];
				arr[i]=arr[left];
				arr[left]=temp;
				++left;
			}
		}
		for(int a:arr)
			System.out.print(a);
	}

}
