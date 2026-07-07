package Taxes;

public class UsnIncome extends TaxSystem {
    public int calTaxFor(int debit, int credit) {
        int tax = (int) Math.round(debit * 0.06);
        return Math.max(0, tax);
    }
}
