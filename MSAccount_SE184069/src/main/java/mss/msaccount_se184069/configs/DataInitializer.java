package mss.msaccount_se184069.configs;

import mss.msaccount_se184069.pojos.SystemAccounts;
import mss.msaccount_se184069.repositories.SystemAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SystemAccountRepository repository;

    public DataInitializer(SystemAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            List<SystemAccounts> accounts = List.of(
                    new SystemAccounts("adminsys", "admin@blindboxes.vn", "@2", 1, true),
                    new SystemAccounts("johndoe", "john@blindboxes.vn", "@2", 4, true),
                    new SystemAccounts("modmichel", "michel@blindboxes.vn", "@2", 2, true),
                    new SystemAccounts("vanvan", "vanavan@blindboxes.vn", "@2", 4, false),
                    new SystemAccounts("devops", "dev@blindboxes.vn", "@2", 3, true)
            );
            repository.saveAll(accounts);
            System.out.println("✅ Đã khởi tạo dữ liệu mặc định cho bảng accounts");
        } else {
            System.out.println("ℹ️ Dữ liệu đã tồn tại, bỏ qua khởi tạo");
        }
    }
}

