import java.util.*;
class FactorailOfNumber{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int fac = 1;

		if(num > 0){
			for(int i = 1; i <= num; i++){
				fac *= i;
			}
			System.out.println(fac+" is the factorial of the Number "+num);
		}else{
			System.out.println("Invalid Input");
		}
	}
}