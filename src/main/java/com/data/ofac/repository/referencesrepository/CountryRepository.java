package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.CountryPersist;
import org.springframework.data.repository.CrudRepository;

public interface CountryRepository extends CrudRepository<CountryPersist,Long> {

}
