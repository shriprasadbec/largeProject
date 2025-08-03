package com.coraxlab.shenandoah.dto;

import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LocationDTO {
    private String userId;
    private double latitude;
    private double longitude;
    private LocalDateTime timestamp;
}

