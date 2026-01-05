import java.util.*;
class HarshadNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();
		int sum = 0;
		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				sum += t % 10;
			}
			if(num % sum == 0){
				System.out.println(num+" is a Harshad Number");
			}else{
				System.out.println(num+" is not a Harshad Number");
			}
		}else{
			System.out.println("Invalid Input");
		}
	}
}