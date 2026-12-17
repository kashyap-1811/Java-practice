package design.patterns.structural.flyweight;

public class Main {
    public static void main(String[] args) {
        String[] messages = {"laugh", "heart", "laugh", "laugh", "heart"};

        for (String m : messages) {
            Emoji e = EmojiStore.get(m);
            System.out.println("Sent: " + e.getEmojiName());
        }

        System.out.println("Same object? " + (EmojiStore.get("laugh") == EmojiStore.get("laugh")));
    }
}
