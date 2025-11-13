package com.csg.airtel.aaa4j.domain.util;

import com.csg.airtel.aaa4j.domain.model.AccountingRequestDto;
import com.csg.airtel.aaa4j.domain.model.cdr.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for mapping AccountingRequestDto to CDR Payload
 */
public class CdrMapper {

    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Creates a CDR Payload for Accounting Start event
     *
     * @param request The accounting request DTO
     * @return CDR Payload populated with start event data
     */
    public static Payload createStartCdrPayload(AccountingRequestDto request) {
        LocalDateTime now = LocalDateTime.now();

        Session session = Session.builder()
                .sessionId(request.sessionId())
                .sessionStartTime(now)
                .sessionEndTime(null)
                .sessionDuration(0L)
                .terminationCause(null)
                .framedIpAddress(request.framedIPAddress())
                .build();

        User user = User.builder()
                .username(request.username())
                .userType(request.userType() != null ? request.userType() : "default")
                .callingStationId(request.callingStationId())
                .calledStationId(request.calledStationId())
                .build();

        Network network = Network.builder()
                .nasIpAddress(request.nasIP())
                .nasPort(request.nasPort())
                .nasPortType(request.nasPortType())
                .nasIdentifier(request.nasIdentifier())
                .serviceType(request.serviceType() != null ? request.serviceType() : "Framed-User")
                .build();

        Accounting accounting = Accounting.builder()
                .acctStatusType("Start")
                .acctInputOctets(0L)
                .acctOutputOctets(0L)
                .acctInputPackets(0L)
                .acctOutputPackets(0L)
                .acctSessionTime(0L)
                .acctInputGigawords(0L)
                .acctOutputGigawords(0L)
                .acctTerminateCause(null)
                .eventTimestamp(now.format(ISO_FORMATTER))
                .build();

        return Payload.builder()
                .session(session)
                .user(user)
                .network(network)
                .accounting(accounting)
                .build();
    }

    /**
     * Creates a CDR Payload for Accounting Stop event
     *
     * @param request The accounting request DTO
     * @param sessionStartTime The session start time
     * @param inputOctets Total input octets
     * @param outputOctets Total output octets
     * @param terminationCause Reason for session termination
     * @return CDR Payload populated with stop event data
     */
    public static Payload createStopCdrPayload(
            AccountingRequestDto request,
            LocalDateTime sessionStartTime,
            Long inputOctets,
            Long outputOctets,
            String terminationCause) {

        LocalDateTime now = LocalDateTime.now();
        long sessionDuration = java.time.Duration.between(sessionStartTime, now).getSeconds();

        Session session = Session.builder()
                .sessionId(request.sessionId())
                .sessionStartTime(sessionStartTime)
                .sessionEndTime(now)
                .sessionDuration(sessionDuration)
                .terminationCause(terminationCause)
                .framedIpAddress(request.framedIPAddress())
                .build();

        User user = User.builder()
                .username(request.username())
                .userType(request.userType() != null ? request.userType() : "default")
                .callingStationId(request.callingStationId())
                .calledStationId(request.calledStationId())
                .build();

        Network network = Network.builder()
                .nasIpAddress(request.nasIP())
                .nasPort(request.nasPort())
                .nasPortType(request.nasPortType())
                .nasIdentifier(request.nasIdentifier())
                .serviceType(request.serviceType() != null ? request.serviceType() : "Framed-User")
                .build();

        // Calculate gigawords (high 32 bits for large byte counts)
        long inputGigawords = (inputOctets != null && inputOctets > 0) ? inputOctets / 4294967296L : 0L;
        long outputGigawords = (outputOctets != null && outputOctets > 0) ? outputOctets / 4294967296L : 0L;

        Accounting accounting = Accounting.builder()
                .acctStatusType("Stop")
                .acctInputOctets(inputOctets != null ? inputOctets : 0L)
                .acctOutputOctets(outputOctets != null ? outputOctets : 0L)
                .acctInputPackets(0L)
                .acctOutputPackets(0L)
                .acctSessionTime(sessionDuration)
                .acctInputGigawords(inputGigawords)
                .acctOutputGigawords(outputGigawords)
                .acctTerminateCause(terminationCause)
                .eventTimestamp(now.format(ISO_FORMATTER))
                .build();

        return Payload.builder()
                .session(session)
                .user(user)
                .network(network)
                .accounting(accounting)
                .build();
    }

    /**
     * Creates a CDR Payload for Accounting Interim-Update event
     *
     * @param request The accounting request DTO
     * @param sessionStartTime The session start time
     * @param inputOctets Current input octets
     * @param outputOctets Current output octets
     * @return CDR Payload populated with interim update data
     */
    public static Payload createInterimCdrPayload(
            AccountingRequestDto request,
            LocalDateTime sessionStartTime,
            Long inputOctets,
            Long outputOctets) {

        LocalDateTime now = LocalDateTime.now();
        long sessionDuration = java.time.Duration.between(sessionStartTime, now).getSeconds();

        Session session = Session.builder()
                .sessionId(request.sessionId())
                .sessionStartTime(sessionStartTime)
                .sessionEndTime(null)
                .sessionDuration(sessionDuration)
                .terminationCause(null)
                .framedIpAddress(request.framedIPAddress())
                .build();

        User user = User.builder()
                .username(request.username())
                .userType(request.userType() != null ? request.userType() : "default")
                .callingStationId(request.callingStationId())
                .calledStationId(request.calledStationId())
                .build();

        Network network = Network.builder()
                .nasIpAddress(request.nasIP())
                .nasPort(request.nasPort())
                .nasPortType(request.nasPortType())
                .nasIdentifier(request.nasIdentifier())
                .serviceType(request.serviceType() != null ? request.serviceType() : "Framed-User")
                .build();

        long inputGigawords = (inputOctets != null && inputOctets > 0) ? inputOctets / 4294967296L : 0L;
        long outputGigawords = (outputOctets != null && outputOctets > 0) ? outputOctets / 4294967296L : 0L;

        Accounting accounting = Accounting.builder()
                .acctStatusType("Interim-Update")
                .acctInputOctets(inputOctets != null ? inputOctets : 0L)
                .acctOutputOctets(outputOctets != null ? outputOctets : 0L)
                .acctInputPackets(0L)
                .acctOutputPackets(0L)
                .acctSessionTime(sessionDuration)
                .acctInputGigawords(inputGigawords)
                .acctOutputGigawords(outputGigawords)
                .acctTerminateCause(null)
                .eventTimestamp(now.format(ISO_FORMATTER))
                .build();

        return Payload.builder()
                .session(session)
                .user(user)
                .network(network)
                .accounting(accounting)
                .build();
    }
}
