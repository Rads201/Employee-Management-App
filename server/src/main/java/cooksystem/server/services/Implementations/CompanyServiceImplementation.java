package cooksystem.server.services.Implementations;

import cooksystem.server.entities.Company;
import cooksystem.server.repositories.CompanyRepository;
import cooksystem.server.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyServiceImplementation implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public Company findCompany(Long id) throws Exception {
        Optional<Company> company = companyRepository.findById(id);
        if (company.isEmpty()) {
            throw new Exception("A company with the provided id does not exist.");
        }
        return company.get();
    }
}
