package com.example.keycloak.demo_keycloak.reposytory;

import com.example.keycloak.demo_keycloak.model.TUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TUserRepository extends JpaRepository<TUser, Integer> {
    TUser findByLogin(String login);
}
