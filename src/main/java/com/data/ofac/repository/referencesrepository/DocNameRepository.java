package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.DocNamePersist;
import org.springframework.data.repository.CrudRepository;

public interface DocNameRepository extends CrudRepository<DocNamePersist,Long> {

}
