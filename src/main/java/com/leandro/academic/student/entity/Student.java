package com.leandro.academic.student.entity;

import com.leandro.academic.shared.model.Auditable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="students")
public class Student extends Auditable {

    @Id
    @GeneratedValue(strategy= GenerationType.UUID)
    private UUID id;

    @Column(name="name", length = 75)
    private String firstName;

    @Column(name="lastName", length = 75)
    private String lastName;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String dni;

}
