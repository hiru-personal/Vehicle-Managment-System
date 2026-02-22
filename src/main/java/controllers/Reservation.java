package controllers;

public class Reservation {
    private String name, mobile, vehicleNo, dateTime, type, term, exitTime;

    public Reservation(String name, String mobile, String vehicleNo, String dateTime, String type, String term, String exitTime) {
        this.name = name;
        this.mobile = mobile;
        this.vehicleNo = vehicleNo;
        this.dateTime = dateTime;
        this.type = type;
        this.term = term;
        this.exitTime = exitTime;
    }

    public static Reservation fromCSV(String line) {
        String[] parts = line.split(",", -1); // -1 preserves trailing empty strings
        String exit = parts.length > 6 ? parts[6] : "";
        return new Reservation(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], exit);
    }

    public String toCSV() {
        return String.join(",", name, mobile, vehicleNo, dateTime, type, term, exitTime != null ? exitTime : "");
    }

    public String getVehicleNo() {
        return this.vehicleNo;
    }

    // Getters and Setters omitted for brevity
    // Add them if needed for JSP access or Servlet editing
}
