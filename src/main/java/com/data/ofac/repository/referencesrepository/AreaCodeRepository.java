package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.AreaCodePersist;
import org.springframework.data.repository.CrudRepository;

public interface AreaCodeRepository extends CrudRepository<AreaCodePersist,Long> {

}
