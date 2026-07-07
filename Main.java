import Taxes.Company;
import Taxes.UsnIncome;
import Taxes.UsnIncomeMinusExpenses;

public class Main {
    public static void main(String[] args) {

        Company companyUsnIncome = new Company("ООО Горшок", new UsnIncome());
        companyUsnIncome.shiftMoney(10000);
        companyUsnIncome.shiftMoney(-3000);
        companyUsnIncome.payTaxes();

        Company companyUsnDiff = new Company("АО Цветочник", new UsnIncomeMinusExpenses());
        companyUsnDiff.shiftMoney(30000);
        companyUsnDiff.shiftMoney(-10000);
        companyUsnDiff.payTaxes();

        companyUsnDiff.setTaxSystem(new UsnIncome());
        companyUsnDiff.shiftMoney(15000);
        companyUsnDiff.payTaxes();
    }
}
