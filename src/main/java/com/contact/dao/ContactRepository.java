package com.contact.dao;

import com.contact.entity.ContactEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<ContactEntity, Integer> {

  @Query("FROM ContactEntity WHERE id IN :ids")
  List<ContactEntity> getContactByIds(List<Integer> ids);
}
