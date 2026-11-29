class Solution(object):
    def checkString(self, s):
        if "".join(sorted(s)) == s:
            return True
        else:
            return False    