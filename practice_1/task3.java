import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double m = sc.nextDouble();
        if (m >= 94.5) System.out.println("A");
        else if (m >= 89.5) 
            System.out.println("A-");
        else if (m >= 84.5) 
            System.out.println("B+");
        else if (m >= 79.5) 
            System.out.println("B");
        else if (m >= 74.5) 
            System.out.println("B-");
        else if (m >= 69.5) 
            System.out.println("C+");
        else if (m >= 64.5) 
            System.out.println("C");
        else if (m >= 59.5) 
            System.out.println("C-");
        else  if(m >= 54.5)
            System.out.println("D+");
        else  if(m >= 49.5)
            System.out.println("D");
}
}
