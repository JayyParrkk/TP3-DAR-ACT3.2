package serverclientPackage;

import java.io.Serializable;

public class operation implements Serializable {
    private int a;
    private int b;
    private char op;

    public operation(int a, int b, char op) {
        this.a = a;
        this.b = b;
        this.op = op;
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

    public char getOperateur() {
        return op;
    }


}