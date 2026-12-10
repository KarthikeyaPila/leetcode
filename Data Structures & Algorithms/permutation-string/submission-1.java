class Solution {
    public boolean checkInclusion(String s1, String s2) {
        // this is a fixed length sliding window problem: 

        if (s1.length() > s2.length()) {
            return false;
        }

        HashMap<Character, Integer> hm1 = new HashMap<>();
        HashMap<Character, Integer> hm2 = new HashMap<>();

        for (int i=0; i < s1.length(); i++) {
            char c1 = s1.charAt(i);
            hm1.put(c1, hm1.getOrDefault(c1, 0) + 1);
        }

        for (int i=0; i < s2.length(); i++) {
            char end = s2.charAt(i);
            hm2.put(end, hm2.getOrDefault(end, 0) + 1);

            // shrink by 1 if the length exceeds s1.legnth;
            // so that the fixed size window remians.
            if (i >= s1.length()) {  
                char start = s2.charAt(i - s1.length());
                if (hm2.get(start) == 1) {
                    hm2.remove(start);
                } else {
                    hm2.put(start, hm2.get(start) - 1);
                }
            }

            if (hm1.equals(hm2)) {
                return true;
            }
        }

        return false;
    }
}
