package Oops;
class Person {
    String name;
    int age;

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;

    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo);
    }
}

class Teacher extends Person {
    String subject;

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject: " + subject);
    }
}

class StudTeacherHierarchical {
    public static void main(String[] args) {

        Student s = new Student();
        s.name = "Nandhana";
        s.age = 20;
        s.rollNo = 101;

        Teacher t = new Teacher();
        t.name = "Priya";
        t.age = 35;
        t.subject = "Java";

        System.out.println("Student Details:");
        s.displayStudent();

        System.out.println("\nTeacher Details:");
        t.displayTeacher();
    }
}
