package codewars.kyu5.mergedstringchecker;

public class Main {
    public static void main(String[] args) {
        System.out.println(isMerge("codewars", "code", "wars"));
    }

    public static boolean isMerge(String s, String part1, String part2) {
        int i = 0;
        int j = 0;
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < s.length(); k++) {
            if(s.charAt(k) == part1.charAt(i) && s.charAt(k) == part2.charAt(j)) {
                isMerge()
            }
            if (i < part1.length() && s.charAt(k) == part1.charAt(i) ) {
                sb.append(s.charAt(k));
                i++;
                continue;
            } else if (j < part2.length() && s.charAt(k) == part2.charAt(j)) {
                sb.append(s.charAt(k));
                j++;
                continue;
            }
            return false;

        }
        System.out.println(sb.toString());
        return sb.toString().equals(s);
    }
}
