class Solution {
    public boolean Is_vowel(char m)
    {
       
        if(m=='a'|| m=='i'|| m=='o'|| m=='e'|| m=='u')
        {
             return true;
        }
        return false;
    }
    public int maxVowels(String s, int k) {
        int count=0;
        int n=s.length();
        for(int i=0;i<k;i++)
        {
          if(Is_vowel(s.charAt(i)))
          {
            count++;
          }
        }
        int max_count=count;
        for(int i=k;i<n;i++)
        {
            if(Is_vowel(s.charAt(i)))
            {
                count++;
            }
            if(Is_vowel(s.charAt(i-k)))
            {
                count--;
            }
            max_count=Math.max(max_count,count);
        }
        return max_count;
    }
}