package StackQueues;

import java.util.*;

public class NextGreaterElement {

    public static int[] nextGreaterElement(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) {
                res[stack.pop()] = nums[i];
            }
            stack.push(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 2, 25};
        int[] res = nextGreaterElement(nums);

        System.out.println("Next Greater Elements:");
        System.out.println(Arrays.toString(res)); // [5, 25, 25, -1]
    }
}
