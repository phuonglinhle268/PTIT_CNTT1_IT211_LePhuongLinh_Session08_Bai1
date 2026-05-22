package org.example.java_web_service_session08_bai1.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.example.java_web_service_session08_bai1.dto.StockRequest;
import org.example.java_web_service_session08_bai1.entity.InventoryLog;
import org.example.java_web_service_session08_bai1.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("""
            execution(* org.example.java_web_service_session08_bai1.service.ProductService.stockIn(..))
            && args(request, username, role)
            """)
    public void logStockIn(
            StockRequest request,
            String username,
            String role
    ) {

        saveLog(
                username,
                "STOCK_IN",
                request.getQuantity()
        );
    }

    @AfterReturning("""
            execution(* org.example.java_web_service_session08_bai1.service.ProductService.stockOut(..))
            && args(request, username, role)
            """)
    public void logStockOut(
            StockRequest request,
            String username,
            String role
    ) {

        saveLog(
                username,
                "STOCK_OUT",
                request.getQuantity()
        );
    }

    private void saveLog(
            String username,
            String action,
            Integer quantity
    ) {

        String detail =
                "[" + LocalDateTime.now() + "] - User: "
                        + username
                        + " chọn "
                        + action
                        + " thành công. Số lượng thay đổi: "
                        + quantity;

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action(action)
                .detail(detail)
                .build();

        inventoryLogRepository.save(log);
    }
}
