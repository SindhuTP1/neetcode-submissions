class Solution {
    public void reverseString(char[] s) {
        int n=s.length;
        int left=0;
        int right=n-1;
        for(int i=0;i<n;i++){
            while(left<right){
                char temp=s[left];
                s[left]=s[right];
                s[right]=temp;

                left++;
                right--;
                
            }

        }
        
    }
}