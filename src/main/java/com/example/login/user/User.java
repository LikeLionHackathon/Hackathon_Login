package com.example.login.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
//username 고유하게 처리하게 ..
@Table(name="users", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private String email;

}
