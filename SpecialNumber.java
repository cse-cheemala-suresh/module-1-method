import java.util.*;
class SpecialNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the value");
		int num = scanner.nextInt();

		int sum = 0;
		int product = 1;

		for(int t = num; t != 0; t = t / 10){
			sum += t;
			product *= t;
		}

		if(sum == product){
			System.out.println(num+" is a SpecialNumber");
		}else{
			System.out.println(num+" is not a Special Number");
		}
	}
}