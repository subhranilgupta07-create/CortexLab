class Solution(object):
    def digitSum(self, s, k):
        while len(s) > k:
            A = []
            j = 0
            while j < len(s):
                A.append(s[j:j+k])
                j += k
            s = ""
            for p in range(len(A)):
                s += str(sum(map(int, A[p])))
        return s