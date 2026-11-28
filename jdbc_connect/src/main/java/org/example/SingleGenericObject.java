package org.example;

public class SingleGenericObject<T> {
    T obj;
    SingleGenericObject(T obj) {
        this.obj = obj;
    }

    public T getObj() {
        return this.obj;
    }

    public static void main(String[] args) {
        SingleGenericObject <Integer> iObj = new SingleGenericObject<Integer>(10);
        System.out.println("Genric Ineter Object with Same Class: " + iObj.getObj());

        SingleGenericObject <String> strObj = new SingleGenericObject<String>("Hello");
        System.out.println("Genric String with Same Class: " + strObj.getObj());

    }

}
