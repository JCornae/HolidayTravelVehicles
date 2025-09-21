import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer("C001", "Alice", "123 Main St", "0812345678");
        Salesperson sp = new Salesperson("S001", "Bob", "0898765432");
        Vehicle v = new Vehicle("V001", "Camry", "2.0G", 2022, "Toyota", 850000.00);
        TradeInVehicle tiv = new TradeInVehicle("T001", "Honda", "Civic", 2015);
        Option opt = new Option("O001", "Sunroof", 30000.00);
        Invoice inv = new Invoice("INV001", new Date(), 820000.00, 50000.00, 3000.00, 200000.00, 673000.00, true);

        System.out.println(customer);
        System.out.println(sp);
        System.out.println(v);
        System.out.println(tiv);
        System.out.println(opt);
        System.out.println(inv);
    }
}
