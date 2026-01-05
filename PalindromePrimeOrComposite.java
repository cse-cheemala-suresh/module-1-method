import java.util.*;
class PalindromePrimeOrComposite{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int rem = 0;
		int rev = 0;
		int count = 0;

		if(num > 0){
			for(int t = num; t != 0; t = t / 10){
				for(int i = 2; i < num; i++){
					if(num % i == 0){
						count++;
					}
				}
				rem = t % 10;
				rev = (rev * 10) + rem;
			}
			if(rev == num && count > 0){
				System.out.println(num+" is a Palindrone Composite Number");
			}else if(rev == num && count == 0){
				System.out.println(num+" is a Palindrome Prime");
			}else if(rev != num && num > 0){
				System.out.println(num+" is a Non-Palindrome Composite Number");
			}else{
				System.out.println(num+" is a Non-Palindroen Prime Number");
			}
		}else{
			System.out.println("Invalid Input");
		}
	}
}