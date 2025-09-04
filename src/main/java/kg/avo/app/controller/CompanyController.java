package kg.avo.app.controller;

import kg.avo.app.dto.CompanyDto;
import kg.avo.app.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    public List<CompanyDto> getAll() {
        return companyService.getAllCompanies();
    }
    @PostMapping
    public CompanyDto create(@RequestBody CompanyDto dto) {
        return companyService.createCompany(dto);
    }
    @GetMapping("/{id}")
    public CompanyDto getById(@PathVariable Long id) {
        return companyService.getCompanyById(id);
    }
    @PutMapping("/{id}")
    public CompanyDto update(@PathVariable Long id, @RequestBody CompanyDto dto) {
        return companyService.updateCompany(id,dto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        companyService.deleteCompany(id);
    }
}
