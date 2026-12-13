class Solution {
    public String replaceDigits(String s) {
        char ch[]=s.toCharArray();
        String k="";
        for(int i=1;i<ch.length;i+=2){
            ch[i]=(char)((int)ch[i-1]+(ch[i]-'0'));
            k+=ch[i-1];
            k+=ch[i];
        }
        if(ch.length%2!=0) k+=ch[ch.length-1];
        return k;
    }
}