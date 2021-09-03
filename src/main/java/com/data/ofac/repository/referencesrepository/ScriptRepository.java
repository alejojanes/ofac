package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.ScriptPersist;
import org.springframework.data.repository.CrudRepository;

public interface ScriptRepository extends CrudRepository<ScriptPersist,Long> {

}
