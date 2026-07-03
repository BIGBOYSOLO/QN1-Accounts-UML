public class Main {

    public static void main(String[] args) {

        Customer customer = new Customer("Solomon");

        SavingsAccount s1 =
                new SavingsAccount("S001", 500000, 5);

        CurrentAccount c1 =
                new CurrentAccount("C001", 200000, 100000);

        customer.addAccount(s1);
        customer.addAccount(c1);

        s1.deposit(100000);
        s1.withdraw(200000);
        s1.addInterest();

        c1.withdraw(250000);

        System.out.println(s1.generateStatement());
        System.out.println();

        System.out.println(c1.generateStatement());
        System.out.println();

        System.out.println("Customer Total Worth: "
                + customer.totalWorth());
    }
}
