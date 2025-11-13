package com.csg.airtel.aaa4j.domain.produce;

import com.csg.airtel.aaa4j.domain.model.cdr.Payload;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.jboss.logging.Logger;

@ApplicationScoped
public class CdrProducer {

    private static final Logger log = Logger.getLogger(CdrProducer.class);

    @Inject
    @Channel("cdr-out")
    Emitter<String> cdrEmitter;

    @Inject
    ObjectMapper objectMapper;

    /**
     * Produces CDR (Call Detail Record) to the configured messaging channel
     *
     * @param payload The CDR payload to be sent
     * @param traceId The trace ID for logging
     * @return Uni<Void> indicating completion
     */
    public Uni<Void> produceCdr(Payload payload, String traceId) {
        return Uni.createFrom().item(payload)
                .onItem().transform(cdr -> {
                    try {
                        String jsonPayload = objectMapper.writeValueAsString(cdr);
                        log.infof("[traceId: %s] CDR created for session: %s, user: %s",
                                traceId,
                                cdr.getSession().getSessionId(),
                                cdr.getUser().getUsername());
                        return jsonPayload;
                    } catch (Exception e) {
                        log.errorf(e, "[traceId: %s] Failed to serialize CDR payload", traceId);
                        throw new RuntimeException("Failed to serialize CDR", e);
                    }
                })
                .onItem().transformToUni(jsonPayload -> {
                    cdrEmitter.send(jsonPayload);
                    log.infof("[traceId: %s] CDR successfully sent to message broker", traceId);
                    return Uni.createFrom().voidItem();
                })
                .onFailure().recoverWithUni(throwable -> {
                    log.errorf(throwable, "[traceId: %s] Error producing CDR", traceId);
                    return Uni.createFrom().voidItem();
                });
    }

    /**
     * Produces CDR without traceId
     *
     * @param payload The CDR payload to be sent
     * @return Uni<Void> indicating completion
     */
    public Uni<Void> produceCdr(Payload payload) {
        return produceCdr(payload, "N/A");
    }
}
