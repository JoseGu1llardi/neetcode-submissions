class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] frequency = new int[26];

        for (char c : s.toCharArray()) {
            int index = c - 'a';
            frequency[index]++;
        }

        for (char c : t.toCharArray()) {
            int index = c - 'a';

            if (frequency[index] == 0) {
                return false;
            }

            frequency[index]--;
        }

        return true;
    }
}
