package com.test.employees.test.employess.model;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.*;

import org.hibernate.annotations.CreationTimestamp;

@Data
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;

    @Column(name = "middle_name", length = 100)
    private String middleName;

    @Column(name = "paternal_last_name", nullable = false, length = 100)
    private String paternalLastName;

    @Column(name = "maternal_last_name", length = 100)
    private String maternalLastName;

    @Column(nullable = false)
    private Integer age;

    @Column(length = 20)
    private String gender;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(length = 150)
    private String position;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private Boolean active = true;
}