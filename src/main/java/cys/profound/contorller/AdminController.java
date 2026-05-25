package cys.profound.contorller;

import cys.profound.domain.Product;
import cys.profound.domain.ProductOption;
import cys.profound.dto.ProductDTO;
import cys.profound.dto.ProductOptionViewDto;
import cys.profound.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {
    private final ProductService productService;

    @GetMapping("/product/list")
    public ResponseEntity<?> adminProductList(){
        System.out.println("ssss");
        List<ProductDTO> productListAll = productService.adminProductList();
        return ResponseEntity.ok(productListAll);
    }
}
