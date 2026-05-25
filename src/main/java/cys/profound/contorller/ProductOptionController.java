package cys.profound.contorller;

import cys.profound.domain.ProductOption;
import cys.profound.dto.ProductOptionDTO;
import cys.profound.service.ProductOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/product/option")
public class ProductOptionController {
    private final ProductOptionService productOptionService;

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> productOptionByProductId(
            @PathVariable("id") Long id
    ) {

        List<ProductOptionDTO> productOptionDTOS = productOptionService.ProductOptionListByProductId(id);
        return ResponseEntity.ok(productOptionDTOS);
    }

    @PostMapping("/create/{id}")
    public void productOption(
            @RequestBody ProductOptionDTO productOptionDTO,
            @PathVariable("id") Long id
    ) {
        System.out.println(productOptionDTO.getCount());
        System.out.println(productOptionDTO.getSize());
        System.out.println(id);
        productOptionService.productOptionCreate(productOptionDTO, id);
    }

    @DeleteMapping("/delete/{id}")
    public void productCreate(
            @PathVariable("id") Long id
    ) {
        System.out.println(id);
        productOptionService.productOptionDelete(id);
    }
}
