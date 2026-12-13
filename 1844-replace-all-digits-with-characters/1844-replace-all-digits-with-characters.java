class Solution {
    public String replaceDigits(String s) {
        char ch[]=s.toCharArray();
        StringBuilder k=new StringBuilder();
        for(int i=1;i<ch.length;i+=2){
            ch[i]=(char)((int)ch[i-1]+(ch[i]-'0'));
            k.append(ch[i-1]);
            k.append(ch[i]);
        }
        if(ch.length%2!=0) k.append(ch[ch.length-1]);
        return String.valueOf(k);
    }
}