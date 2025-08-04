package calculator;

import java.util.Scanner;

public class Calculator {
	
	public static double add(double a, double b){
		return a+b;
	}
	
	public static double subtract(double a, double b){
		return a-b;
	}
	
	public static double multiply(double a, double b){
		return a*b;
	}
	
	public static double divide(double a, double b){
		if(b==0){
			System.out.println("cannot divide by zero ");
			
			return 0;
		}
		return a/b;
	}
	
	
	public static void main(String [] args){
		
		Scanner sc = new Scanner(System.in);
		while (true){
			System.out.println("\n Enter the first number: ");
			double num1=sc.nextDouble();
			
			System.out.println("\n Enter the second number: ");
			double num2=sc.nextDouble();
			
			System.out.println("choose operation (+,-,*,/)or type 'exit' to quit: ");
			
			String operation =sc.next();
			
			if(operation.equalsIgnoreCase("exit")){
				System.out.println("Exiting ..");
				break;
			}
			
			double result=0;
			
			if(operation.equals("+")){
				result=add(num1,num2);
			}
			
			else if(operation.equals("-")){
				result=subtract(num1,num2);
			}
			else if(operation.equals("*")){
				result=multiply(num1,num2);
			}
			else if(operation.equals("/")){
				result=divide(num1,num2);
			}
			
			else{
				System.out.println("invalid operation");
				
			}
			System.out.println("Result: "+result);
		}
	}

	

}
