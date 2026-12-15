package collections.enums;

enum Status {
    SUCCESS(200),
    ERROR(500),
    NOT_FOUND(404);

    private final int code;

    Status(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

class StatusDemo {
    public static void main(String[] args) {
        System.out.println(Status.SUCCESS.getCode());

        for (Status status : Status.values()) {
            System.out.println(status + " - Index: " + status.ordinal());
        }
    }
}

