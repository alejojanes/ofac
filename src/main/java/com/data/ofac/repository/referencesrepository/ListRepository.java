package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.ListPersist;
import org.springframework.data.repository.CrudRepository;

public interface ListRepository extends CrudRepository<ListPersist,Long> {

}
