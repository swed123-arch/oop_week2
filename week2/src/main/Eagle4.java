package main;

public class Eagle4 extends Animal4 implements Flyable4 {

    @Override
    public void fly() {
        System.out.println("Eagle is flying");
    }
}