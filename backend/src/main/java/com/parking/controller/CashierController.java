package com.parking.controller;

import com.parking.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class CashierController {

    @GetMapping("/cashier/overview")
    public ResultVO<?> getCashierOverview() {
        CashierData cashierData = new CashierData();
        cashierData.setTodayIncome(12580);
        cashierData.setPendingOrders(5);
        cashierData.setPaidOrders(15);
        cashierData.setAverageAmount(85);

        ArrayList<PendingOrder> pendingOrderList = new ArrayList<>();
        pendingOrderList.add(new PendingOrder("ORD-20240107-001", "京A12345", new Date(), "1小时", 15));
        pendingOrderList.add(new PendingOrder("ORD-20240107-002", "京B67890", new Date(), "2小时", 25));
        pendingOrderList.add(new PendingOrder("ORD-20240107-003", "京C11111", new Date(), "30分钟", 10));
        pendingOrderList.add(new PendingOrder("ORD-20240107-004", "京D22222", new Date(), "1.5小时", 20));
        pendingOrderList.add(new PendingOrder("ORD-20240107-005", "京E33333", new Date(), "4小时", 40));
        cashierData.setPendingOrderList(pendingOrderList);

        return ResultVO.success(cashierData);
    }

    @PostMapping("/cashier/manual-release")
    public ResultVO<?> createManualRelease(@RequestBody ReleaseDTO releaseDTO) {
        // 处理手动放行逻辑
        return ResultVO.success(null);
    }

    private static class CashierData {
        private int todayIncome;
        private int pendingOrders;
        private int paidOrders;
        private int averageAmount;
        private ArrayList<PendingOrder> pendingOrderList;

        public int getTodayIncome() {
            return todayIncome;
        }

        public void setTodayIncome(int todayIncome) {
            this.todayIncome = todayIncome;
        }

        public int getPendingOrders() {
            return pendingOrders;
        }

        public void setPendingOrders(int pendingOrders) {
            this.pendingOrders = pendingOrders;
        }

        public int getPaidOrders() {
            return paidOrders;
        }

        public void setPaidOrders(int paidOrders) {
            this.paidOrders = paidOrders;
        }

        public int getAverageAmount() {
            return averageAmount;
        }

        public void setAverageAmount(int averageAmount) {
            this.averageAmount = averageAmount;
        }

        public ArrayList<PendingOrder> getPendingOrderList() {
            return pendingOrderList;
        }

        public void setPendingOrderList(ArrayList<PendingOrder> pendingOrderList) {
            this.pendingOrderList = pendingOrderList;
        }
    }

    private static class PendingOrder {
        private String orderId;
        private String plateNumber;
        private Date entryTime;
        private String duration;
        private int amount;

        public PendingOrder(String orderId, String plateNumber, Date entryTime, String duration, int amount) {
            this.orderId = orderId;
            this.plateNumber = plateNumber;
            this.entryTime = entryTime;
            this.duration = duration;
            this.amount = amount;
        }

        public String getOrderId() {
            return orderId;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public Date getEntryTime() {
            return entryTime;
        }

        public String getDuration() {
            return duration;
        }

        public int getAmount() {
            return amount;
        }
    }

    private static class ReleaseDTO {
        private String plateNumber;
        private String reason;
        private String remark;

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }
    }
}
