public class Parent {
        String name = " Parent Class";
        }

class Child extends Parent {
    String name = "Child Class";
    void display (){
        System.out.println("First name :" + name );
        System.out.println("Second Name : " + super.name);

    }

    public static void main(String[] args) {
        Child s = new Child();
        s.display();
    }

}



