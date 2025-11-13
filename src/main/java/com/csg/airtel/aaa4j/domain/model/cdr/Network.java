package com.csg.airtel.aaa4j.domain.model.cdr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Network {

    @JsonProperty("nas_ip_address")
    private String nasIpAddress;

    @JsonProperty("nas_port")
    private String nasPort;

    @JsonProperty("nas_port_type")
    private String nasPortType;

    @JsonProperty("nas_identifier")
    private String nasIdentifier;

    @JsonProperty("service_type")
    private String serviceType;
}
