class Solution {
    public boolean isAnagram(String s, String t) {



        // char[] sArr = s.toCharArray();
        // char[] tArr = t.toCharArray();
        // Arrays.sort(sArr);
        // Arrays.sort(tArr);

        // return Arrays.equals(sArr, tArr);

        if(s.length() != t.length()){
            return false;
        }


        int[] storage = new int[26];

        for(int i = 0; i < s.length(); i++){
            storage[s.charAt(i) - 'a']++;
            storage[t.charAt(i) - 'a']--;
        }

        for(int num : storage){
            if(num != 0){
                return false;
            }
        }
        return true;
    }
}