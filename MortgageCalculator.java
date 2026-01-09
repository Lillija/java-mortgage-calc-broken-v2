public class MortgageCalculator {
    static void MortgageCalculator(){
    int credit;
    float yearlyPercentageRate;
    int years;

    final byte MONTH_IN_YEAR = 12;
    final byte PERCENT = 100;

    public MortgageCalculator(int credit, float yearlyPercentageRate, int years) {
        this.credit = credit;
        this.yearlyPercentageRate = yearlyPercentageRate;
        this.years = years;
    }}

    private int getMonths() {
        int getMonths = this.years * (MONTH_IN_YEAR);
        return getMonths;
    }

    private float getMonthlyRate() {
        float getMonthlyRate = this.yearlyPercentageRate / (PERCENT / MONTH_IN_YEAR);
        return getMonthlyRate;
    }

    private double getFutureValueInterestFactor() {
       double getFutureValueInterestFactor = Math.pow((1 + getMonthlyRate()), getMonths());
        return getFutureValueInterestFactor;
    }

    // https://www.luminor.lv/lv/privatpersonam/hipotekara-kredita-kalkulators
    public double calculate() {
        double monthlyMortgagePayment = this.credit * (getMonthlyRate() * getFutureValueInterestFactor()) / (getFutureValueInterestFactor() - 1);
        Math.round(monthlyMortgagePayment * 100d / 100d); // two digits after the decimal point
        return monthlyMortgagePayment;
        }
    }
