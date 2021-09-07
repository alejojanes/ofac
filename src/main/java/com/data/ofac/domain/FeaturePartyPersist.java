package com.data.ofac.domain;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ofac_featureparty")
public class FeaturePartyPersist implements Serializable {

  @Id
  private int featureId;
  private int profileId;
  private int featureVersionId;
  private int reliabilityId;
  private int calendarType;
  private int startFromYear;
  private int startFromMonth;
  private int startFromDay;
  private int endFromYear;
  private int endFromMonth;
  private int endFromDay;

}
