// Demonstrate inheritance and method overriding.
public class InheritanceDemo {
    static class Animal {
        void speak() { System.out.println("Animal sound"); }
    }
    static class Dog extends Animal {
        @Override
        void speak() { System.out.println("Dog barks"); }
    }
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.speak();
    }
}
