package classwork;
import java.util.Scanner;
public class LargestofThreeNumbers {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first number:");
		int num1 = sc.nextInt();
		System.out.println("Enter second number:");
		int num2 = sc.nextInt();
		System.out.println("Enter third number:");
		int num3 = sc.nextInt();
		if(num1 > num2 && num1 > num3) {
			System.out.println("num1 is the largest number" + num1);
		}
		else if(num2 > num3 && num3 > num1) {
			System.out.println("num2 is the largest number" + num2);
		}
		else {
			System.out.println("num3 is the largest number" + num3);
		}

	}

}
