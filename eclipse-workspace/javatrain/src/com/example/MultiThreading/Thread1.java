package com.example.MultiThreading;

public class Thread1 extends Thread {
    Table t;

    public Thread1(Table t) {
        this.t = t;
    }

    public void run() {
        Table.printTable(2);
    }
}