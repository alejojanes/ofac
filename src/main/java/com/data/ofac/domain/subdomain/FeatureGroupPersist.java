package com.data.ofac.domain.subdomain;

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
@Table(name = "ofac_featuregroup")
public class FeatureGroupPersist implements Serializable {

  @Id
  private int featureGroupId;
  private int featureTypeGroupId;
  private String featureTypeGroupName;

}
