    import java.util.Stack;
    public class BalancedParanthesis {
        public static void main(String[] args) {
            String st="{([])}";
            if(balanced(st)){
            System.out.println("balanced");
            }
            else{
                System.out.println("not balanced");
            }

        }
        public static boolean balanced(String st){

            Stack<Character> s=new Stack<>();
            char ch[]=st.toCharArray();
            for(int i=0;i<ch.length;i++){
                
                if(ch[i]=='(' || ch[i]=='{' || ch[i]=='[' ){
                    s.push(ch[i]); 
                }
                else{
                char c=s.peek();
                if(c=='(' && ch[i]==')'){
                    s.pop();
                }
                else if(c=='['&&ch[i]==']'){
                    s.pop();
                }
                else if(c=='{' && ch[i]=='}'){
                    s.pop();
                }
            }}
            if(s.empty()){
                return true;
            }
            return false;
        }
    }
