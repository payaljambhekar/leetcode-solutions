class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();
        
            int sum =0;

            for(int j = shifts.length - 1; j >= 0; j--){

                sum = ((sum + shifts[j]) % 26);

                arr[j] = (char)('a' + (arr[j] - 'a' + sum) % 26);
            }

        return new String(arr);
    }
}