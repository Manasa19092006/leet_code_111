class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        paragraph = paragraph.toLowerCase();
        String[] words = paragraph.split("[!?',;. ]+");
        Map<String, Integer> map = new HashMap<>();
        for (String word : words) {
            if (!Arrays.asList(banned).contains(word)) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }
        String ans = "";
        int max = 0;
        for (String word : map.keySet()) {
            if (map.get(word) > max) {
                max = map.get(word);
                ans = word;
            }
        }
        return ans;
    }
}