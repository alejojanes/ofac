package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.SubsidiaryPersist;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubsidiaryRepository extends CrudRepository<SubsidiaryPersist,Long> {

}
