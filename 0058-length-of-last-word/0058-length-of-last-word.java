class Solution {
    public int lengthOfLastWord(String s) {
        // String[] str = s.trim().split("\\s+");
        // String lastWord = str[str.length-1];
        // return lastWord.length();
        int count =0;
        s = s.trim();

        for(int i = s.length()-1; i >=0; i--){

                if(s.charAt(i) == ' '){
                    break;
                }else{
                    count++;
                }
            
        }
        return count;
    }
}