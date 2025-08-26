import java.util.*;
class AverageOfArray{
	public static void main(String args[]){
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		int sum=0;
		int avg=0;
		System.out.println("Enter 5 integer");
		for(int i=0;i<arr.length;i++){
			 arr[i]=sc.nextInt();
		}
		for(int ele:arr){
			sum+=ele;
		}
		avg=sum/arr.length;
		
		System.out.print("The Sum of all number is="+sum);
		System.out.print("The Avg of all number is="+avg);
		
	}
}