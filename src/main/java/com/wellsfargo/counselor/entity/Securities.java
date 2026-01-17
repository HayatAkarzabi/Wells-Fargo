package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Securities {
    @Column(unique = true,nullable = false)
    @Id
    @GeneratedValue
    private int id;
    @ManyToOne
    @JoinColumn(name = "id",nullable = false)
    private Portfolio portfolio;
    private String name;
    private String category;
    private Date date;
    private long price ;
    private int quantity;


}
