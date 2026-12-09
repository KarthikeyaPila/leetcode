class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> charFreq = new HashMap<>();
        int maxLen = 0; 

        int left = 0; 
        int maxF = 0; 

        for(int right=0; right<s.length(); right++) {
            // increase the charFreq of the current char.
            charFreq.put(s.charAt(right), charFreq.getOrDefault(s.charAt(right), 0) + 1);
            // update the max freq till now int he charFreq
            maxF = Math.max(maxF, charFreq.get(s.charAt(right)));

            // reduce from left while replacable.
            while((right-left+1) - maxF > k) {
                charFreq.put(s.charAt(left), charFreq.getOrDefault(s.charAt(left), 0)-1);
                left++;
            }

            maxLen = Math.max((right-left+1), maxLen);
        }

        return maxLen;
    }
}

// you don't really update the maxFreq with the reduction is cause: 
// as we've already calculated the output for that specific freq. 
// we're just interested in the output of the max length. not the individual freq.

// but if the question was about also giving the string back. 
// then you'd have multiple candidates, and then you must need to change the maxFreq as well. 