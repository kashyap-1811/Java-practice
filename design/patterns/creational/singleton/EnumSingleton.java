package design.patterns.creational.singleton;

public enum EnumSingleton {
    INSTANCE;

    EnumSingleton() {
        System.out.println("Instance created");
    }

    /*
        other methods
     */
}
