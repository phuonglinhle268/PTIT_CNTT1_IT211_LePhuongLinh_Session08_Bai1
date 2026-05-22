package org.example.java_web_service_session08_bai1.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class PerformanceTrackingAspect {

    @Around("""
            execution(* org.example.java_web_service_session08_bai1.service.ProductService.inspectInventory(..))
            """)
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info(
                "inspectInventory executed in {} ms",
                (end - start)
        );

        return result;
    }
}