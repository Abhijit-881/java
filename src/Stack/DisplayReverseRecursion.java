package Stack;

import java.util.Stack;

public class DisplayReverseRecursion {
    public static void displayReverseRec(Stack<Integer> st ){
       if(st.isEmpty()) return;
        int x = st.pop();
        System.out.println(x + " ");
        displayReverseRec(st);
        st.push(x);


    }
    public static void displayRec(Stack<Integer> st ){
        if(st.isEmpty()) return;
        int x = st.pop();
        displayRec(st);
        System.out.println(x + " ");
        st.push(x);


    }

    public static void main(String[] args) {
        Stack <Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(6);
        displayRec(st);
    }

}
