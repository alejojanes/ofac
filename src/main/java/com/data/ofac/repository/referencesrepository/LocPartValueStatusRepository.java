package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.LocPartValueStatusPersist;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocPartValueStatusRepository extends CrudRepository<LocPartValueStatusPersist,Long> {

}
