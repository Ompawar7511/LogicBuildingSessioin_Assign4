import java.util.*;
class SumOfAllElement{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int sum=0;
		System.out.println("Enter 5 integer");
		for(int i=0;i<arr.length;i++){
			 arr[i]=sc.nextInt();
		}
		for(int ele:arr){
			sum+=ele;
		}
		System.out.print("The Sum of all number is="+sum);
	}
}