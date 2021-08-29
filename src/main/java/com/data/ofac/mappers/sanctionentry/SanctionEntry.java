package com.data.ofac.mappers.sanctionentry;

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
@XmlRootElement(name = "SanctionsEntry", namespace = "http://www.un.org/sanctions/1.0")
@XmlAccessorType(XmlAccessType.FIELD)
public class SanctionEntry {

  @XmlElementRef(name = "EntryEvent",type = EntryEvent.class)
  private EntryEvent entryEvents;

  @XmlElementRef(name = "SanctiosMeasure",type = Measure.class)
  private List<Measure> measure;

}
