class Solution {
    public String reverseVowels(String s) {
        char[] a = s.toCharArray();
        int j = a.length - 1;
        for (int i = 0; i < j; i++) {
            if ("aeiouAEIOU".indexOf(a[i]) != -1) {
                while (i < j && "aeiouAEIOU".indexOf(a[j]) == -1)
                    j--;
                char temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                j--;
            }
        }
        return new String(a);
    }
}