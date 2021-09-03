package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.PartyTypePersist;
import org.springframework.data.repository.CrudRepository;

public interface PartyTypeRepository extends CrudRepository<PartyTypePersist,Long> {

}
