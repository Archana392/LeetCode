class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words=s.split(" ");
        if(pattern.length()!=words.length) return false;
        for(int i=0;i<pattern.length();i++)
        {
            if(pattern.indexOf(pattern.charAt(i))!=sIndex(words, words[i])) return false;
        }
        return true;
    }
    int sIndex(String[] words, String word)
    {
        return java.util.Arrays.asList(words).indexOf(word);
    }
}