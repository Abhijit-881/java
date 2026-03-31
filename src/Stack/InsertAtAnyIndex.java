package Stack;

import java.util.Stack;

public class InsertAtAnyIndex {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(6);
        int idx= 0;
        int x = 7;
        Stack<Integer> rt = new Stack<>();
        while(st.size()>idx){
            rt.push(st.pop());


        }
        st.push(x);
        while(!rt.isEmpty()){
            st.push(rt.pop());
        }
        System.out.println(st);
    }
}
