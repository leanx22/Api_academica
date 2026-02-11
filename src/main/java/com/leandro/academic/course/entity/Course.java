package com.leandro.academic.course.entity;

import com.leandro.academic.shared.model.Auditable;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="courses")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    private String description;

    @Column(nullable = false)
    private Boolean active;

}
