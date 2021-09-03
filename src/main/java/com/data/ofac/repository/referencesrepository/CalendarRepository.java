package com.data.ofac.repository.referencesrepository;

import com.data.ofac.domain.subdomain.CalendarPersist;
import org.springframework.data.repository.CrudRepository;

public interface CalendarRepository extends CrudRepository<CalendarPersist,Long> {

}
