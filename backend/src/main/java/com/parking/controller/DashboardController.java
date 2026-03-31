package com.parking.controller;

import com.parking.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class DashboardController {

    @GetMapping("/dashboard")
    public ResultVO<?> getDashboard() {
        DashboardData dashboardData = new DashboardData();
        dashboardData.setSummary(new Summary(156, 44, 12580, 203));

        ArrayList<Trend> trends = new ArrayList<>();
        trends.add(new Trend("周一", 8500));
        trends.add(new Trend("周二", 9200));
        trends.add(new Trend("周三", 7800));
        trends.add(new Trend("周四", 10500));
        trends.add(new Trend("周五", 11800));
        trends.add(new Trend("周六", 15200));
        trends.add(new Trend("周日", 12580));
        dashboardData.setTrends(trends);

        ArrayList<AreaOccupancy> areaOccupancies = new ArrayList<>();
        areaOccupancies.add(new AreaOccupancy("A区", 85));
        areaOccupancies.add(new AreaOccupancy("B区", 72));
        areaOccupancies.add(new AreaOccupancy("C区", 90));
        areaOccupancies.add(new AreaOccupancy("D区", 65));
        dashboardData.setAreaOccupancy(areaOccupancies);

        ArrayList<LatestRecord> latestRecords = new ArrayList<>();
        latestRecords.add(new LatestRecord(1, "京A12345", "A区", "temp", new Date(), null, "pending", 15));
        latestRecords.add(new LatestRecord(2, "京B67890", "B区", "month", new Date(), null, "free", 0));
        latestRecords.add(new LatestRecord(3, "京C11111", "C区", "temp", new Date(), new Date(), "paid", 25));
        latestRecords.add(new LatestRecord(4, "京D22222", "A区", "temp", new Date(), null, "pending", 20));
        latestRecords.add(new LatestRecord(5, "京E33333", "D区", "month", new Date(), null, "free", 0));
        dashboardData.setLatestRecords(latestRecords);

        return ResultVO.success(dashboardData);
    }

    private static class DashboardData {
        private Summary summary;
        private ArrayList<Trend> trends;
        private ArrayList<AreaOccupancy> areaOccupancy;
        private ArrayList<LatestRecord> latestRecords;

        public Summary getSummary() {
            return summary;
        }

        public void setSummary(Summary summary) {
            this.summary = summary;
        }

        public ArrayList<Trend> getTrends() {
            return trends;
        }

        public void setTrends(ArrayList<Trend> trends) {
            this.trends = trends;
        }

        public ArrayList<AreaOccupancy> getAreaOccupancy() {
            return areaOccupancy;
        }

        public void setAreaOccupancy(ArrayList<AreaOccupancy> areaOccupancy) {
            this.areaOccupancy = areaOccupancy;
        }

        public ArrayList<LatestRecord> getLatestRecords() {
            return latestRecords;
        }

        public void setLatestRecords(ArrayList<LatestRecord> latestRecords) {
            this.latestRecords = latestRecords;
        }
    }

    private static class Summary {
        private int activeCars;
        private int availableSlots;
        private int todayIncome;
        private int todayTraffic;

        public Summary(int activeCars, int availableSlots, int todayIncome, int todayTraffic) {
            this.activeCars = activeCars;
            this.availableSlots = availableSlots;
            this.todayIncome = todayIncome;
            this.todayTraffic = todayTraffic;
        }

        public int getActiveCars() {
            return activeCars;
        }

        public int getAvailableSlots() {
            return availableSlots;
        }

        public int getTodayIncome() {
            return todayIncome;
        }

        public int getTodayTraffic() {
            return todayTraffic;
        }
    }

    private static class Trend {
        private String day;
        private int income;

        public Trend(String day, int income) {
            this.day = day;
            this.income = income;
        }

        public String getDay() {
            return day;
        }

        public int getIncome() {
            return income;
        }
    }

    private static class AreaOccupancy {
        private String name;
        private int occupancyRate;

        public AreaOccupancy(String name, int occupancyRate) {
            this.name = name;
            this.occupancyRate = occupancyRate;
        }

        public String getName() {
            return name;
        }

        public int getOccupancyRate() {
            return occupancyRate;
        }
    }

    private static class LatestRecord {
        private int id;
        private String plateNumber;
        private String area;
        private String type;
        private Date entryTime;
        private Date exitTime;
        private String paymentStatus;
        private int amountDue;

        public LatestRecord(int id, String plateNumber, String area, String type, Date entryTime, Date exitTime, String paymentStatus, int amountDue) {
            this.id = id;
            this.plateNumber = plateNumber;
            this.area = area;
            this.type = type;
            this.entryTime = entryTime;
            this.exitTime = exitTime;
            this.paymentStatus = paymentStatus;
            this.amountDue = amountDue;
        }

        public int getId() {
            return id;
        }

        public String getPlateNumber() {
            return plateNumber;
        }

        public String getArea() {
            return area;
        }

        public String getType() {
            return type;
        }

        public Date getEntryTime() {
            return entryTime;
        }

        public Date getExitTime() {
            return exitTime;
        }

        public String getPaymentStatus() {
            return paymentStatus;
        }

        public int getAmountDue() {
            return amountDue;
        }
    }
}
