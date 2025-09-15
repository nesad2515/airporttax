import taxesandfees.Tax;

public class main {
    public static void main(String[] args) {
        double passengerFee = Tax.getPassengerFee();
        System.out.println(passengerFee);

        double vat = Tax.computeVAT(10_000);
        System.out.println(vat);
    }
}
