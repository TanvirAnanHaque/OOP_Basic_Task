public class person {
    private String name;
    private int age;
    
    public person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public static void main(String[] args) {
        person person1 = new person("John", 25);
        person person2 = new person("Alice", 30);
        
        System.out.println("Person 1: " + person1.name + ", " + person1.age + " years old");
        System.out.println("Person 2: " + person2.name + ", " + person2.age + " years old");
    }
}