class RamanujanNumber{
	public static void isRamanujanNumber(int num){
		int sum = 0;
		int rem = 0;
		int rev = 0;
		int product = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				sum += t % 10;
			}
			int sumT = sum;
			for(int t = sumT; t != 0; t = t / 10){
				rem = t % 10;
				rev = (rev * 10) + rem;
			}
			product = sum * rev;

			if(product == num){
				System.out.println(num+" is a RamanujanNumber");
			}else{
				System.out.println(num+" is not a RamanujanNumber");
			}
		}else{
			System.out.println("Invalid Input!");
		}
	}
}