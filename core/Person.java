package core;

class Person {
    String name;
    Integer[] marks;

    public Person(String name, Integer[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public Person(Person person) {
        this.name = person.name;
        this.marks = person.marks;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer[] getMarks() {
        return marks;
    }

    public void setMarks(Integer[] marks) {
        this.marks = marks;
    }
}