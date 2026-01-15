public class Main {

    public static void main(String[] args) {

        TrafficLightSimulator simulator = new TrafficLightSimulator();

        for (int i = 0; i < 6; i++) {
            System.out.println(simulator.toString());
            simulator.changeColor();
        }
    }
}