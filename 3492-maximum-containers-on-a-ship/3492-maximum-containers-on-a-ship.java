class Solution {
    public int maxContainers(int n, int w, int maxWeight) {
        int totalW=0;
        int m=n*n;
        int ans=0;

        for(int i=0;i<m;i++){
           totalW+=w;
            if(totalW<=maxWeight){
             ans++;
            }else{
                break;
            }

            
        }

        return ans;
    }
}