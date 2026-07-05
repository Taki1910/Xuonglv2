package com.example.xuong2.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Authors")
public class Author {
    @Id
    @Column(name = "au_id", nullable = false, length = 15)
    private String auId;

    @Column(name = "au_name", nullable = false, length = 61)
    private String auName;

    @Column(name = "au_address", length = 62)
    private String auAddress;


}