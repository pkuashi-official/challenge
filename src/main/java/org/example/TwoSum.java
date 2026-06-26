package org.example;

import java.util.HashSet;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashSet<Integer> numbers = new HashSet<>();
        for (int i = 0; i < nums.length; i++) numbers.add(nums[i]);

        for (int i = 0; i < nums.length; i++) {
            if (numbers.contains(target - nums[i]))  {
                int[] r = {nums[i], target - nums[i]};
                return r;
            };
        }

        return null;
    }
}
