class Solution {
    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        char[] a = s.toCharArray();


        for(int i = 0 ; i <a.length;i++){

           char current = a[i];

            if(current == '(' || current == '{' || current == '['){
                stack.push(current);

            }

            else {

                if(stack.isEmpty()){
                    return false;
                }

                char top =  stack.pop();

                                if (current == ')' && top != '(' ||
                    current == '}' && top != '{' ||
                    current == ']' && top != '[') {

                    return false;
                }


            }

        }


        
        return stack.isEmpty();
    }
}