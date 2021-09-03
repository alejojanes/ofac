package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.RelTypePersist;
import org.springframework.data.repository.CrudRepository;

public interface RelTypeRepository extends CrudRepository<RelTypePersist,Long> {

}
