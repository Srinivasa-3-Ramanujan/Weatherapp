package com.weather.weatherapp;

public class WeatherRequest {

    private String stationName;
    private String location;
    private double temperature;
    private double humidity;
    private double pressure;
    private double windSpeed;
    private double rainfall;
    private double airQualityIndex;

    public WeatherRequest() {}

    public String getStationName() { return stationName; }
    public void setStationName(String stationName) { this.stationName = stationName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public double getPressure() { return pressure; }
    public void setPressure(double pressure) { this.pressure = pressure; }

    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }

    public double getRainfall() { return rainfall; }
    public void setRainfall(double rainfall) { this.rainfall = rainfall; }

    public double getAirQualityIndex() { return airQualityIndex; }
    public void setAirQualityIndex(double airQualityIndex) { this.airQualityIndex = airQualityIndex; }
}
