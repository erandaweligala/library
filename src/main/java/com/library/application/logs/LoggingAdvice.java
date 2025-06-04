package com.library.application.logs;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Slf4j
@Aspect
public class LoggingAdvice {

    @SneakyThrows
    @Around("execution(* com.library.domain.service..*(..)))")
    public Object logServiceInfo(ProceedingJoinPoint proceedingJoinPoint) {
          long start = System.currentTimeMillis();
            log.info("SERVICE_INITIATED | {} ms",start);
            if(log.isDebugEnabled()) {
                log.debug("SERVICE_INITIATED|REQUEST_ARGS : {}", Arrays.toString(proceedingJoinPoint.getArgs()));
            }
            Object object = proceedingJoinPoint.proceed();
            long elapsedTime = System.currentTimeMillis() - start;
            log.info("SERVICE_TERMINATED|{} ms", elapsedTime);
            String response = new ObjectMapper().writeValueAsString(object);
            if(log.isDebugEnabled()) {
            log.debug("SERVICE_TERMINATED|RESPONSE_BODY : {}|{} ms", response, elapsedTime);
            }
            return object;
        }

    @SneakyThrows
    @Around("execution(* com.library.external.repository..*(..)))")
    public Object logRepositoryInfo(ProceedingJoinPoint proceedingJoinPoint) {
        long start = System.currentTimeMillis();
        log.info("REPOSITORY_INITIATED | {} ms",start);
        if(log.isDebugEnabled()) {
            log.debug("REPOSITORY_INITIATED|REQUEST_ARGS : {}", Arrays.toString(proceedingJoinPoint.getArgs()));
        }
        Object object = proceedingJoinPoint.proceed();
        long elapsedTime = System.currentTimeMillis() - start;
        log.info("REPOSITORY_TERMINATED|{} ms", elapsedTime);

        if(log.isDebugEnabled()) {
            String response = new ObjectMapper().writeValueAsString(object);
            log.debug("REPOSITORY_TERMINATED|RESPONSE_BODY : {}|{} ms", response, elapsedTime);
        }
        return object;
    }

    @SneakyThrows
    @Around("execution(* com.library.application.controller..*(..)))")
    public Object logControllerInfo(ProceedingJoinPoint proceedingJoinPoint) {
        long start = System.currentTimeMillis();

        log.info("CONTROLLER_REQUEST_INITIATED | {} ms",start);
        if(log.isDebugEnabled()) {
            log.debug("CONTROLLER_INITIATED|REQUEST_ARGS : {}", Arrays.toString(proceedingJoinPoint.getArgs()));
        }
        Object object = proceedingJoinPoint.proceed();
        long elapsedTime = System.currentTimeMillis() - start;
        log.info("CONTROLLER_TERMINATED|{} ms", elapsedTime);

        if(log.isDebugEnabled()) {
            String response = new ObjectMapper().writeValueAsString(object);
            log.debug("CONTROLLER_TERMINATED|RESPONSE_BODY : {}|{} ms", response, elapsedTime);
        }
        return object;
    }
}
