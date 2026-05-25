package cys.profound.contorller;

import cys.profound.dto.ProductCreate;
import cys.profound.dto.ProductDetail;
import cys.profound.dto.ProductList;
import cys.profound.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
//@CrossOrigin
//        (
//                origins = "http://localhost:5173",
//                allowCredentials = "true"  // ✅ 필수!
//        )
public class ProductController {
    private final ProductService productService;

    @PostMapping("/create")
    public void productCreate(@RequestBody ProductCreate productCreate) {
        productService.productCreate(productCreate);
    }

//        @GetMapping("/list")
//        public ResponseEntity<?> productList(){
//               List<ProductList> productList = productService.productList();
//               return ResponseEntity.ok(productList);
//        }

    @GetMapping("/list")
    public ResponseEntity<?> productListCategory(
            @RequestParam("categoryCode") String categoryCode
    ) {
        System.out.println(categoryCode);
        if (categoryCode.equals("100")) {
            List<ProductList> productListAll = productService.productListByAll();
            return ResponseEntity.ok(productListAll);
        } else {
            List<ProductList> productListCategory  = productService.productListByCategoryCode(categoryCode);
            return ResponseEntity.ok(productListCategory);
        }

    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getCategory(
            @PathVariable("id") Long id
    ) {
        System.out.println(id);
        ProductDetail productDetail = productService.productDetail(id);
        return ResponseEntity.ok(productDetail);
    }
}
