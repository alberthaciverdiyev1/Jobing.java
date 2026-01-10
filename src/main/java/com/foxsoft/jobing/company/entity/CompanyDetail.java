package com.foxsoft.jobing.company.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "company_details")
public class CompanyDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private String website;
    private String address;
    private String contactNumber;
    private String email;

    @OneToOne(mappedBy = "companyDetail")
    private Company company;

    public CompanyDetail() {}

    public CompanyDetail(
            String description,
            String website,
            String address,
            String contactNumber,
            String email
    ) {
        this.description = description;
        this.website = website;
        this.address = address;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getWebsite() {
        return website;
    }

    public String getAddress() {
        return address;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public Company getCompany() {
        return company;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    protected void setCompany(Company company) {
        this.company = company;
    }
}
