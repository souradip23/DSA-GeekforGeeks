
class Solution {
    public int getMinDiff(int[] arr, int k) {

        Arrays.sort(arr);

        int maxi = arr[arr.length - 1];
        int mini = arr[0];

        int ans = maxi - mini;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] - k < 0) {
                continue;
            }

            maxi = Math.max(arr[arr.length - 1] - k, arr[i - 1] + k);

            mini = Math.min(arr[0] + k, arr[i] - k);

            ans = Math.min(ans, maxi - mini);
        }

        return ans;
    }
}