package org.example;

public class DualGenericObject <T, U>{
    T obj1;
    U obj2;

    public DualGenericObject(T obj1, U obj2){
        this.obj1 = obj1;
        this.obj2 = obj2;
    }
    public void display(){
        System.out.println("obj1: " + obj1);
        System.out.println("obj2: " + obj2);
    }

    public static void main(String[] args) {
        DualGenericObject<String, Integer> dualObj = new DualGenericObject<String, Integer>("Hasan", 40);
        dualObj.display();
    }


}
