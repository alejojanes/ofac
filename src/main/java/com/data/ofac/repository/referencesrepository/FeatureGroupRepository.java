package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.FeatureGroupPersist;
import org.springframework.data.repository.CrudRepository;

public interface FeatureGroupRepository extends CrudRepository<FeatureGroupPersist,Long> {

}
