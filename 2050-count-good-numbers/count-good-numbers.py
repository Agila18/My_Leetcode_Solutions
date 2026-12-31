class Solution(object):
    def countGoodNumbers(self, n):
        MOD = (10 ** 9) + 7
        odd = n // 2
        even = (n + 1) // 2
        return (pow(4,odd,MOD) * pow(5,even,MOD)) % MOD
        """
        :type n: int
        :rtype: int
        """
        