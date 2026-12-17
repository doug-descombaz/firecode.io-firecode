// Fibonacci Number (Recursion, Easy)
// https://firecode.io/problems/java/fibonacci-number?ref=gh

import java.util.Map;
import java.util.HashMap;

public class Solution {
  private Map<Integer, Integer> cache = new HashMap<>();

  public int fibonacci(int n) {
    if(n <= 1){
      return n;
    }

    int penultimate, previous = 0;

    if(cache.containsKey(n - 2)){
      penultimate = cache.get(n - 2);
    }
    else{
      penultimate = fibonacci(n - 2);
    }

    if(cache.containsKey(n - 1)){
      previous = cache.get(n - 1);
    }
    else{
      previous = fibonacci(n - 1);
    }

    return penultimate + previous;
  }
}
