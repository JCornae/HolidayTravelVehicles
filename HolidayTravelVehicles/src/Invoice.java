import java.util.Date;

public class Invoice {
    private String invoiceNo;
    private Date date;
    private double negotiatedPrice;
    private double tax;
    private double licenseFee;
    private double tradeInAllowance;
    private double finalTotal;
    private boolean customerSignature;

    public Invoice(String invoiceNo, Date date, double negotiatedPrice, double tax,
                   double licenseFee, double tradeInAllowance, double finalTotal, boolean customerSignature) {
        this.invoiceNo = invoiceNo;
        this.date = date;
        this.negotiatedPrice = negotiatedPrice;
        this.tax = tax;
        this.licenseFee = licenseFee;
        this.tradeInAllowance = tradeInAllowance;
        this.finalTotal = finalTotal;
        this.customerSignature = customerSignature;
    }

    public String getInvoiceNo() { return invoiceNo; }
    public Date getDate() { return date; }
    public double getNegotiatedPrice() { return negotiatedPrice; }
    public double getTax() { return tax; }
    public double getLicenseFee() { return licenseFee; }
    public double getTradeInAllowance() { return tradeInAllowance; }
    public double getFinalTotal() { return finalTotal; }
    public boolean isCustomerSignature() { return customerSignature; }

    @Override
    public String toString() {
        return String.format("Invoice[no=%s, date=%s, negotiatedPrice=%.2f, tax=%.2f, licenseFee=%.2f, tradeInAllowance=%.2f, finalTotal=%.2f, signed=%b]",
            invoiceNo, date, negotiatedPrice, tax, licenseFee, tradeInAllowance, finalTotal, customerSignature);
    }
}
