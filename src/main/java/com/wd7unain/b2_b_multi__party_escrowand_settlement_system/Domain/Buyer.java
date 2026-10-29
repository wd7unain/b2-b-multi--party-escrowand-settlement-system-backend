package com.wd7unain.b2_b_multi__party_escrowand_settlement_system.Domain;

import jakarta.persistence.*;

import java.util.UUID;
@Entity
@Table(name="buyer")
public class Buyer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String companyName;
    private String contactPerson;

    @Column(unique = true)
    private String tinNumber;
    private String email;



    public Buyer(UUID id, String companyName, String contactPerson, String tinNumber, String email) {
        this.id = id;
        this.companyName = companyName;
        this.contactPerson = contactPerson;
        this.tinNumber = tinNumber;
        this.email = email;
    }

    public Buyer() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getTinNumber() {
        return tinNumber;
    }

    public void setTinNumber(String tinNumber) {
        this.tinNumber = tinNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
