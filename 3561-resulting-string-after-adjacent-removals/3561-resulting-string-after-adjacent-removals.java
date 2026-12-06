class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));
            int n = sb.length();
            if(n >= 2) {
                char a = sb.charAt(n-1);
                char b = sb.charAt(n-2);
                if(Math.abs(a-b) == 1 || Math.abs(a-b) == 25) {
                    sb.delete(n-2, n);
                }
            }
        }
        return sb.toString();
    }
}