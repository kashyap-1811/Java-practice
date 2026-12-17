package design.patterns.structural.flyweight;

public class Emoji {
    private String emojiName;

    public Emoji(String emojiName) {
        this.emojiName = emojiName;
        System.out.println("Loading emoji..." + emojiName); // costly part
    }

    public String getEmojiName() {
        return emojiName;
    }
}
