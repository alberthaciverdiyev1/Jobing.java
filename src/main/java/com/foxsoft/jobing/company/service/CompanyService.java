package com.foxsoft.jobing.company.service;

import com.foxsoft.jobing.company.dto.CompanyResponse;
import com.foxsoft.jobing.company.dto.CreateCompanyRequest;
import com.foxsoft.jobing.company.dto.UpdateCompanyRequest;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface CompanyService {

    CompletableFuture<List<CompanyResponse>> getAllCompanies();

    CompletableFuture<CompanyResponse> create(CreateCompanyRequest company);

    CompletableFuture<CompanyResponse> update(Long id, UpdateCompanyRequest company);

    CompletableFuture<CompanyResponse> getCompanyById(Long id);

    CompletableFuture<Void> delete(Long id);
}