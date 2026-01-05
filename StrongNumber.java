import java.util.*;
class StrongNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int fac = 1;
		int sum = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				int r = t % 10;
				//System.out.println(r);
				for(int i = 1; i <= r; i++){
					fac *= i;
				}
				sum += fac;
				fac = 1;
				//System.out.println(sum);
			}if(sum == num){
				System.out.println(num+" is a Strong Number");
			}else{
				System.out.println(num+" is not a Strong Number");
			}
			
		}else{
			System.out.println("Invalid Input");
		}
	}
}