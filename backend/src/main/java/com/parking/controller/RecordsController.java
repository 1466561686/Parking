package com.parking.controller;

import com.parking.vo.ResultVO;
import com.parking.vo.PageVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;

@RestController
@RequestMapping("/api")
public class RecordsController {

    @GetMapping("/parking-records")
    public ResultVO<?> getParkingRecords(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String plateNumber,
            @RequestParam(required = false) String status) {

        ArrayList<ParkingRecord> recordsList = new ArrayList<>();
        recordsList.add(new ParkingRecord(1, "京A12345", "A区", "A01", "temp", new Date(), null, "1小时", 15, "pending"));
        recordsList.add(new ParkingRecord(2, "京B67890", "B区", "B02", "month", new Date(), null, "2小时", 0, "free"));
        recordsList.add(new ParkingRecord(3, "京C11111", "C区", "C01", "temp", new Date(), new Date(), "3小时", 25, "paid"));
        recordsList.add(new ParkingRecord(4, "京D22222", "A区", "A03", "temp", new Date(), null, "45分钟", 12, "pending"));
        recordsList.add(new ParkingRecord(5, "京E33333", "D区", "D06", "month", new Date(), null, "1.5小时", 0, "free"));

        PageVO<ParkingRecord> pageVO = new PageVO<>(recordsList, 5, page, size);
        return ResultVO.success(pageVO);
    }

    private static class ParkingRecord {
        private int id;
        private String plateNumber;
        private String area;
        private String slotNumber;
        private String type;
        private Date entryTime;
        private Date exitTime;
        private String duration;
        private int amount;
        private String paymentStatus;

        public ParkingRecord(int id, String plateNumber, String area, String slotNumber, String type, Date entryTime, Date exitTime, String duration, int amount, String paymentStatus) {
            this.id = id;
            this.plateNumber = plateNumber;
            this.area = area;
            this.slotNumber = slotNumber;
            this.type = type;
            this.entryTime = entryTime;
            this.exitTime = exitTime;
            this.duration = duration;
            this.amount = amount;
            this.paymentStatus = paymentStatus;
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

        public String getSlotNumber() {
            return slotNumber;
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

        public String getDuration() {
            return duration;
        }

        public int getAmount() {
            return amount;
        }

        public String getPaymentStatus() {
            return paymentStatus;
        }
    }
}
