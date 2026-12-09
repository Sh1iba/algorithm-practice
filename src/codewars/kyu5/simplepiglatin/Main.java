package codewars.kyu5.simplepiglatin;

import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        System.out.println(pigIt("Pig latin is cool"));
    }

    public static String pigIt(String str) {
        Pattern pattern = Pattern.compile("[A-Z]");
        if(pattern.matcher(str).matches()) {}
        String end = "ay";
        StringBuilder sb = new StringBuilder();
        String[] arr = str.split(" ");
        for (int i = 0; i < arr.length; i++) {
            String word = arr[i];
            if (Character.isLetter(word.charAt(0))) {
                char firstSym = word.charAt(0);
                word = word.substring(1);
                sb.append(word)
                        .append(firstSym)
                        .append(end);
            }else {
                sb.append(word);
            }

            if (i != arr.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
