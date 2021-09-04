package com.data.ofac.repository;

import com.data.ofac.domain.FeaturePartyPersist;
import org.springframework.data.repository.CrudRepository;

public interface FeatureRepository  extends CrudRepository<FeaturePartyPersist, Long> {

}
