package oop;

class Teacher {
    String name;
    Teacher(String name) { this.name = name; }
}

class Student {
    String name;
    Student(String name) { this.name = name; }

    void studyWith(Teacher t) {
        System.out.println(name + " studies with " + t.name);
    }
}

class AssociationExample {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Mr. Sharma");
        Student student = new Student("Aman");
        student.studyWith(teacher);
    }
}
