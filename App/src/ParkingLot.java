import java.util.*;

class ParkingLot {

    static class Spot {
        String license;
        long entryTime;
    }

    private Spot[] table;
    private int size;

    ParkingLot(int capacity) {
        table = new Spot[capacity];
        size = capacity;
    }

    private int hash(String license) {
        return Math.abs(license.hashCode()) % size;
    }

    public void parkVehicle(String license) {

        int index = hash(license);

        while (table[index] != null) {
            index = (index + 1) % size;
        }

        Spot s = new Spot();
        s.license = license;
        s.entryTime = System.currentTimeMillis();

        table[index] = s;

        System.out.println("Vehicle parked at spot " + index);
    }

    public void exitVehicle(String license) {

        for (int i = 0; i < size; i++) {

            if (table[i] != null && table[i].license.equals(license)) {

                long duration = (System.currentTimeMillis() - table[i].entryTime) / 1000;

                table[i] = null;

                System.out.println("Vehicle exited. Duration: " + duration + " sec");

                return;
            }
        }

        System.out.println("Vehicle not found");
    }

    public static void main(String[] args) {

        ParkingLot lot = new ParkingLot(10);

        lot.parkVehicle("ABC1234");
        lot.parkVehicle("XYZ9999");

        lot.exitVehicle("ABC1234");
    }
}