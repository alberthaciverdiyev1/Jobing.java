package com.foxsoft.jobing.company.repository;

import com.foxsoft.jobing.company.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {

}
