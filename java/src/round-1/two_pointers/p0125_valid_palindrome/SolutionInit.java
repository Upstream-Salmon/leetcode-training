package two_pointers.p0125_valid_palindrome;

public class SolutionInit {
    public boolean isPalindrome(String s) {
        String cleaned = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        for (int i = 0; i < cleaned.length() / 2; i++) {
            if (cleaned.charAt(i) != cleaned.charAt(cleaned.length() - 1 - i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        SolutionInit sol = new SolutionInit();
        boolean result = sol.isPalindrome("A man, a plan, a canal: Panama");
        System.out.println(result);
    }
}
