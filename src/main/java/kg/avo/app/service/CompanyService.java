package kg.avo.app.service;

import kg.avo.app.dto.CompanyDto;
import java.util.List;

public interface CompanyService {
    CompanyDto createCompany(CompanyDto dto);
    List<CompanyDto> getAllCompanies();
    CompanyDto getCompanyById(Long id);
    CompanyDto updateCompany(Long id, CompanyDto dto);
    void deleteCompany(Long id);
}
