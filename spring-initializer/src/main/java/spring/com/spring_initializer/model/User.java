package spring.com.spring_initializer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;
    @Column(nullable = false)
    private String userNif;
    @Column(nullable = false)
    private String userName;
    @Column(nullable = false)
    private String userSurname;
    @Column(nullable = false)
    private String userMail;
    @Column(nullable = false)
    private String userPasswordHash;
    @OneToMany(mappedBy = "users",fetch = FetchType.LAZY)
    private List<Account> accounts = new ArrayList<>();

}



