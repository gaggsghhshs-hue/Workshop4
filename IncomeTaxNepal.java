import java.util.Scanner;

public class IncomeTaxNepal
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your annual income: ");
        double income = sc.nextDouble();

        double tax = 0;

        if (income > 500000)
        {
            tax = tax + (500000 * 0.01);
            income = income - 500000;
        }
        else
        {
            tax = tax + (income * 0.01);
            System.out.println("Total Tax = NPR " + tax);
            return;
        }
        if (income > 200000)
        {
            tax = tax + (200000 * 0.10);
            income = income - 200000;
        }
        else
        {
            tax = tax + (income * 0.10);
            System.out.println("Total Tax = NPR " + tax);
            return;
        }        
        tax = tax + (income * 0.20);

        System.out.println("Total Tax Payable = NPR " + tax); //If my annual income is 50,000 then 500 would be the tax.
    }
}
