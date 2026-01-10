package com.foxsoft.jobing.company.service;

import com.foxsoft.jobing.company.dto.CompanyResponse;
import com.foxsoft.jobing.company.dto.CreateCompanyRequest;
import com.foxsoft.jobing.company.dto.UpdateCompanyRequest;
import com.foxsoft.jobing.company.entity.Company;
import com.foxsoft.jobing.company.repository.CompanyRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;

    public CompanyServiceImpl(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Async
    @Override
    public CompletableFuture<List<CompanyResponse>> getAllCompanies() {
        return CompletableFuture.supplyAsync(() -> companyRepository.findAll().stream()
                .map(company -> new CompanyResponse(company.getName(), company.getLogo()))
                .toList());
    }

    @Async
    @Override
    public CompletableFuture<CompanyResponse> create(CreateCompanyRequest company) {
        return CompletableFuture.supplyAsync(() -> {
            Company companyEntity = new Company();
            companyEntity.setName(company.getName());
            companyEntity.setLogo(company.getLogo());
            companyRepository.save(companyEntity);
            return new CompanyResponse(companyEntity.getName(), companyEntity.getLogo());
        });
    }

    @Async
    @Override
    public CompletableFuture<CompanyResponse> update(Long id, UpdateCompanyRequest company) {
        return CompletableFuture.supplyAsync(() -> {
            Company companyEntity = companyRepository.findById(id).orElse(null);
            if (companyEntity == null) {
                return null;
            }
            companyEntity.setName(company.name());
            companyEntity.setLogo(company.logo());
            companyRepository.save(companyEntity);
            return new CompanyResponse(companyEntity.getName(), companyEntity.getLogo());
        });
    }

    @Async
    @Override
    public CompletableFuture<CompanyResponse> getCompanyById(Long id) {
        return CompletableFuture.supplyAsync(() -> {
            Company companyEntity = companyRepository.findById(id).orElse(null);
            if (companyEntity == null) {
                return null;
            }
            return new CompanyResponse(companyEntity.getName(), companyEntity.getLogo());
        });
    }

    @Async
    @Override
    public CompletableFuture<Void> delete(Long id) {
        return CompletableFuture.runAsync(() -> companyRepository.deleteById(id));
    }
}
