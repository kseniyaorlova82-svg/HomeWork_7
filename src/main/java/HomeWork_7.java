public class HomeWork_7 {

    public static void main(String[] args) {

        // HW 1
        printSentenceReverse1("Java programming is very interesting");
        // HW 2
        printSentenceReverse2("Java programming is very interesting");
        // HW 3
        System.out.println(isPalindrom("Level"));
        // HW 4
        System.out.println(isPalindromSentence("Step on no pets"));
    }
    // HW 1
    public static void printSentenceReverse1(String str) {

        str = str.trim();

        String[] ar = str.split(" ");

        for (int i = ar.length - 1; i >= 0; i--) {
            System.out.println(ar[i]);
        }
    }
    // HW 2
    public static void printSentenceReverse2(String str) {

        str = str.trim();

        String[] ar = str.split(" ");

        for (int i = ar.length - 1; i >= 0; i--) {

            StringBuilder sb = new StringBuilder(ar[i]);

            System.out.println(sb.reverse().toString());
        }
    }
    // HW 3
    public static boolean isPalindrom(String str) {

        str = str.trim();

        StringBuilder sb = new StringBuilder();

        char[] ar = str.toCharArray();

        for (int i = ar.length - 1; i >= 0; i--) {
            sb.append(ar[i]);
        }

        String res = sb.toString();

        return str.equalsIgnoreCase(res);
    }
    // HW 4
    public static boolean isPalindromSentence(String str) {
        str = str.trim();
        str = str.toLowerCase();
        str = str.replace(" ", "");

        StringBuilder sb = new StringBuilder(str);

        String res = sb.reverse().toString();

        return str.equalsIgnoreCase(res);
    }
}

