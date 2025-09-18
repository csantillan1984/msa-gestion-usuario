package com.chapter.util;

import com.chapter.dto.NotificationDTO;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class NotificationUtil {

  private List<NotificationDTO> notifications;

  @PostConstruct
  void init() {
    notifications = new ArrayList<>();
  }
}
