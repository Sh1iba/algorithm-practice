package codewars.kyu6.wholikesit;

public class Main {
    public static void main(String[] args) {

    }

    public static String whoLikesIt(String... names) {
        int num = names.length - 2;
        return switch (names.length) {
            case 0 -> "no one likes this";
            case 1 -> names[0] + " likes this";
            case 2 -> names[0] + " and " + names[1] + " like this";
            case 3 -> names[0] + ", " + names[1] + " and " + names[2] + " like this";
            default -> names[0] + ", " + names[1] + " and " + num + " others like this";
        };
    }
}
