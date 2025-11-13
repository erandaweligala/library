package com.csg.airtel.aaa4j.domain.model.cdr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Session {

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("session_start_time")
    private LocalDateTime sessionStartTime;

    @JsonProperty("session_end_time")
    private LocalDateTime sessionEndTime;

    @JsonProperty("session_duration")
    private Long sessionDuration; // in seconds

    @JsonProperty("termination_cause")
    private String terminationCause;

    @JsonProperty("framed_ip_address")
    private String framedIpAddress;
}
