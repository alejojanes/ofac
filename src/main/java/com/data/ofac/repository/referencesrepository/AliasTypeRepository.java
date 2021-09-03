package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.AliasTypePersist;
import org.springframework.data.repository.CrudRepository;

public interface AliasTypeRepository extends CrudRepository<AliasTypePersist,Long> {

}
