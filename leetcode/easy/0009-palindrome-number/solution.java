class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        int s=0;
        if(n<0)
        return false;
        else
        {
        while(n>0)
        {
            s=(s*10)+(n%10);
            n=n/10;
        }
        return x==s;
        }
    }
}