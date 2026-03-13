package com.example.demo.advice;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;

@Component
@Aspect
public class LoggerAOP {

    private static final Logger logger = LogManager.getLogger(LoggerAOP.class);

    @Before("execution(* com.example.demo.web.*(..))")
    public void beforeAdvice(JoinPoint joinPoint) {
        HttpServletRequest request =
            ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes())
            .getRequest();

        logger.info("Request URL: {}", request.getRequestURL());
        logger.info("HTTP Method: {}", request.getMethod());
        logger.info("Remote Address: {}", request.getRemoteAddr());
        logger.info("Controller Method: {}", joinPoint.getSignature().toShortString());
        logger.info("Arguments: {}", Arrays.toString(joinPoint.getArgs()));
    }
}
