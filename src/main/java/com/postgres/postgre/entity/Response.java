package com.postgres.postgre.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;
@Data
@AllArgsConstructor
public class Response {
   private Boolean success;
  private  String message;
}
