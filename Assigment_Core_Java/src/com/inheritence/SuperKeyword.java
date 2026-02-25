
package com.inheritence;

class Parent {

    Parent() {
        System.out.println("Parent Constructor");
    }

    void show() {
        System.out.println("Parent Method");
    }
}

class Child extends Parent {

    Child() {
        super();  
        System.out.println("Child Constructor");
    }

    void display() {
        super.show(); 
        System.out.println("Child Method");
    }
}

public class SuperKeyword {

	public static void main(String[] args) {

        Child c = new Child();
        c.display();
    }

}
