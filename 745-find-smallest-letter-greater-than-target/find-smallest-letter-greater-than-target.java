class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int n=letters.length;
        char ch=letters[n-1];
        boolean flag=false;
        for(int i=n-1;i>=0;i--){
            if(target<letters[i] && ch>=letters[i]){
                ch=letters[i];
                flag=true;
            }
        }
        return (flag==false)?letters[0]:ch;
    }
}