/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */



public class CustomStack {

    private int[] stack;
    private int top;

    public CustomStack(int size) {
        stack = new int[size];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == stack.length - 1;
    }

    public void push(int value) {

        if (isFull()) {
            return;
        }

        stack[++top] = value;
    }

    public int pop() {

        if (isEmpty()) {
            return -1;
        }

        return stack[top--];
    }
}

