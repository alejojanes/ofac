package com.data.ofac.mappers.referencevalues;

import com.data.ofac.mappers.distinctparties.FeatureVersion;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "AliasTypeValues", namespace = "http://www.un.org/sanctions/1.0")
@XmlAccessorType(XmlAccessType.FIELD)
public class AliasTypeValues {

  @XmlElementRef(name = "AliasType",type = AliasType.class)
  private List<AliasType> aliasTypes;

}
