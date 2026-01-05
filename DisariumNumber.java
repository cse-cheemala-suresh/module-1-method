class DisariumNumber{
	public static void isDisarium(int num){
		int count = 0;
		int sum = 0;
		int rem = 0;
		int pow = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				count++;
			}
			for(int t = num; t != 0; t = t / 10){
				rem = t % 10;
				pow =(int) Math.pow(rem, count);
				sum += pow;
				count--;
			}
			if(sum == num){
				System.out.println(num+" is a DisariumNumber");
			}else{
				System.out.println(num+" is not a DisariumNumber");
			}
		}else{
			System.out.println("Invalid Input");
		}
	}
}