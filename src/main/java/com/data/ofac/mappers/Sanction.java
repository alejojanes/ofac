package com.data.ofac.mappers;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Sanctions")
@XmlAccessorType(XmlAccessType.FIELD)
public class Sanction {

  @XmlElement(name = "DateOfIssue")
  private DateOfIssue dateOfIssue = null;
  private ReferenceValueSet referenceValueSet;
  private Location location;
  private IDRegDocuments idRegDocuments;
  private DistinctParties distinctParties;
  private ProfileRelationships profileRelationships;
  private SanctionsEntries sanctionsEntries;
  private SanctionsEntryLinks sanctionsEntryLinks;

  public DateOfIssue getDateOfIssue(){
    return dateOfIssue;
  }

}
