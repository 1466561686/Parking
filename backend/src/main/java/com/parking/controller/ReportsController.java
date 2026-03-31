package com.parking.controller;

import com.parking.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class ReportsController {

    @GetMapping("/reports")
    public ResultVO<?> getReports() {
        ReportData reportData = new ReportData();

        ArrayList<IncomeData> incomeDataList = new ArrayList<>();
        incomeDataList.add(new IncomeData("2024-01-01", 8500));
        incomeDataList.add(new IncomeData("2024-01-02", 9200));
        incomeDataList.add(new IncomeData("2024-01-03", 7800));
        incomeDataList.add(new IncomeData("2024-01-04", 10500));
        incomeDataList.add(new IncomeData("2024-01-05", 11800));
        incomeDataList.add(new IncomeData("2024-01-06", 15200));
        incomeDataList.add(new IncomeData("2024-01-07", 12580));
        reportData.setIncomeData(incomeDataList);

        ArrayList<TrafficData> trafficDataList = new ArrayList<>();
        trafficDataList.add(new TrafficData("2024-01-01", 120));
        trafficDataList.add(new TrafficData("2024-01-02", 135));
        trafficDataList.add(new TrafficData("2024-01-03", 110));
        trafficDataList.add(new TrafficData("2024-01-04", 145));
        trafficDataList.add(new TrafficData("2024-01-05", 160));
        trafficDataList.add(new TrafficData("2024-01-06", 190));
        trafficDataList.add(new TrafficData("2024-01-07", 175));
        reportData.setTrafficData(trafficDataList);

        ArrayList<TypeData> typeDataList = new ArrayList<>();
        typeDataList.add(new TypeData("临停", 65));
        typeDataList.add(new TypeData("月卡", 25));
        typeDataList.add(new TypeData("季卡", 8));
        typeDataList.add(new TypeData("年卡", 2));
        reportData.setTypeData(typeDataList);

        ArrayList<PaymentData> paymentDataList = new ArrayList<>();
        paymentDataList.add(new PaymentData("微信支付", 45000));
        paymentDataList.add(new PaymentData("支付宝", 35000));
        paymentDataList.add(new PaymentData("现金", 15000));
        paymentDataList.add(new PaymentData("银行卡", 10000));
        reportData.setPaymentData(paymentDataList);

        return ResultVO.success(reportData);
    }

    private static class ReportData {
        private ArrayList<IncomeData> incomeData;
        private ArrayList<TrafficData> trafficData;
        private ArrayList<TypeData> typeData;
        private ArrayList<PaymentData> paymentData;

        public ArrayList<IncomeData> getIncomeData() {
            return incomeData;
        }

        public void setIncomeData(ArrayList<IncomeData> incomeData) {
            this.incomeData = incomeData;
        }

        public ArrayList<TrafficData> getTrafficData() {
            return trafficData;
        }

        public void setTrafficData(ArrayList<TrafficData> trafficData) {
            this.trafficData = trafficData;
        }

        public ArrayList<TypeData> getTypeData() {
            return typeData;
        }

        public void setTypeData(ArrayList<TypeData> typeData) {
            this.typeData = typeData;
        }

        public ArrayList<PaymentData> getPaymentData() {
            return paymentData;
        }

        public void setPaymentData(ArrayList<PaymentData> paymentData) {
            this.paymentData = paymentData;
        }
    }

    private static class IncomeData {
        private String date;
        private int amount;

        public IncomeData(String date, int amount) {
            this.date = date;
            this.amount = amount;
        }

        public String getDate() {
            return date;
        }

        public int getAmount() {
            return amount;
        }
    }

    private static class TrafficData {
        private String date;
        private int count;

        public TrafficData(String date, int count) {
            this.date = date;
            this.count = count;
        }

        public String getDate() {
            return date;
        }

        public int getCount() {
            return count;
        }
    }

    private static class TypeData {
        private String name;
        private int value;

        public TypeData(String name, int value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public int getValue() {
            return value;
        }
    }

    private static class PaymentData {
        private String method;
        private int amount;

        public PaymentData(String method, int amount) {
            this.method = method;
            this.amount = amount;
        }

        public String getMethod() {
            return method;
        }

        public int getAmount() {
            return amount;
        }
    }
}
