import java.util.Arrays;
class Anagram {

    public static boolean isAnagram(String s1, String s2) {

        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {

        System.out.println(isAnagram("listen", "silent"));
    }
}
