# CDR (Call Detail Record) Implementation Guide

## Overview
This implementation adds CDR generation capability to the AAA4J accounting system. CDRs are generated for accounting events and published to a Kafka topic for further processing, billing, and analytics.

## Architecture

### Components

1. **CDR Model Classes** (`com.csg.airtel.aaa4j.domain.model.cdr`)
   - `Payload.java` - Main CDR container
   - `Session.java` - Session information
   - `User.java` - User details
   - `Network.java` - Network/NAS information
   - `Accounting.java` - Accounting metrics

2. **CdrProducer** (`com.csg.airtel.aaa4j.domain.produce.CdrProducer`)
   - Publishes CDR records to Kafka
   - Handles JSON serialization
   - Provides error handling and logging

3. **CdrMapper** (`com.csg.airtel.aaa4j.domain.util.CdrMapper`)
   - Maps AccountingRequestDto to CDR Payload
   - Supports Start, Stop, and Interim-Update events
   - Handles data transformations

4. **StartHandler** (`com.csg.airtel.aaa4j.domain.service.StartHandler`)
   - Updated to generate CDRs on accounting start events
   - Integrates with CdrProducer

## CDR Payload Structure

```json
{
  "session": {
    "session_id": "ABC123",
    "session_start_time": "2025-11-13T10:30:00",
    "session_end_time": null,
    "session_duration": 0,
    "termination_cause": null,
    "framed_ip_address": "10.0.0.1"
  },
  "user": {
    "username": "user@example.com",
    "user_type": "default",
    "calling_station_id": "00:11:22:33:44:55",
    "called_station_id": "00:AA:BB:CC:DD:EE"
  },
  "network": {
    "nas_ip_address": "192.168.1.1",
    "nas_port": "1234",
    "nas_port_type": "Wireless-802.11",
    "nas_identifier": "NAS-01",
    "service_type": "Framed-User"
  },
  "accounting": {
    "acct_status_type": "Start",
    "acct_input_octets": 0,
    "acct_output_octets": 0,
    "acct_input_packets": 0,
    "acct_output_packets": 0,
    "acct_session_time": 0,
    "acct_input_gigawords": 0,
    "acct_output_gigawords": 0,
    "acct_terminate_cause": null,
    "event_timestamp": "2025-11-13T10:30:00"
  }
}
```

## Event Types

### 1. Accounting Start
Generated when a new session starts. Contains:
- Session start time
- User information
- Network details
- Initial accounting counters (all zeros)

### 2. Accounting Stop
Generated when a session ends. Contains:
- Session start and end times
- Total data usage (input/output octets)
- Session duration
- Termination cause

### 3. Accounting Interim-Update
Generated periodically during an active session. Contains:
- Current session duration
- Cumulative data usage
- Updated accounting counters

## Usage

### In StartHandler

The CDR is automatically generated when:
1. A new user session is created
2. A new session is added to an existing user

```java
// Generate CDR for accounting start
Payload cdrPayload = CdrMapper.createStartCdrPayload(request);

// Send CDR to Kafka
cdrProducer.produceCdr(cdrPayload, traceId);
```

### For Stop Events (Example Implementation)

```java
public Uni<Void> processAccountingStop(AccountingRequestDto request, String traceId) {
    // Retrieve session data
    return utilCache.getUserData(request.username())
        .onItem().transformToUni(userSessionData -> {
            Session session = findSession(userSessionData, request.sessionId());

            // Create Stop CDR
            Payload cdrPayload = CdrMapper.createStopCdrPayload(
                request,
                session.getStartTime(),
                request.acctInputOctets(),
                request.acctOutputOctets(),
                request.acctTerminateCause()
            );

            // Send CDR
            return cdrProducer.produceCdr(cdrPayload, traceId);
        });
}
```

### For Interim-Update Events (Example Implementation)

```java
public Uni<Void> processAccountingInterim(AccountingRequestDto request, String traceId) {
    return utilCache.getUserData(request.username())
        .onItem().transformToUni(userSessionData -> {
            Session session = findSession(userSessionData, request.sessionId());

            // Create Interim CDR
            Payload cdrPayload = CdrMapper.createInterimCdrPayload(
                request,
                session.getStartTime(),
                request.acctInputOctets(),
                request.acctOutputOctets()
            );

            // Send CDR
            return cdrProducer.produceCdr(cdrPayload, traceId);
        });
}
```

## Configuration

### Required Dependencies (pom.xml)

```xml
<dependency>
    <groupId>io.quarkus</groupId>
    <artifactId>quarkus-smallrye-reactive-messaging-kafka</artifactId>
</dependency>
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
</dependency>
```

### Application Properties

See `application.properties.example` for complete configuration.

Key configurations:
- Kafka broker address
- CDR topic name
- Serialization settings
- Optional Kafka producer settings

## Logging

CDR operations are logged with trace IDs for debugging:

```
[traceId: ABC123] CDR created for session: SESSION_001, user: user@example.com
[traceId: ABC123] CDR successfully sent to message broker
```

## Error Handling

The CDR producer includes comprehensive error handling:
- Serialization errors are logged and recovered
- Kafka send failures are logged and recovered
- The main business flow continues even if CDR generation fails

## Testing

Example test case:

```java
@Test
void testCdrGeneration() {
    AccountingRequestDto request = new AccountingRequestDto(
        "testuser@example.com",
        "SESSION_123",
        "10.0.0.1",
        "192.168.1.1",
        // ... other fields
    );

    Payload cdr = CdrMapper.createStartCdrPayload(request);

    assertNotNull(cdr.getSession());
    assertEquals("SESSION_123", cdr.getSession().getSessionId());
    assertEquals("Start", cdr.getAccounting().getAcctStatusType());
}
```

## Monitoring

Monitor the following:
1. CDR production rate
2. Kafka topic lag
3. CDR serialization errors
4. Message broker connectivity

## Best Practices

1. Always include trace IDs for debugging
2. Ensure all required fields in AccountingRequestDto are populated
3. Monitor Kafka topic for message delivery
4. Implement dead letter queues for failed messages
5. Archive CDRs for compliance and auditing

## Future Enhancements

1. Add support for custom CDR fields
2. Implement CDR batching for better performance
3. Add CDR validation before sending
4. Implement CDR enrichment with additional data
5. Add support for multiple output formats (JSON, CSV, Avro)
