package design.patterns.creational.abstractfactory;

public class Main {
    public static void main(String[] args) {
        ThemeFactory themeFactory = new DarkThemeFactory();

        Button button = themeFactory.createButton();
        TextBox textBox = themeFactory.createTextBox();

        button.show();
        textBox.show();
    }
}
