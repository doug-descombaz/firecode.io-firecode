// Averages of Subarrays of Size K (Sliding window, Easy)
// https://firecode.io/problems/java/averages-of-subarrays-of-size-k?ref=gh

public class Solution {
  public double[] averages(int[] arr, int k) {
    // ) This is ripe for off-by-one errors. Double check everything.
    // ) The number of elements in the average array should be the 
    //   length of the input array + 1 - k. So, if there are 5 
    //   elements in the input, and we want to averages of 4 elements
    //   at a time, we would then have 2 different averages.
    // ) There is a boot-up period where we haven't actually read
    //   elements. During boot-up, averages won't be calculated &
    //   captured, and we won't subtract a non-existent number from
    //   the running tally on the first iteration. Boot-up is complete
    //   when k - 1 elements have been read: minus 1 because of 
    //   where we are modifying the tally: we are taking a running 
    //   tally + current element (the one) and then dividing.
    // ) For each (with boot-up caveats), 
    //  ) Divide (tally + current) / k and place it into the next
    //    position of the response array. 
    //      - This will require a unique variable position.
    //      - This will require type conversion.
    //  ) From the tally, subtract the k-1 element back. In other 
    //    words, we are done with the first element in queue.
    //  ) To the tally, add the current element.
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
