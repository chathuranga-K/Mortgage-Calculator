// Calculate Monthly Mortgage from user input

import java.util.Scanner;
import java.text.NumberFormat;

public class MortgageCalculator {
    public static void main(String[] args) {
        // create & initialize as constant variables
        final byte MONTHS_IN_YEAR = 12;
        final byte PERCENT = 100;
        int totalAmount = 0;
        float monthlyInterest = 0;
        int numberOfPayments = 0;

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Amount: ");
            totalAmount = input.nextInt(); // get total Loan Amount
            if (totalAmount >= 1000 && totalAmount <= 1_000_000) break; // check whether the amount (between $1k - $1M)
            System.out.println("The Minimum & Maximum Loan amount should be ($1000 - $1M)");
        }

        while (true) {
            // get Annual Interest Rate
            System.out.print("Annual Interest Rate: ");
            float annualInterest = input.nextFloat();
            if (annualInterest >= 0 && annualInterest <= 30) {
                monthlyInterest = annualInterest / PERCENT / MONTHS_IN_YEAR; // find Monthly Interest Rate
                break;
            }
            System.out.println("Annual Interest Rate should be (1-30)");
        }
        while (true) {
            // get repayment time period
            System.out.print("Period (annual installments): ");
            byte years = input.nextByte();
            if (years >= 1 && years <= 30) {
                numberOfPayments = years * MONTHS_IN_YEAR;
                break;
            }
            System.out.println("Periods should be between 1 and 30");
        }

        // Calculate the mortgage value using a method
        calculate(totalAmount, monthlyInterest, numberOfPayments);
    }



    // Use a method for Mortgage Calculation
    static void calculate(int totalAmount, float monthlyInterest, int numberOfPayments) {
        double mortgage = totalAmount
                * (monthlyInterest* Math.pow(1+monthlyInterest,numberOfPayments))
                / (Math.pow(1+monthlyInterest,numberOfPayments) - 1);

        String formattedMortgage = NumberFormat.getCurrencyInstance().format(mortgage); // format Mortgage into currency format
        System.out.println("Mortgage: "+ formattedMortgage);
    }




}
