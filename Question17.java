class Question17{
	public static void main(String args[]){
		for(int i=0;i<=5;i++){
			int num=1;
			for(int j=0;j<=i;j++){
				System.out.print(num);
				if(j<i){
					System.out.print("*");
				num+=2;
				}
			}
			System.out.println();
		}
	}
}