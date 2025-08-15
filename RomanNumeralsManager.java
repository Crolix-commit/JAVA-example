public class RomanNumeralsManager {
    private int number;
    public void setNumber(int number) {
        this.number = number;
    }
    public int countDigits() {
        int count = 0, temp = number;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }
    public String convertToWords() {
        int num = number;
        String words = "";
        int[][] ranges = {
            {10000, 90000, 10, 90},
            {1000, 9000, 1, 9},
            {100, 900, 1, 9},
        };
        for (int[] range : ranges) {
            if (num >= range[0]) {
                int digit = num / range[0];
                num %= range[0];
                words += digit == 1 ? "Ten Thousand " :
                         digit == 2 ? "Twenty Thousand " :
                         digit == 3 ? "Thirty Thousand " :
                         digit == 4 ? "Forty Thousand " :
                         digit == 5 ? "Fifty Thousand " :
                         digit == 6 ? "Sixty Thousand " :
                         digit == 7 ? "Seventy Thousand " :
                         digit == 8 ? "Eighty Thousand " :
                         digit == 9 ? "Ninety Thousand " : "";
            }
        }
        if (num >= 1000) {
            int thousand = num / 1000;
            num %= 1000;
            words += thousand == 1 ? "One Thousand " :
                     thousand == 2 ? "Two Thousand " :
                     thousand == 3 ? "Three Thousand " :
                     thousand == 4 ? "Four Thousand " :
                     thousand == 5 ? "Five Thousand " :
                     thousand == 6 ? "Six Thousand " :
                     thousand == 7 ? "Seven Thousand " :
                     thousand == 8 ? "Eight Thousand " :
                     thousand == 9 ? "Nine Thousand " : "";
        }
        if (num >= 100) {
            int hundred = num / 100;
            num %= 100;
            words += hundred == 1 ? "One Hundred " :
                     hundred == 2 ? "Two Hundred " :
                     hundred == 3 ? "Three Hundred " :
                     hundred == 4 ? "Four Hundred " :
                     hundred == 5 ? "Five Hundred " :
                     hundred == 6 ? "Six Hundred " :
                     hundred == 7 ? "Seven Hundred " :
                     hundred == 8 ? "Eight Hundred " :
                     hundred == 9 ? "Nine Hundred " : "";
        }
        if (num >= 10) {
            int tens = num / 10;
            num %= 10;
            if (tens == 1) {
                String[] teens = {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", 
                                  "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
                words += (num == 0) ? teens[0] + " " : teens[num] + " ";
            } else {
                String[] tensWords = {"", "", "Twenty", "Thirty", "Forty", "Fifty", 
                                      "Sixty", "Seventy", "Eighty", "Ninety"};
                words += tensWords[tens] + " ";
            }
        }

        if (num > 0) {
            String[] ones = {"", "One", "Two", "Three", "Four", "Five", 
                             "Six", "Seven", "Eight", "Nine"};
            words += ones[num] + " ";
        }
        return words.trim();
    }
    public String convertToRomanNumeral() {
        if (number > 3999) {
            return "INPUT OUT OF RANGE";
        }
        int num = number;
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        StringBuilder roman = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                roman.append(symbols[i]);
                num -= values[i];
            }
        }
        return roman.toString();
    }
}