package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.LegalBasisPersist;
import org.springframework.data.repository.CrudRepository;

public interface LegalBasisRepository extends CrudRepository<LegalBasisPersist,Long> {

}
