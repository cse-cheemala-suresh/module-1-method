class WapCheck{
	public static void isDeficientPerfectAbunant(int n){
		if(n > 0){
			int sum = 0;
			for(int i = 1; i < n; i++){
				if(n % i == 0){
					sum += i;
				}
			}
			if(sum < n) {
				System.out.println(n+" is a Deficient Number");
			}if(sum == n){
				System.out.println(n+" is a Perfect Number");
			}if(sum > n) {
				System.out.println(n+" is a Abunant Number");
			}
		}else{
			System.out.println("Invalid Number!");
		}
	}
}