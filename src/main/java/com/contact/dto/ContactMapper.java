package com.contact.dto;

import com.contact.entity.ContactEntity;
import java.util.List;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContactMapper {

  ContactDto toContactDto(ContactEntity contact);

  List<ContactDto> toContactDtos(List<ContactEntity> contacts);

  ContactEntity toContact(ContactDto contactDto);
}
