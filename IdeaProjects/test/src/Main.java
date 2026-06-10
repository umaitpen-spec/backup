import java.util.Arrays;

public class Main {
    void main() {
        //System.out.println(noOfWays("12"));
        //System.out.println(noOfWays("226"));
        int[] arr = {-1,2,1,-4};
       int target = 1;
       System.out.println(sum(arr,target));
        //int[] arr = {7, 1, 5, 3, 6, 4};
//        int[] arr1 = {7,6,4,3,1};
        System.out.println(maxProfit(arr));
    }

    private int noOfWays(String str) {
        int n = str.length();
        int[] dp = new int[n];
        dp[0] = 1;
        dp[1] = 1;
        for(int i=1;i<n;i++)
        {
            dp[i] = dp[i-1];
            //System.out.println(str.charAt(i-1) == '1');
            //System.out.println(str.charAt(i)-'0'< 7);
            //System.out.println(dp[i]);
            if((str.charAt(i-1) == '1' || str.charAt(i-1) == '2') && (str.charAt(i)-'0' < 7))
                dp[i]++;
        }
        return dp[n-1];
    }

    public static int sum(int[] arr,int target)
    {
        Arrays.sort(arr);
        int n = arr.length, ans = Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            int num1 = arr[i];
            int left = i+1,right = n-1;
            while(left < right)
            {
                int s1 = num1 + arr[left] + arr[right];
                if(s1 == target)
                    return s1;
                else if(s1<target)
                    left++;
                else
                    right--;

                ans = Math.min(ans,Math.abs(target-s1));
            }
        }
        return ans;
    }

    public static int maxProfit(int[] arr) {
        int ans = 0, n = arr.length, minIdx = 0;
        int[] minArr = new int[n];
        minArr[0] = arr[0];
        for(int i=1;i<n;i++)
            minArr[i] = Math.min(arr[i],minArr[i-1]);
        int[] maxArr = new int[n];
        for(int i=n-2;i>=0;i--)
            maxArr[i] = Math.max(arr[i],maxArr[i+1]);
        for(int i=0;i<n;i++)
            ans = Math.max(ans,maxArr[i] - minArr[i]);
        return ans;
//        int ans = 0, n = arr.length;
//        for (int i = 0; i < n; i++) {
//            for(int j=i+1;j<n;j++)            {
//                ans = Math.max(ans,arr[j] - arr[i]);
//            }
//        }
//        return ans;
    }
}