package oop;

import java.util.Objects;

class CloneExampleAddress implements Cloneable {
    String city;
    CloneExampleAddress(String city) { this.city = city; }

    public Object clone() throws CloneNotSupportedException { return super.clone(); }

    @Override
    public String toString() {
        return city;
    }
}

class CloneExampleStudent implements Cloneable {
    int id;
    String name;
    CloneExampleAddress address;

    CloneExampleStudent(int id, String name, CloneExampleAddress address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        CloneExampleStudent clone = (CloneExampleStudent) super.clone();
        clone.address = (CloneExampleAddress) this.address.clone();
        return clone;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other)
            return true;
        if (other == null || getClass() != other.getClass())
            return false;
        CloneExampleStudent that = (CloneExampleStudent) other;
        return  this.id == that.id && this.name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, address);
    }

    @Override
    public String toString() {
        return "[id=" + id + ", name=" + name + ", address=" + address + "]";
    }

    public CloneExampleAddress getAddress() {
        return address;
    }
}

class ObjectCloning {
    public static void main(String[] args) {
        try {
            CloneExampleAddress addr = new CloneExampleAddress("Delhi");
            CloneExampleStudent s1 = new CloneExampleStudent(1, "kashyap", addr);
            CloneExampleStudent s2 = (CloneExampleStudent) s1.clone();

            System.out.println(s1.toString());
            System.out.println(s2.toString());
            System.out.println(s1 == s2);
            System.out.println(s1.getAddress() == s2.getAddress());
            System.out.println(s1.equals(s2));
        } catch (Exception ex) {
            System.out.println("Exception: " + ex.getMessage());
        }
    }
}