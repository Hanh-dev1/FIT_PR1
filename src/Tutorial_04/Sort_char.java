package Tutorial_04;

public class Sort_char {
    public static void main (String [] args) {
        System.out.println(sortCharacters("acb"));
        System.out.println(sortCharacters("banana"));
        System.out.println(sortCharacters("a1b2c3d4"));
    }

    public static String sortCharacters(String s) {
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length - 1; i++) {
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] > chars[j]) {
                    char temp = chars[i];
                    chars[i] = chars[j];
                    chars[j] = temp;
                }
            }
        }
        return new String(chars);
    }
}
