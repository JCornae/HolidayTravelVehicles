public class Salesperson {
    private String salespersonId;
    private String name;
    private String phone;

    public Salesperson(String salespersonId, String name, String phone) {
        this.salespersonId = salespersonId;
        this.name = name;
        this.phone = phone;
    }

    public String getSalespersonId() { return salespersonId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return String.format("Salesperson[id=%s, name=%s, phone=%s]",
            salespersonId, name, phone);
    }
}
