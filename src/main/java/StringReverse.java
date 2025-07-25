public class StringReverse {
    /**
     * Reverses a string using a loop.
     *
     * @param str a String.
     * @return the reversed version of the input string.
     */
    public String reverse(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            rev += str.charAt(i); 
        }
        return rev;
    }
}
