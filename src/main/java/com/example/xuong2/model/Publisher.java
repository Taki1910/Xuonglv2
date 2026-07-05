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
@Table(name = "Publishers")
public class Publisher {
    @Id
    @Column(name = "pub_id", nullable = false, length = 4)
    private String pubId;

    @Column(name = "pub_name", length = 40)
    private String pubName;

    @Column(name = "pub_address", length = 54)
    private String pubAddress;


}