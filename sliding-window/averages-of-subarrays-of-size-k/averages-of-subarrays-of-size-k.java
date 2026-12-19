// Averages of Subarrays of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/averages-of-subarrays-of-size-k?ref=gh

public class Solution {
  public double[] averages(int[] arr, int k) {
    // ) The number of elements in the average array should be the 
    // length of the input array - k. 
    // ) There is a boot-up period where we haven't actually read
    //   elements. During boot-up, averages won't be calculated &
    //   captured, and we won't subtract a non-existent number from
    //   the running tally on the first iteration. Boot-up is complete
    //   when k elements have been read. The boot-up period is k
    //   k iterations.
    // ) For each (with boot-up caveats), 
    //  ) from the tally, subtract the kth element back.
    //  ) to the tally, add the current element.
    //  ) divide tally by k and place it into the next position of the
    //    averages response array. 
    //      - This will require a unique variable.
    //      - This will require type conversion.
    double[] response = new double[arr.length + 1 - k];
    int responsePos = 0;
    int tally = 0;

    for(int i = 0; i < arr.length; i++){      
      if(i < k - 1){
        tally += arr[i];
        continue;
      }

      response[responsePos++] = (tally + arr[i]) / (double)k;
      tally -= arr[i - (k - 1)];
      tally += arr[i];
    }

    return response;
  }
}
