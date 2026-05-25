package cys.profound.dto;

import lombok.Data;

@Data
public class TossPaymentResult {
    private String paymentKey;
    private String orderId;
    private String orderName;
    private Long amount;
    private String status;
    private String approvedAt;
}