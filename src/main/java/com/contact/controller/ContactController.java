package com.contact.controller;

import com.contact.dto.ContactDto;
import com.contact.service.ContactService;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contact")
public class ContactController {

  private static final Logger log = LoggerFactory.getLogger(ContactController.class);

  private final ContactService contactService;

  public ContactController(ContactService contactService) {
    this.contactService = contactService;
  }

  @GetMapping("/list")
  public ResponseEntity<List<ContactDto>> getListContact() {
    log.info("Request for getting all the contact");
    return new ResponseEntity<>(contactService.getAllContact(), HttpStatus.OK);
  }

  @GetMapping("/list-by-ids")
  public ResponseEntity<List<ContactDto>> getListContactByIds(
      @RequestParam("ids") List<Integer> ids) {
    log.info("Request for getting contact by ids");
    return new ResponseEntity<>(contactService.getContactByIds(ids), HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<ContactDto> getContactById(@PathVariable("id") Integer id) {
    log.info("Request for getting contact");
    return new ResponseEntity<>(contactService.getContactById(id), HttpStatus.OK);
  }

  @PostMapping("/save")
  public ResponseEntity<ContactDto> createContact(@Valid @RequestBody ContactDto contactDto) {
    log.info("Request for adding new contact");
    return new ResponseEntity<>(contactService.saveContact(contactDto), HttpStatus.CREATED);
  }

  @PutMapping("/update/{id}")
  public ResponseEntity<ContactDto> updateContact(
      @PathVariable("id") Integer id, @Valid @RequestBody ContactDto contactDto) {
    log.info("Request for updating contact");
    return new ResponseEntity<>(contactService.updateContact(contactDto, id), HttpStatus.OK);
  }

  @DeleteMapping("/delete/{id}")
  public ResponseEntity<ContactDto> deleteContact(@PathVariable("id") Integer id) {
    log.info("Request for deleting contact");
    return new ResponseEntity<>(contactService.deleteContact(id), HttpStatus.OK);
  }
}
