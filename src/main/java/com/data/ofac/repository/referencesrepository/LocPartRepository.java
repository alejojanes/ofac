package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.LocPartPersist;
import org.springframework.data.repository.CrudRepository;

public interface LocPartRepository extends CrudRepository<LocPartPersist,Long> {

}
