class Solution {
    public int solution(int[] a, int[] b) {
        
        int k = 0;
        
        for(int i=0; i<a.length; i++) {
            
            k = k + a[i]*b[i];
        }
        
        return k;
    }
}