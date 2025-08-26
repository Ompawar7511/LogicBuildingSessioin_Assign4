 import java.util.*;
class LargestElementOfArray{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int[] arr={12,32,123,12,32,13};
		
	  Arrays.sort(arr);
	int largest=arr[arr.length-1];
	  System.out.println(largest);
		
	}
}