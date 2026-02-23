package za.ac.cput;

import za.ac.cput.Domain.Customer;
import za.ac.cput.Factory.CustomerFactory;

public class Main {

    public static void main(String[] args) {
        Customer customer = CustomerFactory.createCustomer("Molly", "More", "molly@email.com");

        if(customer != null) {
            System.out.println("Customer Registered Successfully!\n");
            System.out.println(customer);
        } else {
            System.out.println("Customer Registration Failed.");
        }
    }
}
