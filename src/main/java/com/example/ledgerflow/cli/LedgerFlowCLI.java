package com.example.ledgerflow.cli;

import com.example.ledgerflow.entity.Customer;
import com.example.ledgerflow.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.yaml.snakeyaml.tokens.ScalarToken;

import java.util.Optional;

import java.util.Scanner;

@Component
public class LedgerFlowCLI implements CommandLineRunner {
    private final CustomerService customerService;

    public LedgerFlowCLI(CustomerService customerService) {
        this.customerService = customerService;
    }
    public void print(String message){
        System.out.print(message);
    }
    public void println(String message){
        System.out.println(message);
    }


    @Override
    public void run(String... args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        while (true) {
        println("1. List customers");
        println("2. Create customer");
        println("3. Update customer");
        println("0. Exit");
        print("Choose an option: ");

        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                for (Customer customer : customerService.getAllCustomers()) {
                    println(customer.getId()+ "|"
                            + customer.getFirstName()+ "|"
                            + customer.getLastName()+ "|");
                }
                break;
            case "2":
                println("Enter first name: ");
                String firstName = scanner.nextLine();
                println("Enter last name: ");
                String lastName = scanner.nextLine();
                println("Enter email: ");
                String email = scanner.nextLine();
                print("Enter password hash ( just test data): ");
                String passwordHash = scanner.nextLine();

                Customer createdCustomer = customerService.createCustomer
                        (firstName, lastName, email, passwordHash);
                println("Customer created with ID: " + createdCustomer.getId());

                break;
            case "3":
                print("Enter ID: ");

                try {
                    Long id = Long.parseLong(scanner.nextLine());
                    Optional<Customer> result = customerService.getCustomerById(id);

                    if (result.isPresent()) {
                        Customer foundCustomer = result.get();
                        println("Customer found with ID: " + foundCustomer.getId() +
                                " " + foundCustomer.getLastName());
                    } else {
                        println("Customer not found with ID: " + id);
                    }
                }
                    catch (NumberFormatException e) {
                        println("Invalid ID, Enter valid numeric ID");
                    }
                    break;

                case "0":
                    println("Leaving menu");
                    return;

                    default:
                        println("Invalid choice. Try again");
        }

        println(choice + " has been selected.");
}
    }
}

