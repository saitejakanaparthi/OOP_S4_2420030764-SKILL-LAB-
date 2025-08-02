package operatorsquestions;
import java.util.Scanner;
public class BitwiseOperators {
	public static void main(String[] args) {
		
		
		System.out.println("Enter any two numbers: ");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();	
		System.out.println("Performed AND operator on given numbers: "+(a&b));
		System.out.println("Performed OR operator on given numbers: "+(a|b));
		System.out.println("Performed XOR operator on given numbers: "+(a^b));
		System.out.println("Performed COMPLEMENT operator on given numbers: "+(~b));
		System.out.println("Performed COMPLEMENT operator on given numbers: "+(~a));

		
	}
}



