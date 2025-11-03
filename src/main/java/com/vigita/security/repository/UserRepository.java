package com.vigita.security.repository;

import com.vigita.security.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findByEmail(String email);
    //Optional<User> is used to handle the case where no user is found — avoiding NullPointerException
}
