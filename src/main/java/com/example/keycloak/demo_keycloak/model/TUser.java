package com.example.keycloak.demo_keycloak.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_user")
@Getter
@Setter
public class TUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name ="user_name")
    private String userName;

    @Column(name ="user_lastname")
    private String userLastname;

    @Column(name ="login")
    private String login;

    @Column(name ="sub")
    private String sub;

    @Column(name ="email")
    private String email;

    @Column(name ="session_id")
    private String sessionId;
}
