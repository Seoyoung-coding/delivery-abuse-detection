package com.example.customer.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "banned_customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BannedCustomer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;
    private String password;
    private LocalDate unbannedAt;
    private LocalDate bannedAt;
    private String reason;
}
