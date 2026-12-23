package com.example.seller.domain;

import com.example.user.domain.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sellerId;

    @Column(nullable = false)   // column은 string,long,enum등 일반값을 매핑할때
    private boolean suspended = false;

    // 차단 상태에 대해 1 - 차단
    public void suspend() {
        this.suspended = true;
    }

    // 차단 상태에 대해 2 - 풀림
    public void activate() {
        this.suspended = false;
    }

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true) // JoinColumn은 다른 엔티티 참조할때 @OneToOne 등과 같이씀
    private User user;

    public Seller(User user) {
        this.user = user;
    }

}