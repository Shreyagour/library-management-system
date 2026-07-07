package com.exercise.librarysystem.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    private String title;

    @Column(nullable = false)
    private LocalDate publishDate;

    @ManyToOne
    @ToString.Exclude
    @JoinColumn(nullable = false)
    @JsonIgnore
    private Author author; //owning side
}
