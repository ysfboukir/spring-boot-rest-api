package com.contact.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactDto {

  private int id;

  @NotBlank(message = "Name is mandatory")
  @Size(min = 5, max = 20, message = "Name should be between 5 and 20 characters")
  private String name;

  @NotBlank(message = "email is mandatory")
  @Email(
      regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",
      flags = Pattern.Flag.CASE_INSENSITIVE,
      message = "Invalid email address")
  private String email;

  @NotBlank(message = "phone is mandatory")
  private String phone;
}
