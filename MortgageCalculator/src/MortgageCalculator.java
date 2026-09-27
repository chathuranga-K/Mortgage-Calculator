// Calculate Monthly Mortgage from user input

import java.util.Scanner;
import java.text.NumberFormat;

public class MortgageCalculator {
    public static void main(String[] args){
        // create & initialize as constant variables
        final byte MONTHS_IN_YEAR = 12;
        final byte PERCENT = 100;

        Scanner input = new Scanner(System.in);

        System.out.print("Amount: ");
        int totalAmount = input.nextInt();      // get total Loan Amount

        // get Annual Interest Rate
        System.out.print("Annual Interest Rate: ");
        float annualInterest = input.nextFloat();
        float monthlyInterest = annualInterest / PERCENT / MONTHS_IN_YEAR;      // find Monthly Interest Rate

        // get repayment time period
        System.out.print("Period (Years): ");
        byte years = input.nextByte();
        int numberOfPayments = years * MONTHS_IN_YEAR;

        double mortgage = totalAmount
                * (monthlyInterest* Math.pow(1+monthlyInterest,numberOfPayments))
                / (Math.pow(1+monthlyInterest,numberOfPayments) - 1);

        String formattedMortgage = NumberFormat.getCurrencyInstance().format(mortgage);     // format Mortgage into currency format
        System.out.println("Mortgage: "+ formattedMortgage);

    }
}
