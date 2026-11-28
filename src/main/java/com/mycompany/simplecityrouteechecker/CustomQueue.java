/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.simplecityrouteechecker;

/**
 *
 * @author sival
 */



public class CustomQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int count;

    public CustomQueue(int size) {
        queue = new int[size];
        front = 0;
        rear = 0;
        count = 0;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == queue.length;
    }

    public void enqueue(int value) {

        if (isFull()) {
            return;
        }

        queue[rear] = value;
        rear = (rear + 1) % queue.length;
        count++;
    }

    public int dequeue() {

        if (isEmpty()) {
            return -1;
        }

        int value = queue[front];

        front = (front + 1) % queue.length;
        count--;

        return value;
    }
}
