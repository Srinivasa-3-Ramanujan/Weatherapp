package com.weather.weatherapp;

public class WeatherStation {

    private String stationName;
    private String location;
    private double temperature;
    private double humidity;
    private double pressure;
    private double windSpeed;
    private double rainfall;
    private double airQualityIndex;

    public WeatherStation(WeatherRequest request) {
        this.stationName = request.getStationName();
        this.location = request.getLocation();
        this.temperature = request.getTemperature();
        this.humidity = request.getHumidity();
        this.pressure = request.getPressure();
        this.windSpeed = request.getWindSpeed();
        this.rainfall = request.getRainfall();
        this.airQualityIndex = request.getAirQualityIndex();
    }

    public double calculateHeatIndex() {
        return temperature + (0.1 * humidity);
    }

    public double calculateStormRisk() {
        return windSpeed * 0.5 + rainfall * 0.3;
    }

    public String generateFullReport() {

        StringBuilder report = new StringBuilder();

        report.append("Station: ").append(stationName).append("\n");
        report.append("Location: ").append(location).append("\n");
        report.append("Heat Index: ").append(calculateHeatIndex()).append("\n");
        report.append("Storm Risk Score: ").append(calculateStormRisk()).append("\n");

        if (calculateHeatIndex() > 50)
            report.append("🔴 Extreme Heat Alert\n");
        else if (calculateHeatIndex() > 40)
            report.append("🟠 Heat Warning\n");
        else
            report.append("🟢 Normal Temperature\n");

        if (calculateStormRisk() > 70)
            report.append("🔴 Severe Storm Risk\n");
        else if (calculateStormRisk() > 40)
            report.append("🟡 Moderate Storm Risk\n");
        else
            report.append("🟢 No Storm Risk\n");

        if (airQualityIndex > 200)
            report.append("🔴 Hazardous Air Quality\n");
        else if (airQualityIndex > 100)
            report.append("🟠 Poor Air Quality\n");
        else
            report.append("🟢 Good Air Quality\n");
        if (pressure < 980)
            report.append("🔴 Low Pressure System Detected\n");
        else if (pressure < 1000)
             report.append("🟡 Mild Pressure Drop\n");
        else
            report.append("🟢 Normal Atmospheric Pressure\n");


        return report.toString();
    }
}
