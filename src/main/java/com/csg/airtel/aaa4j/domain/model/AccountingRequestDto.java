package com.csg.airtel.aaa4j.domain.model;

/**
 * DTO representing an accounting request from RADIUS/AAA server
 */
public record AccountingRequestDto(
        String username,
        String sessionId,
        String framedIPAddress,
        String nasIP,
        String nasPort,
        String nasPortType,
        String nasIdentifier,
        String callingStationId,
        String calledStationId,
        String serviceType,
        String userType,
        String acctStatusType, // Start, Stop, Interim-Update
        Long acctInputOctets,
        Long acctOutputOctets,
        String acctTerminateCause
) {
}
