public class TrafficLightSimulator {

    private TrafficLightColor currentColor;

    public TrafficLightSimulator() {
        this.currentColor = TrafficLightColor.RED;
    }

    public void changeColor() {
        switch (currentColor) {
            case RED:
                currentColor = TrafficLightColor.GREEN;
                break;
            case GREEN:
                currentColor = TrafficLightColor.YELLOW;
                break;
            case YELLOW:
                currentColor = TrafficLightColor.RED;
                break;
        }
    }

    @Override
    public String toString() {
        return "Current traffic light color: " + currentColor;
    }
}