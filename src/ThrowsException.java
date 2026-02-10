import java.util.Scanner;

public class ThrowsException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method execution started");
		try {
		devide();
		} catch (Exception e) {
			System.out.println("Exception handeled in Main method");
		}
		System.out.println("Main method executed");

	}
	
	static void devide()  throws Exception {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Division started");
			System.out.println("Enter numerator:");
			int numerator = sc.nextInt();
			System.out.println("Enter denominator:");
			int  denominator = sc.nextInt();
			
			int res = numerator / denominator;
			System.out.println(res);
		} catch(Exception e) {
			System.out.println("Exception handled in divide method");
			throw e;
		}
		finally {
		System.out.println("Division excecuted");
		}
	}

}
