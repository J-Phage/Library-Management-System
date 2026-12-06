package com.library.lms.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer memberId;
    private String fullName;
    private String studentStaffId;
    private String membershipType;
    private String department;
    private String emailAddress;
    private LocalDate registrationDate;
    private String status;
}