package com.contact.service;

import com.contact.dto.ContactDto;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public interface ContactService {

  List<ContactDto> getAllContact();

  ContactDto getContactById(Integer id);

  ContactDto saveContact(ContactDto contactDto);

  ContactDto deleteContact(Integer id);

  ContactDto updateContact(ContactDto contactDto, Integer id);

  List<ContactDto> getContactByIds(List<Integer> ids);
}
