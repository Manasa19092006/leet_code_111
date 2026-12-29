class Solution {
    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();
        for (char c = 'a'; c <= 'z'; c++) {
            int min = 1000;
            for (String word : words) {
                int count = 0;
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == c) {
                        count++;
                    }
                }
                min = Math.min(min, count);
            }
            for (int i = 0; i < min; i++) {
                ans.add("" + c);
            }
        }
        return ans;
    }
}