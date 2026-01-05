import java.util.*;
class PrimeOrComposite{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scanner.nextInt();

		int count = 0;
		
		if(num > 0){
			for(int i = 2; i < num; i++){
				if(num % i == 2){
					count++;
				}
			}
			if(count > 0){
				System.out.println(num+" is a Composite number");
			}else{
				System.out.println(num+" is a Prime Number");
			}
		}else{
			System.out.println("Invalid Input!");
		}
	}
}