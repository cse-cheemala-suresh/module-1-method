import java.util.*;
class DivisorCumFactorDisplayer{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Integer");
		int num = scanner.nextInt();
		System.out.println("Factors of "+num+" are : ");
		for(int i = 1; i <= num; i++){
			if(10 % i == 0){
				System.out.println(i);
			}
		}
	}
}