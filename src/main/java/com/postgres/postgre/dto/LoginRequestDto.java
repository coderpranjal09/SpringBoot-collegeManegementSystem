package com.postgres.postgre.dto;
import lombok.Data;
@Data
public class LoginRequestDto {
   private String email;
   private String password;

   public LoginRequestDto(){

   }
}
