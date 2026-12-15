package exceptions;

class ExceptionChaining {
    public static void main(String[] args) {
        try {
            divide();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void divide() throws Exception {
        try {
            int num = 10 / 0;  // Low-level exception
        } catch (ArithmeticException e) {
            throw new Exception("Error occurred while dividing", e); // Chaining
        }
    }
}

class InvalidDataException extends Exception {
    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}

class CustomExceptionChainingExample {
    public static void process() throws InvalidDataException {
        try {
            String s = null;
            s.length(); // NullPointerException
        } catch (NullPointerException e) {
            throw new InvalidDataException("Data processing failed", e);
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (InvalidDataException e) {
            e.printStackTrace();
        }
    }
}
