import java.util.*;
class Solution {
    public String smallestPalindrome(String s) {
        char[] arr=s.toCharArray();
        Arrays.sort(arr);
        StringBuilder left=new StringBuilder();
        StringBuilder mid=new StringBuilder();
        int n =arr.length;
        for (int i=0;i<n;) {
            int j=i;
            while (j<n&&arr[i]==arr[j]) {
                j++;
            }
            int count =j-i;
            for (int k=0;k<count/2;k++) {
                left.append(arr[i]);
            }
            if (count%2!=0) {
                mid.append(arr[i]);
            }
            i=j;
        }
        String right = new StringBuilder(left).reverse().toString();
        return left.toString() + mid + right;
    }
}