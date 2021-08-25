package com.data.ofac.task;

import com.data.ofac.service.OfacService;
import javax.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class Config {

  @Autowired
  private OfacService ofacService;

  @PostConstruct
  void startProcess(){
    ofacService.saveOfac();
  }

}
