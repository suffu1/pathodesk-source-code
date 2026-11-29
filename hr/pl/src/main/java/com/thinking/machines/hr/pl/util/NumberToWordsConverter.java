package com.thinking.machines.hr.pl.util;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class NumberToWordsConverter {

    private static final String[] units = {
        "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] tens = {
        "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    private static String convertLessThanThousand(int number) {
        String current;
        if (number % 100 < 20) {
            current = units[number % 100];
            number /= 100;
        } else {
            current = units[number % 10];
            number /= 10;
            current = tens[number % 10] + (current.isEmpty() ? "" : " " + current);
            number /= 10;
        }
        if (number == 0) return current;
        return units[number] + " Hundred" + (current.isEmpty() ? "" : " " + current);
    }

    public static String convertDoubleToWords(BigDecimal totalCost) {
        if (totalCost == null || totalCost.compareTo(BigDecimal.ZERO) == 0) {
            return "Zero Rupees Only";
        }

        // 2 decimal places rounding safe calculation ke liye
        totalCost = totalCost.setScale(2, RoundingMode.HALF_UP);

        long rupees = totalCost.longValue();
        int paise = totalCost.remainder(BigDecimal.ONE).multiply(new BigDecimal("100")).intValue();

        StringBuilder result = new StringBuilder();

        if (rupees > 0) {
            result.append(convertRupees(rupees)).append(" Rupees");
        }

        if (paise > 0) {
            if (result.length() > 0) {
                result.append(" and ");
            }
            result.append(convertLessThanThousand(paise)).append(" Paise");
        }

        result.append(" Only");
        return result.toString();
    }

    private static String convertRupees(long number) {
        if (number == 0) return "";

        String result = "";

        if (number >= 10000000) { // Crore
            result += convertRupees(number / 10000000) + " Crore ";
            number %= 10000000;
        }
        if (number >= 100000) { // Lakh
            result += convertRupees(number / 100000) + " Lakh ";
            number %= 100000;
        }
        if (number >= 1000) { // Thousand
            result += convertRupees(number / 1000) + " Thousand ";
            number %= 1000;
        }
        if (number > 0) {
            result += convertLessThanThousand((int) number);
        }

        return result.trim();
    }
}