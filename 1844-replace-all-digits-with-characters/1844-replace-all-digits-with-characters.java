class Solution {

    public char shift(char ch,int n){
        return (char)(ch+n);
    }
     
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                ch=shift(s.charAt(i-1),ch-'0');
                sb.append(ch);
            }else{
                sb.append(ch);
            }

        }

        return sb.toString();
    }
}