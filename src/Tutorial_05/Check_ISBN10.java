package Tutorial_05;

public class Check_ISBN10 {
    public static void main (String [] args) {
        System.out.println(checkISBN(""));
        System.out.println(checkISBN(null));
        System.out.println(checkISBN("0123456789"));
        System.out.println(checkISBN("ISANUMBER"));
        System.out.println(checkISBN("01 23 456"));
        System.out.println(checkISBN("13-56-78@"));
        System.out.println(checkISBN("013601267"));
        System.out.println(checkISBN("013031997"));
    }

    public static String checkISBN(String isbnString) {
        if(isbnString == null || isbnString.length() < 9) {
            return "Invalid ISBN: Empty or argument that is too short.";
        }
        if(isbnString.length() > 9) {
            return "Invalid ISBN: The argument is too long.";
        }
        if(isbnString.contains(" ")) {
            return "Invalid ISBN: Space within the argument.";
        }
        if(isbnString.matches(".*[a-zA-Z].*")) {
            return "Invalid ISBN: Non-numeric argument.";
        }
        if(!isbnString.matches("[0-9]+")) {
            return "Invalid ISBN: Special characters are not allowed.";
        }

        int sum = 0;
        for(int i = 0; i < 9; i++) {
            int digit = isbnString.charAt(i) - '0';
            sum += digit * (i + 1);
        }

        int checksum = sum % 11;
        String checksumDigit;
        if(checksum == 10) {
            checksumDigit = "X";
        } else {
            checksumDigit = String.valueOf(checksum);
        }
        return isbnString + checksumDigit;
    }
}
