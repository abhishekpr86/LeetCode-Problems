class Solution {
    public int romanToInt(String s) {
        HashMap<Character,Integer> map =  new HashMap<>();
		map.put('I', 1);
		map.put('V', 5);
		map.put('X', 10);
		map.put('L', 50);
		map.put('C', 100);
		map.put('D', 500);
		map.put('M', 1000);


        int total = 0 ;
        for(int i = 0 ; i<s.length();i++){
            char current = s.charAt(i);

            int curval = map.get(current);
            if(i  < s.length()-1){
                int nextval = map.get(s.charAt(i+1));

                if(curval<nextval){
                    total = total -curval;
                }else{
                    total = total + curval;
                }
            }else{
                total = total  + curval;
            }

        }

        return total;
        
    }
}