import java.util.Scanner;

public class task2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a = sc.nextInt();
		double b = a;
		
		System.out.println("Area: " + a*a);
		System.out.println("Perimeter: " + 4*a);
		System.out.println("Diagonal: " + Math.sqrt(2)*b);
		
	}

}