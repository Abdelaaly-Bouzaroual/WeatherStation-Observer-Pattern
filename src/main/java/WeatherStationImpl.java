import java.util.ArrayList;
import java.util.List;

public class WeatherStationImpl implements WeatherStation {
    float temperature;
    float humidity;

    List<Observer> observerList = new ArrayList<>();
    @Override
    public void subscribe(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void removeSubscriber(Observer observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifySubscribers() {
        for (Observer observer : observerList) {
            observer.update(temperature, humidity);
        }
    }

    public void setMeasurements(float temperature, float humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        notifySubscribers();
    }
}
