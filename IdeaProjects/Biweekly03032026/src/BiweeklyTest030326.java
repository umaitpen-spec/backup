public class BiweeklyTest030326 {
    //3. You are given an array prices where prices[i] is the price of a given stock on the ith
    //day.
    static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }


}
public static int maxProfit(int[] arr)
{
    int ans = 0,n = arr.length;
    for(int i=1;i<n;i++)
        if(arr[i-1] < arr[i])
            ans += arr[i] - arr[i-1];
    return ans;
}
