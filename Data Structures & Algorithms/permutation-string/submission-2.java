class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] s1CharFreq = new int[26];
        int[] s2CharFreq = new int[26];
        int windowLength = s1.length();

        for (int i = 0; i < s1.length(); i++) {
            s1CharFreq[s1.charAt(i) - 'a']++;
        }

        int i = 0, j = i + windowLength - 1;
        int currCharInd;
        while (i <= s2.length()-windowLength) {
            while (j >= i && j<s2.length()) {
                currCharInd = s2.charAt(j) - 'a';
                if (s1CharFreq[currCharInd] != 0) {
                    s2CharFreq[currCharInd]++;
                    j--;
                } else {
                    Arrays.fill(s2CharFreq, 0);
                    i = j + 1;
                    j = i + windowLength - 1;
                }
            }

            if (j < i) {
                if (Arrays.equals(s1CharFreq,s2CharFreq)) {
                    return true;
                } else {
                    i++;
                    j = i + windowLength - 1;
                    Arrays.fill(s2CharFreq, 0);
                }
            }
        }
        return false;
    }
}
