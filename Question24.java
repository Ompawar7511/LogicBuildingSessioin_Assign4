import java.util.*;
class Question24{
	public static void main(String args[]){
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter Input From User");
		String str1=sc.nextLine();
		String str2="";
		for(int i=0;i<str1.length();i++){
		str2=str1.charAt(i)+str2;
		System.out.println(str2);
		}
	    
	
	}
}