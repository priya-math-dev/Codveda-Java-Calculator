package calculator;
import java.util.Scanner;

public class Calculator {
	//Addition
	static int add(int a,int b) {
		return a+b;
	}
	//Subtraction
	static int sub(int a,int b) {
		return a-b;
	}
	
	//Multiplication
	static int multi(int a,int b) {
		return a*b;
	}
	
	//Division
	static double div(int a,int b) {
		try {
			return a/b;
		}
		catch(ArithmeticException e) {
			System.out.println("Error: Cannot divided by zero");
			return 0;
		}
	}
	
	

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("Enter First Number: ");
		int num1=input.nextInt();
		System.out.print("Enter Second Number: ");
		int num2=input.nextInt();
		System.out.print("Choose operation(+,-,*,/): ");
		char op=input.next().charAt(0);
		switch(op) {
		case '+':
			System.out.println("Result= " +add(num1,num2));
			break;
			
		case '-':
			System.out.println("Result= "+ sub(num1,num2));
			break;
		case '*':
			System.out.println("Result= "+ multi(num1,num2));
			break;
		case '/':
			System.out.println("Result= "+div(num1,num2));
			break;
		default :
			System.out.println("invalid operation");
		}
		
		

	}

}
