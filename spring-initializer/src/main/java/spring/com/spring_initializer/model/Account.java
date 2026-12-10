package spring.com.spring_initializer.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long account_id;
    @Column(nullable = false)
    private String accountName;
    @Column(nullable = false)
    private String accountMail;
    @Column(nullable = false)
    private String accountPassword;
    @Column(nullable = false)
    private String accountPhone;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User users;



}

