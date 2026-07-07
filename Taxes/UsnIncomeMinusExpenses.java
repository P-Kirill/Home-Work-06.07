package Taxes;

public class UsnIncomeMinusExpenses extends TaxSystem {
    public int calTaxFor(int debit, int credit) {
        int x = debit - credit;
        if (x <= 0) {
            return 0;
        }
        int tax = (int) Math.round(x * 0.15);
        return Math.max(0, tax);
    }
}
