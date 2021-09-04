package com.data.ofac.repository;

import com.data.ofac.domain.NamePartPersist;
import org.springframework.data.repository.CrudRepository;

public interface NamePartRepository  extends CrudRepository<NamePartPersist, Long> {

}
