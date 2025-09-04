package kg.avo.app.service.impl;

import kg.avo.app.dto.CompanyDto;
import kg.avo.app.model.Company;
import kg.avo.app.repository.CompanyRepository;
import kg.avo.app.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public CompanyDto createCompany(CompanyDto dto) {
        Company company = toEntity(dto);
        return toDto(companyRepository.save(company));
    }

    @Override
    public List<CompanyDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyDto getCompanyById(Long id) {
        return toDto(companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found")))  ;
    }

    @Override
    public CompanyDto updateCompany(Long id, CompanyDto dto) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        company.setName(dto.getName());
        company.setPhone(dto.getPhone());
        company.setAddress(dto.getAddress());
        company.setCategory(dto.getCategory());
        company.setWorkHours(dto.getWorkHours());
        return toDto(companyRepository.save(company));
    }

    @Override
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);

    }

    private CompanyDto toDto(Company company) {
        return CompanyDto.builder()
                .id(company.getId())
                .name(company.getName())
                .phone(company.getPhone())
                .address(company.getAddress())
                .category(company.getCategory())
                .workHours(company.getWorkHours())
                .build();
    }

    private Company toEntity(CompanyDto dto) {
        return Company.builder()
                .id(dto.getId())
                .name(dto.getName())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .category(dto.getCategory())
                .workHours(dto.getWorkHours())
                .build();
    }
}
