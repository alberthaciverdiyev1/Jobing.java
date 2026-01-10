package com.foxsoft.jobing.company.controller;

import com.foxsoft.jobing.company.dto.CompanyResponse;
import com.foxsoft.jobing.company.service.CompanyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/company")
public class CompanyController {
    protected CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public CompletableFuture<List<CompanyResponse>> getAllCompanies() {
        return companyService.getAllCompanies();
    }
    @GetMapping("/{id}")
    public CompletableFuture<CompanyResponse> getCompanyById(@PathVariable Long id) {
        return companyService.getCompanyById(id);
    }

}
