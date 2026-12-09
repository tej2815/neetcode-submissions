class Solution {
    public String clearDigits(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c:s.toCharArray()){
            if(c>='0'&& c<='9'){
                stack.setLength(stack.length()-1);
            }
            else{
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
