import java.util.Scanner;
class JavaApplication {
	public static void execution(){
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Number");
		int s = scanner.nextInt();

		DisariumNumber.isDisarium(s);

		//RamanujanNumber.isRamanujanNumber(s);

		//WapCheck.isDeficientPerfectAbunant(s);

		// System.out.println("Enter the Ending Point of Integer Type");
		// int e = scanner.nextInt();

		// NumberDisplayerSystem.series(s, e);
		// System.out.println();
		// ArthimeticOperation.addition(s, e);
		// ArthimeticOperation.subtraction(s, e);
		// ArthimeticOperation.multiplication(s, e);
		// ArthimeticOperation.division(s, e);
	}
}