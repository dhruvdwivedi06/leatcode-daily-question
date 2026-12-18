from typing import List
class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        P = [0] * (n + 1)
        C = [0] * (n + 1)
        for i in range(n):
            P[i + 1] = P[i] + nums[i]
            C[i + 1] = C[i] + cost[i]

        dp = [0] * (n + 1)
        for i in range(n - 1, -1, -1):
            tail = k * (C[n] - C[i])
            dp[i] = min(P[j] * (C[j] - C[i]) + tail + dp[j] for j in range(i + 1, n + 1))
        return dp[0]