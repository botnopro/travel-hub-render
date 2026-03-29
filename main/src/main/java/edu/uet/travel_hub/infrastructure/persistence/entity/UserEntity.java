package edu.uet.travel_hub.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String username;
    private String bio;
    private String email;
    private String phoneNumber;
    private String avatarUrl;

    private int postsCount;
    private int followersCount;
    private int followingCount;
}
