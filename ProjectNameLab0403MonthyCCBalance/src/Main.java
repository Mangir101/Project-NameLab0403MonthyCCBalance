public class Main {

    public static void main(String[] args)
    {
        // Declarations
        double balance;
        double interestRate;
        double monthlyInterestRate;
        double interestMonth1;
        double newBalanceMonth1;
        double interestMonth2;
        double newBalanceMonth2;

        // Initialize values (simulated user input)
        balance = 5000;
        interestRate = 0.17; // 17% annual interest

        // Calculate monthly interest rate
        monthlyInterestRate = interestRate / 12;

        // Month 1 calculations
        interestMonth1 = balance * monthlyInterestRate;
        newBalanceMonth1 = balance + interestMonth1;

        // Month 2 calculations
        interestMonth2 = newBalanceMonth1 * monthlyInterestRate;
        newBalanceMonth2 = newBalanceMonth1 + interestMonth2;

        // Display results
        System.out.println("Credit Card Interest Calculation:");
        System.out.println("Starting Balance: $" + balance);
        System.out.println("Interest for Month 1: $" + interestMonth1);
        System.out.println("Balance after Month 1: $" + newBalanceMonth1);
        System.out.println("Interest for Month 2: $" + interestMonth2);
        System.out.println("Balance after Month 2: $" + newBalanceMonth2);
    }
}
