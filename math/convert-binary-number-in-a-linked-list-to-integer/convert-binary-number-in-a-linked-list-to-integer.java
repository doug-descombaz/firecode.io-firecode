// Convert Binary Number in a Linked List to Integer (Math, Easy)
// https://firecode.io/problems/java/convert-binary-number-in-a-linked-list-to-integer?ref=gh

public class Solution {

  public int getDecimalValue(ListNode head) {
    // ) Create an int variable called `decimal` = 0.
    // ) Loop list from head to tail.
    //  ) Left shift the `decimal` variable 1 position.    
    //  ) Capture the digit at each node.
    //  ) Add the value captured to the `decimal` variable.
    //  ) Move head = head.next.
    // ) Return the `decimal` variable.

    int decimal = 0;
    while(head != null){
      decimal <<= 1;
      decimal += head.data;
      head = head.next;
    }
    return decimal;
  }
}
