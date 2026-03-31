package com.parking.controller;

import com.parking.vo.ResultVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
@RequestMapping("/api")
public class ParkingController {

    @GetMapping("/parking-map")
    public ResultVO<?> getParkingMap() {
        ArrayList<ParkingArea> parkingAreas = new ArrayList<>();

        // A区
        ArrayList<ParkingSlot> aSlots = new ArrayList<>();
        aSlots.add(new ParkingSlot(1, "A01", "occupied", "京A12345"));
        aSlots.add(new ParkingSlot(2, "A02", "available", null));
        aSlots.add(new ParkingSlot(3, "A03", "occupied", "京B67890"));
        aSlots.add(new ParkingSlot(4, "A04", "available", null));
        aSlots.add(new ParkingSlot(5, "A05", "reserved", null));
        aSlots.add(new ParkingSlot(6, "A06", "available", null));
        aSlots.add(new ParkingSlot(7, "A07", "occupied", "京C11111"));
        aSlots.add(new ParkingSlot(8, "A08", "available", null));
        aSlots.add(new ParkingSlot(9, "A09", "available", null));
        aSlots.add(new ParkingSlot(10, "A10", "occupied", "京D22222"));
        parkingAreas.add(new ParkingArea(1, "A区", aSlots));

        // B区
        ArrayList<ParkingSlot> bSlots = new ArrayList<>();
        bSlots.add(new ParkingSlot(11, "B01", "available", null));
        bSlots.add(new ParkingSlot(12, "B02", "occupied", "京E33333"));
        bSlots.add(new ParkingSlot(13, "B03", "available", null));
        bSlots.add(new ParkingSlot(14, "B04", "available", null));
        bSlots.add(new ParkingSlot(15, "B05", "occupied", "京F44444"));
        bSlots.add(new ParkingSlot(16, "B06", "available", null));
        bSlots.add(new ParkingSlot(17, "B07", "available", null));
        bSlots.add(new ParkingSlot(18, "B08", "reserved", null));
        bSlots.add(new ParkingSlot(19, "B09", "available", null));
        bSlots.add(new ParkingSlot(20, "B10", "available", null));
        parkingAreas.add(new ParkingArea(2, "B区", bSlots));

        // C区
        ArrayList<ParkingSlot> cSlots = new ArrayList<>();
        cSlots.add(new ParkingSlot(21, "C01", "occupied", "京G55555"));
        cSlots.add(new ParkingSlot(22, "C02", "occupied", "京H66666"));
        cSlots.add(new ParkingSlot(23, "C03", "available", null));
        cSlots.add(new ParkingSlot(24, "C04", "available", null));
        cSlots.add(new ParkingSlot(25, "C05", "occupied", "京I77777"));
        cSlots.add(new ParkingSlot(26, "C06", "available", null));
        cSlots.add(new ParkingSlot(27, "C07", "available", null));
        cSlots.add(new ParkingSlot(28, "C08", "occupied", "京J88888"));
        cSlots.add(new ParkingSlot(29, "C09", "available", null));
        cSlots.add(new ParkingSlot(30, "C10", "available", null));
        parkingAreas.add(new ParkingArea(3, "C区", cSlots));

        // D区
        ArrayList<ParkingSlot> dSlots = new ArrayList<>();
        dSlots.add(new ParkingSlot(31, "D01", "available", null));
        dSlots.add(new ParkingSlot(32, "D02", "available", null));
        dSlots.add(new ParkingSlot(33, "D03", "occupied", "京K99999"));
        dSlots.add(new ParkingSlot(34, "D04", "available", null));
        dSlots.add(new ParkingSlot(35, "D05", "available", null));
        dSlots.add(new ParkingSlot(36, "D06", "occupied", "京L00000"));
        dSlots.add(new ParkingSlot(37, "D07", "available", null));
        dSlots.add(new ParkingSlot(38, "D08", "available", null));
        dSlots.add(new ParkingSlot(39, "D09", "available", null));
        dSlots.add(new ParkingSlot(40, "D10", "reserved", null));
        parkingAreas.add(new ParkingArea(4, "D区", dSlots));

        return ResultVO.success(parkingAreas);
    }

    private static class ParkingArea {
        private int id;
        private String name;
        private ArrayList<ParkingSlot> slots;

        public ParkingArea(int id, String name, ArrayList<ParkingSlot> slots) {
            this.id = id;
            this.name = name;
            this.slots = slots;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public ArrayList<ParkingSlot> getSlots() {
            return slots;
        }
    }

    private static class ParkingSlot {
        private int id;
        private String number;
        private String status;
        private String plateNumber;

        public ParkingSlot(int id, String number, String status, String plateNumber) {
            this.id = id;
            this.number = number;
            this.status = status;
            this.plateNumber = plateNumber;
        }

        public int getId() {
            return id;
        }

        public String getNumber() {
            return number;
        }

        public String getStatus() {
            return status;
        }

        public String getPlateNumber() {
            return plateNumber;
        }
    }
}
