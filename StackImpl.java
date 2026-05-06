public class StackImpl {
    private String[] data;
    private int top;

    public StackImpl(int capacity) {
        data = new String[capacity];
        top = -1;
    }

    public void push(String value) {
        data[++top] = value;
    }

    public String pop() {
        if (isEmpty()) return null;
        return data[top--];
    }

    public String peek() {
        if (isEmpty()) return null;
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
