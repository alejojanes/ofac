package com.data.ofac.mappers.referencevalues;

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
@XmlRootElement(name = "ReferenceValueSets", namespace = "http://www.un.org/sanctions/1.0")
@XmlAccessorType(XmlAccessType.FIELD)
public class ReferenceValueSet {

  @XmlElementRef(name = "AliasTypeValues",type = AliasTypeValues.class)
  private AliasTypeValues aliasTypeValues;

  @XmlElementRef(name = "AreaCodeValues",type = AreaCodeValues.class)
  private AreaCodeValues areaCodeValues;

  @XmlElementRef(name = "CountryValues",type = CountryValues.class)
  private CountryValues countryValues;

}
