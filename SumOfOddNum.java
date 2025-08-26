import java.util.Scanner;
class SumOfOddNum{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int sum=0;
int start=1;
System.out.println("Enter number");
int num=sc.nextInt();
for(int i=start;i<=num;i++){
	if(i%2!=0){
		sum=sum+i;
	}
}
System.out.println("The sum of odd Number from "+start+" to "+num+" is "+sum);
}
}