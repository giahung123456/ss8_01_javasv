package com.example.ss8_01.aspect;

import com.example.ss8_01.model.entity.InventoryLog;
import com.example.ss8_01.repository.InventoryLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {

    @Autowired
    private InventoryLogRepository logRepository;

    @Before("execution(* com.example.ss8_01.service.InventoryService.deleteProduct(..))")
    public void checkSecurity(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        String username = (String) args[1];
        String role = (String) args[2];

        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Access Denied! User " + username + " với quyền " + role + " không có quyền xóa sản phẩm.");
        }
    }

    @AfterReturning(
            pointcut = "execution(* com.example.ss8_01.service.InventoryService.stock*(..))",
            returning = "result"
    )
    public void logInventoryAction(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        String action = methodName.substring(5).toUpperCase();

        Object[] args = joinPoint.getArgs();
        String sku = (String) args[0];
        Integer quantity = (Integer) args[1];
        String username = (String) args[2];

        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction("STOCK_" + action);
        log.setDetail("[" + LocalDateTime.now() + "] - User: " + username + " performed STOCK_" + action + " successfully. Quantity changed: " + quantity + " for SKU: " + sku);

        logRepository.save(log);
    }

    @Around("execution(* com.example.ss8_01.service.InventoryService.inspectInventory(..))")
    public Object trackPerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        System.out.println("====== [PERFORMANCE REPORT] : " + (endTime - startTime) + " ms ======");
        return result;
    }
}