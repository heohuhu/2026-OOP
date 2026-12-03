package Boundary;

public class Main {
    public static void main(String[] args) {

        UiController controller = new DemoController();

        userinterface ui = new userinterface(controller);

        ui.showMenu();
    }
}