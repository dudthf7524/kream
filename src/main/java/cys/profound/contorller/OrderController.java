package cys.profound.contorller;

import cys.profound.dto.TossPaymentResult;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    @PostMapping("/create")
    public ResponseEntity<?> createOrder(@RequestBody TossPaymentResult result) {
        System.out.println("📌 Toss 결제 결과 들어옴: " + result);

//        orderService.createOrder(result);
        return ResponseEntity.ok().build();
    }
}
