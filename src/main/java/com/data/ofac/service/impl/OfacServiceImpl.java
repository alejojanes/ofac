package com.data.ofac.service.impl;

import com.data.ofac.domain.DateOfIssuePersist;
import com.data.ofac.domain.subdomain.AliasTypePersist;
import com.data.ofac.domain.subdomain.AreaCodePersist;
import com.data.ofac.domain.subdomain.CalendarPersist;
import com.data.ofac.domain.subdomain.CountryPersist;
import com.data.ofac.domain.subdomain.DetailRefPersist;
import com.data.ofac.domain.subdomain.FeatureTypePersist;
import com.data.ofac.mappers.DateOfIssue;
import com.data.ofac.mappers.Sanctions;
import com.data.ofac.mappers.referencevalues.AliasType;
import com.data.ofac.mappers.referencevalues.AreaCode;
import com.data.ofac.mappers.referencevalues.CalendarType;
import com.data.ofac.mappers.referencevalues.Country;
import com.data.ofac.mappers.referencevalues.DetailReference;
import com.data.ofac.mappers.referencevalues.FeatureType;
import com.data.ofac.repository.DateOfIssueRepository;
import com.data.ofac.repository.referencesrepository.AliasTypeRepository;
import com.data.ofac.repository.referencesrepository.AreaCodeRepository;
import com.data.ofac.repository.referencesrepository.CalendarRepository;
import com.data.ofac.repository.referencesrepository.CountryRepository;
import com.data.ofac.repository.referencesrepository.DetailRefRepository;
import com.data.ofac.repository.referencesrepository.FeatureTypeRepository;
import com.data.ofac.service.OfacService;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OfacServiceImpl implements OfacService {

  @Value("${data.url}")
  private String url;

  @Autowired
  private DateOfIssueRepository dateOfIssueRepository;
  @Autowired
  private AliasTypeRepository aliasTypeRepository;
  @Autowired
  private AreaCodeRepository areaCodeRepository;
  @Autowired
  private CalendarRepository calendarRepository;
  @Autowired
  private CountryRepository countryRepository;
  @Autowired
  private DetailRefRepository detailRefRepository;
  @Autowired
  private FeatureTypeRepository featureTypeRepository;

  @Override
  public void saveOfac() {
    getData();
  }

  public void getData(){
    try {
      JAXBContext context = JAXBContext.newInstance(Sanctions.class);
      Unmarshaller unmarshaller = context.createUnmarshaller();
      URL ur = new URL(url);
      Sanctions sanc = (Sanctions) unmarshaller.unmarshal(ur);
      saveDateIssue(sanc.getDateOfIssue());
      saveAliasType(sanc.getReferenceValueSet().getAliasTypeValues().getAliasTypes());
      saveAreaCode(sanc.getReferenceValueSet().getAreaCodeValues().getAreaCode());
      saveCalendar(sanc.getReferenceValueSet().getCalendarTypeValues().getCalendarType());
      saveCountry(sanc.getReferenceValueSet().getCountryValues().getCountries());
      saveDetailRef(sanc.getReferenceValueSet().getDetailReferenceValues().getDetailReference());
      saveFeatureType(sanc.getReferenceValueSet().getFeatureTypeValues().getFeatureTypes());

    } catch (JAXBException jaxb) {
      jaxb.printStackTrace();
    } catch (MalformedURLException e) {
      e.printStackTrace();
    }
  }

  private void saveDateIssue(DateOfIssue dateOfIssue){
    DateOfIssuePersist dateOfIssuePersist=DateOfIssuePersist.builder()
        .calendartype(dateOfIssue.getCalendarType())
        .year(dateOfIssue.getYear())
        .month(dateOfIssue.getMonth())
        .day(dateOfIssue.getDay())
        .build();

    dateOfIssueRepository.save(dateOfIssuePersist);
  }

  private void saveAliasType(List<AliasType> aliasTypePersists){
    List<AliasTypePersist> aliasList = new ArrayList<>();
    for(AliasType at : aliasTypePersists){
      AliasTypePersist aliasTypePersist = AliasTypePersist.builder()
          .aliastype(at.getAliasType())
          .aliastypeId(at.getAliasTypeId())
          .build();

      aliasList.add(aliasTypePersist);
    }

    aliasTypeRepository.saveAll(aliasList);
  }

  private void saveAreaCode(List<AreaCode> areaCodes){
    List<AreaCodePersist> codeList = new ArrayList<>();
    for(AreaCode ac : areaCodes){
      AreaCodePersist acp = AreaCodePersist.builder()
          .areaCodeid(ac.getAreaCodeId())
          .areacodetype(ac.getAreaCodeId())
          .description(ac.getDescription())
          .areacodename(ac.getAreaCodeName())
          .countryid(ac.getCountryId())
          .build();

      codeList.add(acp);
    }
    areaCodeRepository.saveAll(codeList);
  }

  private void saveCalendar(CalendarType calendarType){
    CalendarPersist cp = CalendarPersist.builder()
        .calendarTypeId(calendarType.getCalendarTypeId())
        .calendarName(calendarType.getCalendarName())
        .build();

    calendarRepository.save(cp);
  }

  private void saveCountry(List<Country> countries){
    List<CountryPersist> countryPersists = new ArrayList<>();
    for(Country cou : countries){
      CountryPersist cop = CountryPersist.builder()
          .countryId(cou.getCountryId())
          .countryName(cou.getCountryName())
          .iso(cou.getIso())
          .build();

      countryPersists.add(cop);
    }
    countryRepository.saveAll(countryPersists);
  }

  private void saveDetailRef(List<DetailReference> detailReferences){
    List<DetailRefPersist> detailRefPersists = new ArrayList<>();
    for(DetailReference dtr : detailReferences){
      DetailRefPersist drp = DetailRefPersist.builder()
          .detailReferenceId(dtr.getDetailReferenceId())
          .detailReferenceName(dtr.getDetailReferenceName())
          .build();

      detailRefPersists.add(drp);
    }
    detailRefRepository.saveAll(detailRefPersists);
  }

  private void saveFeatureType(List<FeatureType> featureTypes){
    List<FeatureTypePersist> featureTypePersists = new ArrayList<>();
    for (FeatureType ft : featureTypes){
      FeatureTypePersist ftp = FeatureTypePersist.builder()
          .featureGroupId(ft.getFeatureTypeId())
          .featureTypeGroupId(ft.getFeatureTypeGroupID())
          .featureTypeGroupName(ft.getFeatureTypeName())
          .build();

      featureTypePersists.add(ftp);
    }
    featureTypeRepository.saveAll(featureTypePersists);
  }

}
