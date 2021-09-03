package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.NamePartTypePersist;
import org.springframework.data.repository.CrudRepository;

public interface NamePartTypeRepository extends CrudRepository<NamePartTypePersist,Long> {

}
