import java.util.*;
class ElementOfAnArray{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("Enter 5 integer");
		for(int i=0;i<arr.length;i++){
			 arr[i]=sc.nextInt();
		}
		for(int ele:arr){
			System.out.print(ele+" ");
		}
	}
}
