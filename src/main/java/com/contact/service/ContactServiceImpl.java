package com.contact.service;

import com.contact.dao.ContactRepository;
import com.contact.dto.ContactDto;
import com.contact.dto.ContactMapper;
import com.contact.entity.ContactEntity;
import com.contact.exception.AlreadyExistsException;
import com.contact.exception.ResourceNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ContactServiceImpl implements ContactService {

  private final ContactRepository contactRepository;

  private final ContactMapper contactMapper;

  public ContactServiceImpl(ContactRepository contactRepository, ContactMapper contactMapper) {
    this.contactRepository = contactRepository;
    this.contactMapper = contactMapper;
  }

  @Override
  public List<ContactDto> getAllContact() {
    List<ContactEntity> listContact = contactRepository.findAll();
    return contactMapper.toContactDtos(listContact);
  }

  @Override
  public ContactDto getContactById(Integer id) {
    ContactEntity contact = findContactById(id);
    return contactMapper.toContactDto(contact);
  }

  @Override
  public ContactDto saveContact(ContactDto contactDto) {
    if (contactRepository.existsById(contactDto.getId())) {
      throw new AlreadyExistsException("Contact with this id already exists");
    }
    ContactEntity contact = contactRepository.save(contactMapper.toContact(contactDto));
    return contactMapper.toContactDto(contact);
  }

  @Override
  public ContactDto deleteContact(Integer id) {
    ContactEntity contact = findContactById(id);
    contactRepository.delete(contact);
    return contactMapper.toContactDto(contact);
  }

  @Override
  public ContactDto updateContact(ContactDto contactDto, Integer id) {
    ContactEntity contact = findContactById(id);
    contact
        .setEmail(contactDto.getEmail())
        .setName(contactDto.getName())
        .setPhone(contactDto.getPhone());
    return contactMapper.toContactDto(contactRepository.save(contact));
  }

  @Override
  public List<ContactDto> getContactByIds(List<Integer> ids) {
    List<ContactEntity> listContact = contactRepository.getContactByIds(ids);
    if (listContact.isEmpty()) {
      throw new ResourceNotFoundException("Contacts not found for ids " + ids);
    }
    return contactMapper.toContactDtos(listContact);
  }

  public ContactEntity findContactById(Integer id) {
    return contactRepository
        .findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Contact not found with id " + id));
  }
}
