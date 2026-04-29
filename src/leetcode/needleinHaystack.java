package leetcode;

public class needleinHaystack {
    public int strStr(String haystack, String needle) {
        int len = needle.length();
        int len1 = haystack.length() - len;

        for (int i = 0; i <= len1; i++) {
            if (haystack.substring(i, i+len).equals(needle)) {
                return i;
            }

        }
        return -1;
    }

    public static void main (String [] args){
        String haystack = "sadbutsad";
        String needle = "sad";
        needleinHaystack nh = new needleinHaystack();
        System.out.println(nh.strStr(haystack, needle));
    }
}

