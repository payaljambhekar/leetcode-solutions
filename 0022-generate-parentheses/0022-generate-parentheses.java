class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> list = new ArrayList<>();

        backtrack(list,"", 0,0,n);

        return list;

    }
    public void backtrack(List<String> list , String current, int open , int close, int n){

        if(current.length() == 2*n){
            list.add(current);
            return;
        }

        if(open < n){
            backtrack(list, current + "(" ,  open+1, close,n);
        }

        if(close < open ){
            backtrack(list , current + ")" , open , close + 1, n);
        }
    }
}