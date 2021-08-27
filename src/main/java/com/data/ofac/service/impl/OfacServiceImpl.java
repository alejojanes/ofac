package com.data.ofac.service.impl;

import com.data.ofac.mappers.DateOfIssue;
import com.data.ofac.mappers.Sanctions;
import com.data.ofac.service.OfacService;
import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OfacServiceImpl implements OfacService {

  @Value("${data.url}")
  private String url;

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
      DateOfIssue doi = sanc.getDateOfIssue();

      System.out.println("Obtencion de datos "+doi.getYear());
    } catch (JAXBException jaxb) {
      jaxb.printStackTrace();
    } catch (MalformedURLException e) {
      e.printStackTrace();
    }
  }

}
