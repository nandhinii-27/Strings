class Solution(object):
    def sortVowels(self, s):
        """
        :type s: str
        :rtype: str
        """
        vowels = "aeiouAEIOU"
        c = []
        t = [0]*len(s)
        for i in range(len(s)):
            if s[i] not in vowels:
                t[i] = s[i]
            else:
                c.append(s[i])
        c.sort()
        idx = 0
        for l in range(len(t)):
            if t[l]==0:
                t[l] = c[idx]
                idx += 1
        return "".join(t)
        