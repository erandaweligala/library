package com.csg.airtel.aaa4j.domain.model.cdr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @JsonProperty("username")
    private String username;

    @JsonProperty("user_type")
    private String userType;

    @JsonProperty("calling_station_id")
    private String callingStationId;

    @JsonProperty("called_station_id")
    private String calledStationId;
}
