class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder result = new StringBuilder();

        result.append(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch=s.charAt(i);

            if(!Character.isDigit(ch)){
                result.append(ch);
            }
            else{
                result.append((char)(s.charAt(i-1)+(ch-'0')));
            }
        }

        return result.toString();
    }
}