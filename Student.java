class Student {
    String name;
    int age;
    String course;
    Student() {
        name = "Unknown";
        age = 0;
        course = "Not Assigned";
    }
    Student(String n) {
        name = n;
        age = 18; // default age
        course = "Not Assigned";
    }
    Student(String n, int a) {
        name = n;
        age = a;
        course = "Computer Science";
    }
    Student(String n, int a, String c) {
        name = n;
        age = a;
        course = c;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age + ", Course: " + course);
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Pramod");
        Student s3 = new Student("Anji", 22);
        Student s4 = new Student("Kushal", 20, "Master of Computer Applications");
        System.out.println("=== Student Details ===");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}