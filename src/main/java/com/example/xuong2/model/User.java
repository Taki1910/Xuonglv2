package com.example.xuong2.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "Users")
public class User {
    @Id
    @Nationalized
    @Column(name = "UserName", nullable = false)
    private String userName;

    @Nationalized
    @Lob
    @Column(name = "DisplayName", nullable = false)
    private String displayName;

    @Nationalized
    @Column(name = "Password", nullable = false)
    private String password;

    @Nationalized
    @Lob
    @Column(name = "Description")
    private String description;


}