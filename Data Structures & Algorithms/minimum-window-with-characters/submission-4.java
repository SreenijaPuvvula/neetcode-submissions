class Solution {
    public String minWindow(String s, String t) {
        int count = 0;
        HashMap<Character, Integer> tFreq = new HashMap<>();
        HashMap<Character, Integer> sFreq = new HashMap<>();
        String shortestST = "";
        char ch;
        int minWindowLength = 100001;
        int start=-1, end=-1;

        for (int i = 0; i < t.length(); i++) {
            tFreq.put(t.charAt(i), tFreq.getOrDefault(t.charAt(i), 0) + 1);
        }

        int left = 0, right = 0;

        while (right < s.length()) {
            ch = s.charAt(right);
            if (tFreq.containsKey(ch)) {
                sFreq.put(ch, sFreq.getOrDefault(ch, 0) + 1);
                int currCharFreq = sFreq.get(ch);
                if (currCharFreq == tFreq.get(ch)) {
                    count++;
                }

                while (count == tFreq.size()) {
                    if (right - left + 1 < minWindowLength) {
                        minWindowLength = right - left + 1;
                        start = left;
                        end = right;
                    }

                    char out = s.charAt(left);
                    if (tFreq.containsKey(out)) {
                        sFreq.put(out, sFreq.getOrDefault(out, 0) - 1);
                        if (sFreq.get(out) < tFreq.get(out)) {
                            count--;
                        }
                    }
                    left++;
                }
            }
            right++;
        }
        if(start!=-1){
            shortestST = s.substring(start, end + 1);
        }
        return shortestST;
    }
}
