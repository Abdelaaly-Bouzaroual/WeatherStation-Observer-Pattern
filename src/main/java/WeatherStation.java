
public interface WeatherStation {
    void subscribe(Observer observer);
    void removeSubscriber(Observer observer);
    void notifySubscribers();
}
