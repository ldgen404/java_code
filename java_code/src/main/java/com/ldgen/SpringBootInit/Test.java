package com.ldgen.SpringBootInit;


import java.io.IOException;

public class Test  {

    public static void main(String[] args) throws IOException {
        ClassLoader classLoader  = String.class.getClassLoader();
        System.out.println(classLoader );


        System.in.read();
    }


}
