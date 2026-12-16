/*
Given an array arr[] containing non-negative integers. You need to insert all elements of the array to deque and return it.

Examples:

Input: arr[] = [1, 2, 3, 4, 5]
Output: [1, 2, 3, 4, 5]
Explanation: After insert in the deque it will look like [1, 2, 3, 4, 5].
Input: arr[] = [1]
Output: [1]
Explanation: After insert in the deque it will look like [1].
Constraints:

1 ≤ arr.size(), arr[i] ≤ 105
  */

class Solution {
    public Deque<Integer> dqInsertion(List<Integer> arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (int num : arr) {
            dq.addLast(num);
        }

        return dq;
    }
}
