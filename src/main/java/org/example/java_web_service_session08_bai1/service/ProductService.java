package org.example.java_web_service_session08_bai1.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.java_web_service_session08_bai1.dto.StockRequest;
import org.example.java_web_service_session08_bai1.entity.Product;
import org.example.java_web_service_session08_bai1.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public String stockIn(
            StockRequest request,
            String username,
            String role
    ) {

        int updated = productRepository.stockIn(
                request.getSku(),
                request.getQuantity()
        );

        if (updated == 0) {
            throw new RuntimeException("Khong tìm thấy sản phẩm");
        }

        return "Còn hàng";
    }

    @Transactional
    public String stockOut(
            StockRequest request,
            String username,
            String role
    ) {

        int updated = productRepository.stockOut(
                request.getSku(),
                request.getQuantity()
        );

        if (updated == 0) {
            throw new RuntimeException("Hết hàng hoặc không tìm thấy sản phẩm");
        }

        return "Hết hàng";
    }

    public String inspectInventory(
            String username,
            String role
    ) {

        List<Product> products = productRepository.findAll();

        int totalQuantity = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantity() * p.getPrice())
                .sum();

        return "Tổng số lượng: "
                + totalQuantity
                + ", Total Value: "
                + totalValue;
    }

    public String deleteProduct(
            Long id,
            String username,
            String role
    ) {

        productRepository.deleteById(id);

        return "Xóa thành công";
    }
}