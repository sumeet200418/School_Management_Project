package com.School.SchoolManagement.entity;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "exams")
@Data
public class Exam {
	
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String examName;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private ExamType examType;

	    @Column(nullable = false)
	    private String academicYear;

	    @Column(nullable = false)
	    private LocalDate examDate;

	    private Boolean status = true;

	    private LocalDateTime createdAt;

	    @PrePersist
	    public void prePersist() {
	        createdAt = LocalDateTime.now();
	    }

}
