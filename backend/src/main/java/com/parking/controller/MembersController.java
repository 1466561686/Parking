package com.parking.controller;

import com.parking.vo.ResultVO;
import com.parking.vo.PageVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class MembersController {

    @GetMapping("/members")
    public ResultVO<?> getMembers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String plateNumber,
            @RequestParam(required = false) String status) {

        ArrayList<Member> membersList = new ArrayList<>();
        membersList.add(new Member(1, "京A12345", "张三", "13800138000", "month", new Date(), new Date(), "active", 500));
        membersList.add(new Member(2, "京B67890", "李四", "13900139000", "quarter", new Date(), new Date(), "active", 1200));
        membersList.add(new Member(3, "京C11111", "王五", "13700137000", "year", new Date(), new Date(), "expired", 0));
        membersList.add(new Member(4, "京D22222", "赵六", "13600136000", "month", new Date(), new Date(), "active", 450));
        membersList.add(new Member(5, "京E33333", "钱七", "13500135000", "quarter", new Date(), new Date(), "active", 1100));

        PageVO<Member> pageVO = new PageVO<>(membersList, 5, page, size);
        return ResultVO.success(pageVO);
    }

    @PostMapping("/members/renew")
    public ResultVO<?> renewMember(@RequestBody RenewDTO renewDTO) {
        // 处理会员续费逻辑
        return ResultVO.success(null);
    }

    private static class Member {
        private int id;
        private String plateNumber;
        private String memberName;
        private String phone;
        private String memberType;
        private Date startDate;
        private Date endDate;
        private String status;
        private int balance;

        public Member(int id, String plateNumber, String memberName, String phone, String memberType, Date startDate, Date endDate, String status, int balance) {
            this.id = id;
            this.plateNumber = plateNumber;
            this.memberName = memberName;
            this.phone = phone;
            this.memberType = memberType;
            this.startDate = startDate;
            this.endDate = endDate;
            this.status = status;
            this.balance = balance;
        }

        public int getId() {
            return id;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public String getMemberName() {
            return memberName;
        }

        public String getPhone() {
            return phone;
        }

        public String getMemberType() {
            return memberType;
        }

        public Date getStartDate() {
            return startDate;
        }

        public Date getEndDate() {
            return endDate;
        }

        public String getStatus() {
            return status;
        }

        public int getBalance() {
            return balance;
        }
    }

    private static class RenewDTO {
        private int id;
        private String plateNumber;
        private String memberName;
        private int duration;
        private int amount;
        private String paymentMethod;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }

        public String getMemberName() {
            return memberName;
        }

        public void setMemberName(String memberName) {
            this.memberName = memberName;
        }

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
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
}
