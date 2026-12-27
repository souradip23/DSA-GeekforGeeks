class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // code here

        if(2L * (r-l) + 1 < n){
            return new int[]{-1};
        }

        int[] res = new int[n];

        int peakIdx = Math.max(1, n-1-(r-l));

        int idx = 0;
        int val = r-peakIdx;

        // Increasing part
        while(idx <= peakIdx){
            res[idx++] = val++;
        }

        // Decreasing part
        val = r-1;

        while(idx < n){
            res[idx++] = val--;
        }

        return res;
    }
}