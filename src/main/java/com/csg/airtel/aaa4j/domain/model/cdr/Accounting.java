package com.csg.airtel.aaa4j.domain.model.cdr;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Accounting {

    @JsonProperty("acct_status_type")
    private String acctStatusType; // Start, Stop, Interim-Update

    @JsonProperty("acct_input_octets")
    private Long acctInputOctets;

    @JsonProperty("acct_output_octets")
    private Long acctOutputOctets;

    @JsonProperty("acct_input_packets")
    private Long acctInputPackets;

    @JsonProperty("acct_output_packets")
    private Long acctOutputPackets;

    @JsonProperty("acct_session_time")
    private Long acctSessionTime;

    @JsonProperty("acct_input_gigawords")
    private Long acctInputGigawords;

    @JsonProperty("acct_output_gigawords")
    private Long acctOutputGigawords;

    @JsonProperty("acct_terminate_cause")
    private String acctTerminateCause;

    @JsonProperty("event_timestamp")
    private String eventTimestamp;
}
