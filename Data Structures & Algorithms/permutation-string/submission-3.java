class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] s1CharFreq = new int[26];
        int[] s2CharFreq = new int[26];
        int windowLength = s1.length();

        if(s1.length()>s2.length()){
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            s1CharFreq[s1.charAt(i) - 'a']++;
            s2CharFreq[s2.charAt(i) - 'a']++;
        }

        int j = windowLength - 1;
        
        for(int i=0; i<s2.length(); i++){
           if(Arrays.equals(s1CharFreq, s2CharFreq)){
             return true;
           }

           j++;

           if(j==s2.length()){
             break;
           }

           s2CharFreq[s2.charAt(i)-'a']--;
           s2CharFreq[s2.charAt(j)-'a']++;
        }
        return false;
    }
}
