package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.RegDocDatePersist;
import org.springframework.data.repository.CrudRepository;

public interface RegDocDateRepository extends CrudRepository<RegDocDatePersist,Long> {

}
