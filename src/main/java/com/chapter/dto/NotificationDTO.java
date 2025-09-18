package com.chapter.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationDTO {

  private String service;
  private String message;

}
