package org.example.ebankservice.repository;
import java.util.List;

import org.example.ebankservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount,String> {
 List<BankAccount> findByCustomerId(Long id);
}
