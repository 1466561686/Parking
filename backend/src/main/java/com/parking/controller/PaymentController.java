package com.parking.controller;

import com.parking.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/api")
public class PaymentController {

    @GetMapping("/payment/order/{token}")
    public ResultVO<?> getPaymentOrder(@PathVariable String token) {
        // 模拟获取支付订单
        PaymentOrder order = new PaymentOrder(
                token,
                "ORD-" + System.currentTimeMillis(),
                "京A12345",
                25,
                "temp",
                new Date(),
                "pending",
                "请扫描二维码支付"
        );
        return ResultVO.success(order);
    }

    @PostMapping("/payment/pay")
    public ResultVO<?> payOrder(@RequestBody PayDTO payDTO) {
        // 模拟支付处理
        PayResult result = new PayResult(
                payDTO.getOrderId(),
                "success",
                "支付成功",
                System.currentTimeMillis(),
                payDTO.getAmount()
        );
        return ResultVO.success(result);
    }

    private static class PaymentOrder {
        private String token;
        private String orderId;
        private String plateNumber;
        private int amount;
        private String type;
        private Date createTime;
        private String status;
        private String qrCode;

        public PaymentOrder(String token, String orderId, String plateNumber, int amount, String type, Date createTime, String status, String qrCode) {
            this.token = token;
            this.orderId = orderId;
            this.plateNumber = plateNumber;
            this.amount = amount;
            this.type = type;
            this.createTime = createTime;
            this.status = status;
            this.qrCode = qrCode;
        }

        public String getToken() {
            return token;
        }

        public String getOrderId() {
            return orderId;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public int getAmount() {
            return amount;
        }

        public String getType() {
            return type;
        }

        public Date getCreateTime() {
            return createTime;
        }

        public String getStatus() {
            return status;
        }

        public String getQrCode() {
            return qrCode;
        }
    }

    private static class PayDTO {
        private String orderId;
        private int amount;
        private String paymentMethod;

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public int getAmount() {
            return amount;
        }

        public void setAmount(int amount) {
            this.amount = amount;
        }

        public String getPaymentMethod() {
            return paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }
    }

    private static class PayResult {
        private String orderId;
        private String status;
        private String message;
        private long payTime;
        private int amount;

        public PayResult(String orderId, String status, String message, long payTime, int amount) {
            this.orderId = orderId;
            this.status = status;
            this.message = message;
            this.payTime = payTime;
            this.amount = amount;
        }

        public String getOrderId() {
            return orderId;
        }

        public String getStatus() {
            return status;
        }

        public String getMessage() {
            return message;
        }

        public long getPayTime() {
            return payTime;
        }

        public int getAmount() {
            return amount;
        }
    }
}
