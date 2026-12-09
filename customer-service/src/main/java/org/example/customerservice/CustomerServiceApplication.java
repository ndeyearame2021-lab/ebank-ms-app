package org.example.customerservice;
import java.util.List;
import org.example.customerservice.entities.Customer;
import org.example.customerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner  commandLineRunner(CustomerService customerService) {
        return args -> {
            List<String> names = List.of("Yacine", "Salla", "Idy");
            names.forEach(name->{
                customerService.saveCustomer(Customer.builder()
                        .name(name).email(name+"@gmail.com")
                        .build());
            });
        };
    }

}
