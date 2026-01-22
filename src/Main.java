//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FurnitureFactory factory = new FurnitureFactory();

        Chair chair = (Chair)factory.getFurniture( FurnitureType.Chair);
        chair.build();
    }
}