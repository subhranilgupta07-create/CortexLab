class Solution(object):
    def majorityElement(self, nums):
        map = {}
        ans = []
        for i in range(len(nums)):
            if nums[i] in map:
                map[nums[i]] += 1
            else:
                map[nums[i]] = 1
        for key in map:
            if map[key] > len(nums) // 3:
                ans.append(key)
        return ans