// Decimal to Binary (Recursion, Easy)
// https://firecode.io/problems/java/decimal-to-binary?ref=gh

public class Solution {
  public String toBinary(int decimal) {
    if(decimal == 0){
      return "0";
    }
    StringBuilder str = new StringBuilder();

    while(decimal > 0){
      str.insert(0, decimal % 2);
      decimal /= 2;
    }

    return str.toString();
  }
}
