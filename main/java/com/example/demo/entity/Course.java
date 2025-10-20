package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "requests")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private int price;

    @OneToMany(mappedBy = "course", fetch = FetchType.LAZY)
    private List<ApplicationRequest> requests = new ArrayList<>();

    public Course(String name, String description, int price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }
}
