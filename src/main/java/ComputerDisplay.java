public class ComputerDisplay implements Observer {
    float temperature;
    float humidity;

    @Override
    public void update(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        display();
    }

    public void display() {
        System.out.println("Temperature: " + temperature+1000000);
        System.out.println("Humidity: " + humidity+100000);
    }
}
