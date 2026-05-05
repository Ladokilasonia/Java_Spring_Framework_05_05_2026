package com.lado.htpProject.entities;

import jakarta.persistence.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    @ManyToOne()
    @JoinColumn(referencedColumnName = "author_id")
    Author author;
}
