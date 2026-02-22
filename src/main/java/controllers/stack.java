// slot management
package controllers;

public class stack {
    String[][] array;  
    int maxsize;    
    int top;

    public stack(int size) {
        array = new String[size][];  
        top = -1;    
        maxsize = size;
    }

    public boolean isFull(){
        return top + 1 == maxsize;
    }


    public void push(String[] item){
        if (isFull()) {
            System.out.println("Stack is full");
        }
        else {
            array[++top] = item;  
            System.out.println(array[top][0]);
        }
    }

    public boolean isEmpty() {
        return top == -1;
    }


    public void pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            top--;
        }
    }

    public String[][] getStack(){
        return array;
    }
}
