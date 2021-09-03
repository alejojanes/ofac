package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.FeatureTypePersist;
import org.springframework.data.repository.CrudRepository;

public interface FeatureTypeRepository extends CrudRepository<FeatureTypePersist,Long> {

}
