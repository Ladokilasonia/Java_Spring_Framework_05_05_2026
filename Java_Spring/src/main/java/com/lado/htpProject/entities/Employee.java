package com.lado.htpProject.entities;

import jakarta.persistence.*;

@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY) // გახსოვს, ნაგულისხმევად EAGER-ია, მაგრამ ჯობია LAZY იყოს
    @JoinColumn(name = "department_id")
    private Department department;

    // Getter & Setter
}
