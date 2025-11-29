import java.util.Scanner;

public class CinemaTicket
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double price = 0;

        
        System.out.print("Enter age group (1=Child, 2=Adult, 3=Senior): ");
        int age = sc.nextInt();

        if (age == 1) price = 150;
        else if (age == 2) price = 250;
        else if (age == 3) price = 200;

        
        System.out.print("Enter movie language (1=Nepali, 2=Hindi, 3=English): ");
        int movieLanguage = sc.nextInt();
        if (movieLanguage == 2) price = price + 50;   
        else if (movieLanguage == 3) price = price + 100; 
       
        System.out.print("Are you a student? (yes/no): ");
        String student = sc.next();

        if (student.equals("yes"))
            price = price - price * 0.20;

      
        System.out.print("Is it a festival day? (yes/no): ");
        String festival = sc.next();

        if (festival.equals("yes"))
            price = price - price * 0.15;

      
        System.out.println("Final Ticket Price = Rs. " + price);
    }
}
