package design.patterns.creational.builder;

public class Pizza {
    private final int size;
    private final boolean cheese;
    private final boolean panner;
    private final boolean olive;

    private Pizza(Builder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.panner = builder.panner;
        this.olive = builder.olive;
    }

    public String toString() {
        return size + " pizza | cheese: " + cheese + " | paneer: " + panner + " | olives: " + olive;
    }

    public static class Builder {
        private final int size;
        private boolean cheese;
        private boolean panner;
        private boolean olive;

        public Builder(int size) {
            this.size = size;
        }

        public Builder cheese() {
            this.cheese = true;
            return this;
        }

        public Builder panner() {
            this.panner = true;
            return this;
        }

        public Builder olive() {
            this.olive = true;
            return this;
        }

        public Pizza build() {
            return new Pizza(this);
        }
    }
}
