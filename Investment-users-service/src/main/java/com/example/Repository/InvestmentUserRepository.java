package com.example.Repository;

import com.example.DTO.AuthResponse;
import com.example.Entity.Investmentuser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvestmentUserRepository extends JpaRepository<Investmentuser,Long> {

    Optional<Investmentuser> findByUsername(String username);
    boolean existsByUsername(String username);

    Optional<AuthResponse> findByUsernameAndPassword(String username, String password);
}
