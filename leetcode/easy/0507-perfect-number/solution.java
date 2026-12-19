class Solution {
    public boolean checkPerfectNumber(int num) {
        int n=num;
        int s=0;
        for(int i=1;i<n;i++)
        {
            if(n%i==0)
            {
                s=s+i;
            }
        }
        return s==num;
        
    }
}