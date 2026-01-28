package com.backendapplication.backendapplication.Entites;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(
    name = "customer_entity",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "email_id")
    }
)
public class CustomerEntity {

    public CustomerEntity() {}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name cannot be empty")
    @Column(nullable = false)
    private String firstName;


    @NotBlank(message = "Last name cannot be empty")
    @Column(nullable = false)
    private String lastName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Invalid email format")
    @Column(name = "email_id", nullable = false, unique = true)
    private String emailId;
    @Column(nullable = false)
    private String password;   

    

    @Column(nullable = false)
    private String role;  

    @OneToMany(
        mappedBy = "customerEntity",
        cascade = {CascadeType.MERGE, CascadeType.PERSIST},
        fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<InsuranceEntity> insurance;
    

    public CustomerEntity(@NotBlank(message = "First name cannot be empty") String firstName,
            @NotBlank(message = "Last name cannot be empty") String lastName,
            @NotBlank(message = "Email cannot be empty") @Email(message = "Invalid email format") String emailId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.emailId = emailId;
    }

        public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public List<InsuranceEntity> getInsurance() {
        return insurance;
    }

    public void setInsurance(List<InsuranceEntity> insurance) {
        this.insurance = insurance;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

}
