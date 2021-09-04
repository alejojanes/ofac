package com.data.ofac.repository;

import com.data.ofac.domain.IdentityPersist;
import org.springframework.data.repository.CrudRepository;

public interface IdentityRepository extends CrudRepository<IdentityPersist, Long> {

}
