
import java.util.Scanner;

public class simpInterest {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double principle_amount = Myobj.nextDouble();

        System.out.print("Enter the time taken: ");
        double time_taken = Myobj.nextDouble();

        System.out.print("Enter the rate of interest: ");
        double rate = Myobj.nextDouble();

        double simple_interest = (principle_amount * time_taken * rate) / 100;

        System.out.println("Simple Interest = " + simple_interest);

        Myobj.close();
    }
}
