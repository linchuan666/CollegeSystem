package com.junjie.cycle;

public class A {
    private B b;

    public B getB(){return b;}

    public void setB(B b){this.b = b;}
    public void hello(){
        System.out.println("hello");
    }
    @Override
    public String toString() {
        return "A{" +
                "b=" + b +
                '}';
    }

}
