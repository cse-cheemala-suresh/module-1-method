import java.util.*;
class AmstrongNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter Number : ");
		int num = scanner.nextInt();

		int sum = 0;
		int count = 0;
		int r = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				count++;
			}
			for(int t = num; t != 0; t = t / 10){
				r = t % 10;
				sum += Math.pow(r, count);
			}
			if(sum == num){
				System.out.println(num+" is a Amstrong Number");
			}else{
				System.out.println(num+" is not a Amstrong Number");
			}
		}else{
			System.out.println("Invalid Input");
		}
	}
}