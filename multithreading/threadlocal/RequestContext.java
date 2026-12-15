package multithreading.threadlocal;

import java.time.LocalDateTime;

public class RequestContext {
    private static final ThreadLocal<RequestDetails> context =
            new ThreadLocal<>();

    public static void set(String requestId, String userId) {
        context.set(new RequestDetails(
                requestId,
                userId,
                LocalDateTime.now()
        ));
    }

    public static RequestDetails get() {
        return context.get();
    }

    public static void clear() {
        context.remove();
    }

    public record RequestDetails(
            String requestId,
            String userId,
            LocalDateTime timestamp
    ) {
    }
}
