package org.example.java_web_service_session08_bai1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.java_web_service_session08_bai1.dto.StockRequest;
import org.example.java_web_service_session08_bai1.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public String stockIn(
            @Valid @RequestBody StockRequest request,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return productService.stockIn(request, username, role);
    }

    @PostMapping("/stock-out")
    public String stockOut(
            @Valid @RequestBody StockRequest request,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return productService.stockOut(request, username, role);
    }

    @GetMapping("/inspect")
    public String inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return productService.inspectInventory(username, role);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {

        return productService.deleteProduct(id, username, role);
    }
}