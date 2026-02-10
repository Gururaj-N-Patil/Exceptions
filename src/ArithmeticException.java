import java.util.*;
public class ArithmeticException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Connection established");
		
		try
		{
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Numerator:");
			int numerator = sc.nextInt();
			System.out.println("Ente Denominator:");
			int denominator = sc.nextInt();
			
			int result = numerator / denominator;
			System.out.println(result);
		}
		catch (Exception e)
		{
			System.out.println("Excetion handeled");
		}
		
		System.out.println("Connection Terminated");

	}

}
