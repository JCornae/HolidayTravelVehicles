public class TradeInVehicle {
    private String serialNo;
    private String make;
    private String model;
    private int year;

    public TradeInVehicle(String serialNo, String make, String model, int year) {
        this.serialNo = serialNo;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getSerialNo() { return serialNo; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("TradeInVehicle[serialNo=%s, make=%s, model=%s, year=%d]",
            serialNo, make, model, year);
    }
}
