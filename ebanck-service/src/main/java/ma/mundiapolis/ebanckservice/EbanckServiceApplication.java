package ma.mundiapolis.ebanckservice;

import ma.mundiapolis.ebanckservice.entities.BankAccount;
import ma.mundiapolis.ebanckservice.services.EbankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EbanckServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbanckServiceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(EbankService ebankService) {
        return args -> {
            for(int i=1;i<=3;i++){
                for (int j=1;j<5;j++){
                    ebankService.save(BankAccount.builder()
                                    .type(Math.random()>0.5? "CURRENT-ACCOUNT":"SAVING-ACCOUNT")
                                    .balance(1000+Math.random()*60000)
                                    .customerId(i)
                            .build());
                }
            }

        };
    }

}
