class GfG {

    // function to check if the substring 
    // s[i...j] is a palindrome
    static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            
            // if characters at the ends are not the same, 
            // it's not a palindrome
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    static int minChar(String s) {
        int cnt = 0;
        int i = s.length() - 1;
        
        // iterate from the end of the string, checking for the 
        // longest palindrome starting from the beginning
        while (i >= 0 && !isPalindrome(s, 0, i)) {
            i--;
            cnt++;
        }
        
        return cnt;
    }

    public static void main(String[] args) {
        String s = "aacecaaaa";
        System.out.println(minChar(s));
    }
}
