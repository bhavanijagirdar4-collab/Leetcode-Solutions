class Solution {
    public String replaceDigits(String s) {
        String res="";
        int n = s.length();
        for(int i=0;i<n;i+=2){
            if(i+1<n){
            CharSequence seq = s.subSequence(i,i+2);
            char a = seq.charAt(0);
            char b = seq.charAt(1);
            int num = b-'0';
            b = (char)(a+num);
            res+=a;
            res+=b;
            }else{
                res+=s.charAt(i);
            }
        }

        return res;

    }
}