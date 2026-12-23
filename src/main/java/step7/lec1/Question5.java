package step7.lec1;

import java.util.Stack;

/**
 * You are given a stack of integers. Your task is to reverse the stack using recursion.
 * You may only use standard stack operations (push, pop, top/peek, isEmpty).
 * You are not allowed to use any loop constructs or additional data structures like arrays or queues.
 * Your solution must modify the input stack in-place to reverse the order of its elements.
 */
public class Question5 {
    /**
     * Reverse a stack using only recursion (no loops, no extra structures).
     * Pop every element on the way down; the call stack holds them.
     * On the way back up, put each one at the BOTTOM, so the old top ends up last.
     * TC: O(n²) · SC: O(n) recursion depth
     */
    public void reverseStack(Stack<Integer> st) {
        if (st.isEmpty()) return; // Base case: nothing left to reverse
        int top = st.pop(); // Take the top out; this call frame holds it
        reverseStack(st); // Reverse the remaining stack
        insertAtBottom(st, top); // Put the held element at the bottom of the reversed stack
    }

    /**
     * Put x at the bottom and keep the other elements in the same order.
     * Lift everything out, push x first, then put the rest back.
     */
    private void insertAtBottom(Stack<Integer> st, int x) {
        if (st.isEmpty()) { // Stack empty → x becomes the bottom
            st.push(x);
            return;
        }
        int top = st.pop(); // Lift the top element out of the way
        insertAtBottom(st, x); // Go deeper until the stack is empty
        st.push(top); // Push the lifted element back on top
    }
}
