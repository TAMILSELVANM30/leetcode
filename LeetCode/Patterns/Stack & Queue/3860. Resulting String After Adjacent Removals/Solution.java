class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        Stack<Integer> st= new Stack<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            int hasky=s.charAt(i)-'a';
              if(st.isEmpty()){
                st.push(hasky);
            }
           else if(!st.isEmpty()){
                 if(st.peek()+1==hasky||
                    st.peek()-1==hasky||
                    st.peek()==25 && hasky==0 ||
                    st.peek()==0 && hasky==25) st.pop();
                    else st.push(hasky);
            }
         
        }
        for(int i:st){
            char adj= (char) (i+'a');
            sb.append(adj);
        }
        return sb.toString();
    }
}