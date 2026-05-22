package billing;

public class Bill {

    private String billId;
    private String patientId;
    private double consultationFee;
    private double medicineCharges;
    private double roomCharges;
    private double discount;
    private double totalAmount;
    private boolean isPaid;

    public Bill(String billId, String patientId, double consultationFee,
                double medicineCharges, double roomCharges, double discount) {
        this.billId = billId;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.medicineCharges = medicineCharges;
        this.roomCharges = roomCharges;
        this.discount = discount;
        this.isPaid = false;
        this.totalAmount = calculateTotal();
    }

    public String getBillId() {
        return billId;
    }

    public String getPatientId() {
        return patientId;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean b) {
        this.isPaid = b;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double calculateTotal() {
        double subtotal = consultationFee + medicineCharges + roomCharges;
        return subtotal - (subtotal * discount / 100);
    }

    public double calculateTotal(double extraCharges) {
        double subtotal = consultationFee + medicineCharges + roomCharges + extraCharges;
        return subtotal - (subtotal * discount / 100);
    }

    public void displayInfo() {
        System.out.println("Bill ID          : " + billId);
        System.out.println("Patient ID       : " + patientId);
        System.out.println("Consultation Fee : Rs. " + consultationFee);
        System.out.println("Medicine Charges : Rs. " + medicineCharges);
        System.out.println("Room Charges     : Rs. " + roomCharges);
        System.out.println("Discount         : " + discount + "%");
        System.out.println("Total Amount     : Rs. " + calculateTotal());
        System.out.println("Status           : " + (isPaid ? "Paid" : "Unpaid"));
    }
}