package com.data.ofac.repository;

import com.data.ofac.domain.AliasPersist;
import org.springframework.data.repository.CrudRepository;

public interface AliasRepository extends CrudRepository<AliasPersist, Long> {

}
