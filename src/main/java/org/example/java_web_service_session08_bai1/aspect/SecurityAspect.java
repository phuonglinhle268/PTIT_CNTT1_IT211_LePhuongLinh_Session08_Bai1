package org.example.java_web_service_session08_bai1.aspect;


import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("""
            execution(* org.example.java_web_service_session08_bai1.service.ProductService.deleteProduct(..))
            && args(id, username, role)
            """)
    public void checkAdminRole(
            Long id,
            String username,
            String role
    ) {

        if (!role.equalsIgnoreCase("ADMIN")) {

            throw new SecurityException("Chỉ admin được xóa sản phẩm");
        }
    }
}
