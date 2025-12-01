enum Operation {
    ADD {
        public int apply(int a, int b) { return a + b; }
    },
    SUB {
        public int apply(int a, int b) { return a - b; }
    },
    MUL {
        public int apply(int a, int b) { return a * b; }
    },
    DIV {
        public int apply(int a, int b) { return a / b; }
    };

    public abstract int apply(int a, int b);
}

public class OperationExample {
    public static void main(String[] args) {
        int a = 20, b = 5;

        for (Operation op : Operation.values()) {
            System.out.println(op.name() + " = " + op.apply(a, b));
        }
    }
}
