package mss.msblindbox_se184069;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "mss.msblindbox_se184069.services")
public class MsBlindBoxSe184069Application {

    public static void main(String[] args) {
        SpringApplication.run(MsBlindBoxSe184069Application.class, args);
    }

}
