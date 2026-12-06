class Solution {
    public boolean isPalindrome(int x) {

        int reverse = 0;
        int ori = x;
        while(x>0){

            int digit = x % 10;
            reverse = reverse * 10 +digit;
            x = x /10;
            
        }
        if(ori == reverse){
            return true;
        }
        
        return false;
    }
}