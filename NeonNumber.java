import java.util.*;
class NeonNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int sqnum = num * num;
		int sum = 0;

		if(num > 0){
			for(int t = sqnum; t != 0; t = t / 10){
				sum += t % 10;
			}
			if(sum == num){
				System.out.println(num+" is a Neon Number");
			}else{
				System.out.println(num+" is not a Neon Number");
			}
		}else{
			System.out.println("Invalid Input");
		}
	}
}