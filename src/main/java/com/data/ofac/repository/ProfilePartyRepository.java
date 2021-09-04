package com.data.ofac.repository;

import com.data.ofac.domain.ProfilePartyPersist;
import org.springframework.data.repository.CrudRepository;

public interface ProfilePartyRepository extends CrudRepository<ProfilePartyPersist, Long> {

}
