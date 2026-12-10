public class StringComp {class Solution {
    public int compress(char[] chars) {
        int count=1;
        String con="";
        for(int i=1;i<chars.length;i++){
            if(i<chars.length && chars[i]==chars[i-1]){
                count++;
            }
            else {
                if(count>1){
                    con=con+chars[i-1]+count;
                }
                else{
                    con=con+chars[i-1];
                }
            }
        }


        return count;

    }
}
}
