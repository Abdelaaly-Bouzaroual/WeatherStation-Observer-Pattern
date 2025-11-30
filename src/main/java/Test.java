public class Test {
    public static void main(String[] args) {
        WeatherStationImpl weatherStationImpl = new WeatherStationImpl();
        Observer phoneDisplay = new PhoneDisplay();
        Observer computer = new ComputerDisplay();
        weatherStationImpl.subscribe(phoneDisplay);
        weatherStationImpl.subscribe(computer);
        System.out.println("*******************");
        weatherStationImpl.setMeasurements(555555F, 55F);
        System.out.println("*******************");
        weatherStationImpl.setMeasurements(33F, 100000F);
    }
}
