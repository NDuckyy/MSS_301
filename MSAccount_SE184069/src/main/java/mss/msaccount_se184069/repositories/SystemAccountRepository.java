package mss.msaccount_se184069.repositories;

import mss.msaccount_se184069.pojos.SystemAccounts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SystemAccountRepository extends JpaRepository<SystemAccounts, Integer> {
    SystemAccounts findByEmail(String email);
}
