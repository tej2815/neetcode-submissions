class Solution {
    public void reverseString(char[] s) {
        int n=s.length;
        char[] temp=new char[n];
        for(int i=n-1,j=0;i>=0;i--,j++){
            temp[j]=s[i];
        }
        for(int i=0;i<n;i++){
            s[i]=temp[i];
        }
    }
}