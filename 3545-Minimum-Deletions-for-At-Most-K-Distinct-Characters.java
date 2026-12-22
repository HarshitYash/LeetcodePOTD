class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char c : s.toCharArray()){
            freq[c - 'a']++;
        }
        Arrays.sort(freq);
        int ans = 0;
        for(int i = 26 - k - 1; i >= 0; i--){
            if(freq[i] == 0) break;
            ans += freq[i];
        }
        return ans;
    }
}