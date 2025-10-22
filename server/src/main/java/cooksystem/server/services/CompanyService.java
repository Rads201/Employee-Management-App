package cooksystem.server.services;

import cooksystem.server.entities.Company;

public interface CompanyService {
    Company findCompany(Long id) throws Exception;
}
