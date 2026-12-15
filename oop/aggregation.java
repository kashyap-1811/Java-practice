package oop;

class Department {
    String name;

    Department(String name) {
        this.name = name;
    }
}

class Teacher2 {
    String name;
    Department department; // Aggregation

    Teacher2(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    void showInfo() {
        System.out.println(name + " belongs to " + department.name + " department.");
    }
}

class AggregationExample {
    public static void main(String[] args) {
        Department dept = new Department("Computer Science");
        Teacher2 t1 = new Teacher2("Neha", dept);
        Teacher2 t2 = new Teacher2("Ravi", dept);

        t1.showInfo();
        t2.showInfo();
    }
}
