package leetcode;

public class ExcelColumnTitleIntoNumber {
    static void main(String[] args) {
        /*
        Problem statement: Leetcode-171
        Given a string columnTitle that represents the column title as appears in an Excel sheet,
        return its corresponding column number.
        Example:
        Input: columnTitle = "A"
        Output: 1
         */
        System.out.println(findTitleNumber1("AB"));
        System.out.println(findTitleNumber2("AB"));
    }
    private static int findTitleNumber1(String columnTitle){
        int result = 0;
        int pow = 0;
        for (int i = columnTitle.length()-1; i >= 0; i--) {
            switch (columnTitle.charAt(i)){
                case 'A' -> result += (1 * Math.powExact(26,pow));
                case 'B' -> result += (2 * Math.powExact(26,pow));
                case 'C' -> result += (3 * Math.powExact(26,pow));
                case 'D' -> result += (4 * Math.powExact(26,pow));
                case 'E' -> result += (5 * Math.powExact(26,pow));
                case 'F' -> result += (6 * Math.powExact(26,pow));
                case 'G' -> result += (7 * Math.powExact(26,pow));
                case 'H' -> result += (8 * Math.powExact(26,pow));
                case 'I' -> result += (9 * Math.powExact(26,pow));
                case 'J' -> result += (10 * Math.powExact(26,pow));
                case 'K' -> result += (11 * Math.powExact(26,pow));
                case 'L' -> result += (12 * Math.powExact(26,pow));
                case 'M' -> result += (13 * Math.powExact(26,pow));
                case 'N' -> result += (14 * Math.powExact(26,pow));
                case 'O' -> result += (15* Math.powExact(26,pow));
                case 'P' -> result += (16* Math.powExact(26,pow));
                case 'Q' -> result += (17* Math.powExact(26,pow));
                case 'R' -> result += (18* Math.powExact(26,pow));
                case 'S' -> result += (19* Math.powExact(26,pow));
                case 'T' -> result += (20* Math.powExact(26,pow));
                case 'U' -> result += (21* Math.powExact(26,pow));
                case 'V' -> result += (22* Math.powExact(26,pow));
                case 'W' -> result += (23* Math.powExact(26,pow));
                case 'X' -> result += (24* Math.powExact(26,pow));
                case 'Y' -> result += (25* Math.powExact(26,pow));
                case 'Z' -> result += (26* Math.powExact(26,pow));
            }
            pow++;
        }
        return result;
    }
    private static int findTitleNumber2(String columnTitle){
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
