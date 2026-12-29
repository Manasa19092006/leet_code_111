class Solution {
    public int countSegments(String s) {
        String[] words = s.trim().split("\\s+");
        if (s.trim().isEmpty()) {
            return 0;
        }
        return words.length;
    }
}