package ie.atu.Lab7;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person firstPerson = new Person();
        firstPerson.setName("Liam");
        firstPerson.setAddress("Kilconieron");
        firstPerson.setPhoneNumber("99210");
        System.out.println(firstPerson.toString());

        Customer customer = new Customer();
        System.out.println(customer.toString());

        Customer myCustomer = new Customer("John", "Dublin" , "42280", 72, true);
        System.out.println(myCustomer.toString());

        Customer part1Customer = new Customer("Alan Shearer", "Newcastle", "087 8903452", 1221, true);
        System.out.println(part1Customer.toString());

        Customer part2Customer = new Customer();
        part2Customer.setName("Paul Heyman");
        part2Customer.setAddress("Tilted Towers");
        part2Customer.setPhoneNumber("08673333");
        part2Customer.setCustomerNumber(1002);
        part2Customer.setMailingList(false);
        System.out.println(part2Customer.toString());


    }
}