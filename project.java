package codingal.SecondSetOfClasses.classEight;

class overload {
    int number;
    String word;
    boolean filler;

    overload() {}

    overload(int number) {
        this.number = number;
    }
    
    overload(int number, String word, boolean filler) {
        this.number = number;
        this.word = word;
        this.filler = filler;
    }

    void displaydetails() {
        System.out.println(this.number + " | " + this.word + " | " + this.filler);
    }
}

class Parent {
    void sayHello() {
        System.out.println("parent");
    }
}

class Child extends Parent {
    @Override
    void sayHello() {
        System.out.println("child");
    }
}

public class project {
    public static void main(String[] args) {
        Child obj = new Child();

        overload obj1 = new overload();
        overload obj2 = new overload(7);
        overload obj3 = new overload(10, "word", true);

        obj.sayHello();

        obj1.displaydetails();
        obj2.displaydetails();
        obj3.displaydetails();
    }
}