class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isLetter(ch)){
                sb.append(ch);

                if(i+1<s.length() && Character.isDigit(s.charAt(i+1))){
                    sb.append((char)(ch+(s.charAt(i+1)-'0')));
                    i++;
                }
            }
        }

        return sb.toString();
    }
}