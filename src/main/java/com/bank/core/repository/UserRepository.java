package com.bank.core.repository;

import com.bank.core.domain.User; // <--- ВОТ ЭТА СТРОКА ОЧЕНЬ ВАЖНА
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Boolean existsByUsername(String username);
}
