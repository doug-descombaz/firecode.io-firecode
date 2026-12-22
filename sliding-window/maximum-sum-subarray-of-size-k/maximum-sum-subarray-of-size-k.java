// Maximum Sum Subarray of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/maximum-sum-subarray-of-size-k?ref=gh

public class Solution {
  public int maxSum(int[] arr, int k) { 
    int max = 0;
    int buffer = 0;

    int i = 0;
    do {
      buffer += arr[i++];
      System.out.printf("Buffer @%d = %d\n", (i -1), buffer);
      if(i < k){
        System.out.printf("Booting...\n");
        continue;
      }

      max = max > buffer ? max : buffer;
      System.out.println("max = " + max);
      buffer -= arr[i - k];
    } while(i < arr.length);

    return max;
  }
}
