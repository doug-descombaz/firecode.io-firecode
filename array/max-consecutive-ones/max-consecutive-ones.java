// Max Consecutive Ones (Array, Easy)
// https://firecode.io/problems/java/max-consecutive-ones?ref=gh

public class Solution {

  public int findMaxConsecutiveOnes(int[] nums) {
    int curr = 0;
    int max = 0;

    for(int i : nums){
      if(i == 1){
        curr++;
        max = curr > max ? curr : max;      
      }
      else{
        curr = 0;
      }
    }

    return max;
  }
}
