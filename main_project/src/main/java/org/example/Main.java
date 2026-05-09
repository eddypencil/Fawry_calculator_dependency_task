package org.example;

import org.myutils.Calculator;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println(cal.add(2,3));
    }
}
