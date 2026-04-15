import java.util.*;
public class Heap {
    public static List<String> findShortStrings(String[] s, int x) {
        List<String> result = new ArrayList<>();
        if (s == null) {
            return result;
        }
        for (int i = 0; i < s.length; i++) {
            if (s[i] != null && !s[i].isEmpty() && s[i].length() < x) {
                result.add(s[i]);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        String[] s = {"zero", " size", "nutella", "jojo", "luna", "isse", "astor", "as", "entretien", "", "cal"};
        int x = 3;
        List<String> result = findShortStrings(s, x);
        System.out.println(result);

        String[] s2 = {"naruto", " rocklee", "sasuke", "jiraya", "hashirama", "minato", "obito", "deidara", "kisame", "kabuto", "nagato"};
        int x2 = 10;
        List<String> result2 = findShortStrings(s2, x2);
        System.out.println(result2);
    }
}




