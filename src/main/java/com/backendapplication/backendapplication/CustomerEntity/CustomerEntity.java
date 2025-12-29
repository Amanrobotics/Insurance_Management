package com.backendapplication.backendapplication.CustomerEntity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class CustomerEntity {

    public CustomerEntity(){

    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String emailId;

    @OneToMany(mappedBy = "customerEntity",cascade = {CascadeType.MERGE,CascadeType.PERSIST}
        ,fetch = FetchType.LAZY)
   @JsonManagedReference
    private List<InsuranceEntity> insurance;
 
    public List<InsuranceEntity> getInsurance() {
        return insurance;
    }

    public void setInsurance(List<InsuranceEntity> insurance) {
        this.insurance = insurance;
    }

    public CustomerEntity(Long id,String firstName,String lastName,String emailId){
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.emailId=emailId;
    }
    
    public CustomerEntity(String firstName,String lastName,String emailId){
        this.firstName=firstName;
        this.lastName=lastName;
        this.emailId=emailId;
    }
    public Long getId(){
        return id;
    }
    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName=firstName;
    }
    
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    
    public String getEmailId(){
        return emailId;
    }
    public void setEmailId(String emailid){
        this.emailId=emailid;
    }
}
