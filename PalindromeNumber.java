import java.util.*;
class PalindromeNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int rem = 0;
		int rev = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				rem = t % 10;
				rev = (rev * 10) + rem;
			}
			if(rev == num){
				System.out.println(num+" is a Palindrome Number");
			}else{
				System.out.println(num+" is not a Palindrone Number");
			}
		}else{
			System.out.println("Invalid Input!");
		}
	}
}