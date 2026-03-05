package com.yupi.yupicturebackend;

import java.util.*;

/**
 * @author Wu Mingyuan
 * @since 2026-02-11-14:57
 */
public class LeetCode {
}

/**
 * 题目：数组中两数之和等于目标数，输出两数的下标
 *
 * 思路：构造一个map，键放数组中数字的值，值放这个数字的下标。
 * 从前往后遍历，看看map的键中有没有满足键 + 当前遍历值等于目标数的，如果有，则输出；如果没有，则把当前的遍历值和它的数组下标放到map中
 */
class Solution01 {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            if(map.containsKey(target - nums[i])){
                return new int[]{i, map.get(target - nums[i])};
            }
            map.put(nums[i], i);
        }

        throw new IllegalArgumentException("没找到");
    }
}

/**
 * 题目：给一串字符串数组，按照字母异位词来分组
 *
 * 思路：每个字符串，按照字母排序，这样所有的字母异位词长一个样，用这个排好序的字符串当map的键，map的值就是这个字符串所有的异位词
 */
class Solution49 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            char[] tempCharArray = str.toCharArray();
            Arrays.sort(tempCharArray);
            String sortedStr = Arrays.toString(tempCharArray);

            if(!map.containsKey(sortedStr)){
                map.put(sortedStr, new ArrayList<String>());
            }

            map.get(sortedStr).add(str);
        }

        return new ArrayList<>(map.values());
    }
}

/**
 * 题目：给一个字符串，找到最长连续序列
 *
 * 思路：先把每个数加入set中，再遍历set集合，如果set中包含num - 1，则num这个数不是一个序列的开头；
 * 反之，则从这个num开始，每次往num上+1，查找set中是否有值，有就计数加一，没有就退出
 */
class Solution128 {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }

        int longest = 0;
        for(int num: set){                      //这里必须用set，来去重，用nums效率就低了
            if(set.contains(num - 1)){
                continue;
            }

            int curLongest = 0;
            while(set.contains(num)){
                num++;
                curLongest++;
            }
            if(curLongest > longest){
                longest = curLongest;
            }
        }

        return longest;
    }
}

/**
 * 题目：移动0到末尾
 *
 * 思路：用双指针，j往前移动，直到指的数字不为0，然后把值赋给慢指针i，最后快指针结束后，慢指针补充零
 */
class Solution283 {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = 0;
        int n = nums.length;

        while(j < n){
            if(nums[j] != 0){
                nums[i] = nums[j];
                i++;
            }
            j++;
        }

        while(i < n){
            nums[i] = 0;
            i++;
        }
    }
}

/**
 * 题目：盛水最多的容器
 *
 * 思路：双指针，一个指向第一个元素，一个指向最后一个元素，计算当前指针围成的面积，和最大值比较。
 * 然后再比较两个指针指向的值，小的那个，指针往中间移动，有贪心的思想，求下一步的最优解
 */
class Solution11 {
    public int maxArea(int[] height) {
        int n = height.length;
        int l = 0;
        int r = n - 1;
        int max = 0;
        int curMax = 0;

        while(l < r){
            curMax = (r - l) * Math.min(height[l], height[r]);
            max = Math.max(max, curMax);

            if(height[l] < height[r]){
                l++;
            }else{
                r--;
            }
        }

        return max;
    }
}

/**
 * 题目：三数之和等于0
 *
 * 思路：排序后拆解成两数之和，要注意，边界情况特别的多
 */
class Solution15 {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < n-2; i++) {
            if(nums[i] > 0){
                break;
            }

            if(i != 0 && nums[i] == nums[i-1]){
                continue;
            }

            int l = i + 1;
            int r = n - 1;
            int sum = 0 - nums[i];

            while(l < r){
                if(sum == nums[l] + nums[r]){
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    while(l < r && nums[l] == nums[l+1]) l++;
                    while(l < r && nums[r] == nums[r-1]) r--;
                    l++;r--;
                }else if(sum > nums[l] + nums[r]){
                    l++;
                }else{
                    r--;
                }
            }
        }
        return res;
    }
}

/**
 * 题目：接雨水
 *
 * 思路：先用动态规划求出每个柱子左边和右边的最高柱子，他们的最小值再减去当前柱子的高就是这个柱子可以接的水
 */
class Solution42 {
    public int trap(int[] height) {
        int res = 0;
        int n = height.length;
        int[] lMax = new int[n];
        int[] rMax = new int[n];

        lMax[0] = height[0];
        for(int i = 1; i < n; i ++){
            lMax[i] = Math.max(lMax[i-1], height[i]);
        }

        rMax[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--){
            rMax[i] = Math.max(rMax[i+1], height[i]);
        }

        for(int i = 0; i < n; i++){
            res += Math.min(lMax[i], rMax[i]) - height[i];
        }

        return  res;
    }
}

/**
 * 题目：最长无重复字串
 *
 * 思路：双指针，右指针往前走，遇到重复的，左指针就一个个吐出来
 */
class Solution3 {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int n = s.length();
        int max = 0;
        Set<Character> set = new HashSet<>();

        while(r < n){
            while(set.contains(s.charAt(r))){
                set.remove(s.charAt(l));
                l++;
            }

            set.add(s.charAt(r));
            max = Math.max(max, r-l+1);
            r++;
        }

        return max;
    }
}

/**
 * 题目：找到字符串中所有的字母异位词
 *
 * 思路：用滑动窗口，比较的方法是初始化int[26]，有字母出现就在相应位置加一
 */

class Solution438 {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new LinkedList<>();
        int[] sWindows = new int[26];
        int[] pWindows = new int[26];
        int pLength = p.length();
        if(s.length() < p.length()){        //必须加，不然通不过
            return res;
        }

        for (int i = 0; i < pLength; i++) {
            sWindows[s.charAt(i) - 'a']++;
            pWindows[p.charAt(i) - 'a']++;
        }
        if(Arrays.equals(sWindows, pWindows)){
            res.add(0);
        }

        int l = 0;
        int r = pLength;    //定义的时候直接把窗户定义的大一格
        while(r < s.length()){
            sWindows[s.charAt(l) - 'a']--;
            sWindows[s.charAt(r) - 'a']++;
            if(Arrays.equals(sWindows, pWindows)){
                res.add(l+1);
            }
            l++;
            r++;
        }
        return res;
    }
}

/**
 * 题目：和为k的子数组数量有多少（子数组连续）
 *
 * 思路：使用前缀和方法，两个前缀和之差等于k，那么这两个前缀和之间的数组就是符合要求的子数组
 */
class Solution560 {
    public int subarraySum(int[] nums, int k) {
        int res = 0;
        int prefixSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);          //易错！0也是一个前缀和

        for(int num: nums){
            prefixSum += num;
            int target  = prefixSum - k;

            if(map.containsKey(target)){
                res += map.get(target);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return res;
    }
}

/**
 * 题目：滑动窗口中每个窗口的最大值
 *
 * 思路：使用一个双端队列，队列从首到尾维持递减，每次获取最大值时就从首部获取
 */
class Solution239 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> deque = new ArrayDeque<>();
        int n = nums.length;
        int[] res = new int[n - k + 1];

        for (int i = 0; i < n; i++) {
            while(!deque.isEmpty() && nums[deque.getLast()] <= nums[i]){
                deque.removeLast();
            }

            deque.addLast(i);

            if(i >= k + deque.getFirst()){
                deque.removeFirst();
            }

            if(i >= k-1){
                res[i - k + 1] = nums[deque.getFirst()];
            }
        }

        return res;

    }
}


/**
 * 题目：当前字符串中覆盖目标字串的最小字串
 *
 * 思路：一个可伸缩的滑动窗口，每个窗口进行下验证是否符合要求
 */
class Solution76 {
    public String minWindow(String s, String t) {
        int sLen = s.length();
        int tLen = t.length();
        if(tLen > sLen){
            return "";
        }
        int res = Integer.MAX_VALUE;
        int l = 0;
        int r = 0;
        int begin = 0;
        int end = 0;
        int[] sWin = new int[100];
        int[] tWin = new int[100];

        for(int i = 0; i < tLen; i++){
            tWin[t.charAt(i) - 'A']++;
        }

        while(r < sLen){
            sWin[s.charAt(r) - 'A']++;
            while(isCover(sWin, tWin)){
                if(res > r - l + 1){
                    res = r - l + 1;
                    begin = l;
                    end = r;
                }
                sWin[s.charAt(l) - 'A']--;
                l++;
            }
            r++;
        }

        if(res == Integer.MAX_VALUE) return "";
        else return s.substring(begin, end+1);
    }

    public boolean isCover(int[] sWin, int[] tWin){
        for(int i = 0; i < 100; i++){
            if(sWin[i] < tWin[i]){
                return false;
            }
        }
        return true;
    }
}

/**
 * 题目：当前数组中大于等于target的最短子数组
 *
 * 思路：和76题一致
 */
class Solution209 {
    public int minSubArrayLen(int target, int[] nums) {
        int res = Integer.MAX_VALUE;
        int l = 0;
        int r = 0;
        int len = nums.length;
        int sum = 0;

        while(r < len){
            sum += nums[r];
            while(sum >= target){
                res = Math.min(res, r-l+1);
                sum -= nums[l];
                l++;
            }
            r++;
        }

        return res == Integer.MAX_VALUE ? 0: res;
    }
}

/**
 * 数组中的连续子数组的最大值的长度
 *
 * 思路：一维dp
 */
class Solution53 {
    public int maxSubArray(int[] nums) {
        int res = nums[0];
        int curMax = nums[0];

        for(int i = 1; i < nums.length; i++){
            curMax = Math.max(curMax + nums[i], nums[i]);
            res = Math.max(curMax, res);
        }

        return res;
    }
}

/**
 * 题目：合并区间
 *
 * 思路：先把所有区间按照左边数字的大小进行排序，然后再一个个加入结果当中
 */
class Solution56 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0] , b[0]));
        List<int[]> res = new ArrayList<>();
        for(int[] cur: intervals){
            if(res.isEmpty()){
                res.add(cur);
                continue;
            }
            int[] last = res.get(res.size() - 1);
            int lastLeft = last[0];
            int lastRight = last[1];
            int curLeft = cur[0];
            int curRight = cur[1];

            if(lastRight < curLeft){
                res.add(cur);
            }else{
                res.remove(res.size() - 1);
                res.add(new int[]{lastLeft, Math.max(lastRight, curRight)});
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}

/**
 * 题目：轮转数组
 *
 * 思路：轮转数组相当于对数组进行三次翻转，第一个是全体，第二次是k之前的数组，第三次是k之后的数组
 */
class Solution189 {
    public void rotate(int[] nums, int k) {
        int len = nums.length;
        k = k%len;

        reverse(nums, 0, len-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, len-1);
    }

    public void reverse(int[] nums, int start, int end){
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}

/**
 * 题目：数组中除了自身，其他所有数字的乘积
 *
 * 思路：和接雨水的前半段一样，左右各一个一维dp
 */
class Solution238 {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] l = new int[len];
        l[0] = 1;
        for (int i = 1; i < len; i++) {
            l[i] = l[i-1] * nums[i-1];
        }
        int[] r = new int[len];
        r[len-1] = 1;
        int[] res = new int[len];
        res[len-1] = l[len-1] * r[len-1];
        for(int i = len-2; i >= 0; i--){
            r[i] = r[i+1] * nums[i+1];
            res[i] = l[i] * r[i];
        }

        return res;
    }
}

/**
 * 题目：最早未出现的正数
 *
 * 思路：把当前数组当作哈希表，把大于0小于等于len的数放到正确的位置上，再从头遍历
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            while(nums[i] > 0 && nums[i] <= len && nums[nums[i] - 1] != nums[i]){   //注意，必须是while！因为可能交换过来的数字也满足条件
                int temp = nums[nums[i] - 1];       //必须这样交换，不能用temp = nums[i]
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        for (int i = 0; i < len; i++) {
            if(nums[i] != i + 1){
                return i+1;
            }
        }
        return len+1;
    }
}





















