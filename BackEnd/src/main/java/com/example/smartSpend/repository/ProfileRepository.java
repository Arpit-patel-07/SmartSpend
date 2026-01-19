package com.example.smartSpend.repository;

import com.example.smartSpend.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile,Long> {

    // select * from Profile where email = ?;
    Optional<Profile> findByEmail(String email);


    // seclect * from Profile where ActivationToken = ?
    Optional<Profile> findByActivationToken(String token);

}
