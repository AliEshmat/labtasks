public class Task2 {
    enum TrafficLight {
        RED,
        YELLOW,
        GREEN
    }

    static class TrafficLightSimulator {

        private TrafficLight currentLight;

        public TrafficLightSimulator(TrafficLight initialLight) {
            this.currentLight = initialLight;
        }

        public void changeColor() {
            switch (currentLight) {
                case RED:
                    currentLight = TrafficLight.GREEN;
                    break;
                case GREEN:
                    currentLight = TrafficLight.YELLOW;
                    break;
                case YELLOW:
                    currentLight = TrafficLight.RED;
                    break;
            }
        }

        @Override
        public String toString() {
            return "Traffic light is " + currentLight;
        }
    }

    public static void main(String[] args) {

        TrafficLightSimulator simulator =
                new TrafficLightSimulator(TrafficLight.RED);

        for (int i = 0; i < 10; i++) {
            System.out.println(simulator);
            simulator.changeColor();
        }
    }
}
