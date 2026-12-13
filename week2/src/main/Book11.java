package main;

public class Book11 implements Readable11, Writeable11 {

    @Override
    public void read() {
        System.out.println("Reading a book");
    }

    @Override
    public void write() {
        System.out.println("Writing in a book");
    }
}