package main;

public class C12 implements A12, B12 {

    @Override
    public void show() {

        A12.super.show();
        B12.super.show();

        System.out.println("Show method from C");
    }
}