package org.example;

import java.util.*;

public class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Map<Integer, Set<Integer>> map = new HashMap<>();
        Set<Answer> r = new HashSet<>();

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) numbers.add(nums[i]);
        Collections.sort(numbers);

        for (int i = 0; i < nums.length - 2; i++) {
            int m = i+1, n = nums.length - 1;
            while (m < n) {
                int v = numbers.get(i) + numbers.get(m) + numbers.get(n);
                if (v < 0) m++;
                else if (v > 0) n--;
                else {
                    Answer answer = new Answer();
                    answer.first = numbers.get(i);
                    answer.second = numbers.get(m);
                    answer.third = numbers.get(n);
                    r.add(answer);
                    m++;
                    n--;
                }
            }
        }

        return r.stream().
                map(Answer::toList).
                toList();
    }

    public static class Answer {
        public int first;
        public int second;
        public int third;

        @Override
        public int hashCode() {
            return Objects.hash(first, second, third);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Answer answer)) return false;

            return Objects.equals(answer.first, first) &&
                    Objects.equals(answer.second, second) &&
                    Objects.equals(answer.third, third);
        }

        public List<Integer> toList() {
            List<Integer> l = new ArrayList<>();
            l.add(first);
            l.add(second);
            l.add(third);

            return l;
        }
    }

    public List<List<Integer>> threeSum2(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum > 0) {
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                }
            }
        }
        return res;
    }
}
