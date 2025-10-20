package com.example.demo.entity;

import lombok.*;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "application_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String commentary;
    private String phone;
    private boolean handled;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToMany
    @JoinTable(
            name = "request_operators",
            joinColumns = @JoinColumn(name = "request_id"),
            inverseJoinColumns = @JoinColumn(name = "operator_id")
    )
    private List<Operators> operators = new ArrayList<>();

    public ApplicationRequest(String userName, String commentary, String phone, Course course) {
        this.userName = userName;
        this.commentary = commentary;
        this.phone = phone;
        this.course = course;
        this.handled = false;
    }

    public void addOperator(Operators operator) {
        this.operators.add(operator);
    }

    public void removeOperator(Operators operator) {
        this.operators.remove(operator);
    }
}