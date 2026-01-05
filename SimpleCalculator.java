import java.util.*;
class SimpleCalculator{
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		// System.out.println("Choices of operation");

		// System.out.println("1. Addition");
		// System.out.println("2. Subtraction");
		// System.out.println("3. Multiplication");
		// System.out.println("4. Division");
		// System.out.println("5. Exit");

		// System.out.println("Enter your choice");
		// int operation = scanner.nextInt();


		boolean condition = true;
		do{

			System.out.println("Choices of operation");

			System.out.println("1. Addition");
			System.out.println("2. Subtraction");
			System.out.println("3. Multiplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");

			System.out.println("Enter your choice");
			int operation = scanner.nextInt();

			switch(operation){
				case 1:{
					System.out.println("Enter your First Integer Number:");
		 			int firstInt = scanner.nextInt();

					System.out.println("Eter your Second Integer Number:");
					int secondInt = scanner.nextInt();

					int a = Math.addExact(firstInt, secondInt);
					System.out.println("Addition of "+firstInt+" and "+secondInt+" is : "+a);
					break;
				}
				case 2:{
					System.out.println("Enter your First Integer Number:");
		 			int firstInt = scanner.nextInt();

					System.out.println("Eter your Second Integer Number:");
					int secondInt = scanner.nextInt();
					
					int s = Math.subtractExact(firstInt, secondInt);
					System.out.println("Subtraction of "+firstInt+" and "+secondInt+" is : "+s);
					break;
				}
				case 3:{
					System.out.println("Enter your First Integer Number:");
		 			int firstInt = scanner.nextInt();

					System.out.println("Eter your Second Integer Number:");
					int secondInt = scanner.nextInt();
					
					int m = Math.multiplyExact(firstInt, secondInt);
					System.out.println("Multiplication of "+firstInt+" and "+secondInt+" is : "+m);
					break;
				}
				case 4:{
					System.out.println("Enter your First Integer Number:");
		 			int firstInt = scanner.nextInt();

					System.out.println("Eter your Second Integer Number:");
					int secondInt = scanner.nextInt();
					
					if(secondInt == 0){
						System.out.println("Division with 0 not Possible");
					}
					
					int d = Math.floorDiv(firstInt, secondInt);
					int r = Math.floorMod(firstInt, secondInt);
					System.out.println("Division of "+firstInt+" and "+secondInt+" is "+d+" and remainder is "+r);
					break;
				}
				case 5:{
					condition = false;	
					System.out.println("Thank You! Visit Again");
					break;
				}
				default:{
					System.out.println("Invalid Input! Please Try Again");
				}
			}
		}while(condition);
	}
}