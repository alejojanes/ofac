package com.data.ofac.mappers;

import java.io.Serializable;
import javax.persistence.Id;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "Locations")
@XmlAccessorType(XmlAccessType.FIELD)
public class Location implements Serializable {

  @Id
  @XmlAttribute()
  private int locationId;

}
