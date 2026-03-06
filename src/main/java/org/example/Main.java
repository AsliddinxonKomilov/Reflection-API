package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class Main {
    public static void main(String[] args) throws Exception {
        Class<MyClass> aClass = (Class<MyClass>) Class.forName("org.example.MyClass");
        Constructor<MyClass> constructors = aClass.getDeclaredConstructor();
        constructors.setAccessible(true);
        MyClass myClass = constructors.newInstance();
        System.out.println(myClass.hi());


        
    }
}