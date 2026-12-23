class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[256];
        Arrays.fill(last,-1);

        long sum =0;
        long count =0;
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            sum+= i - last[ch];
            count+=sum;
            last[ch] = i;
        }
        return count;
    }
}
