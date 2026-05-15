package org.example.springtest;

public class SumZeme {
    private String continent;
    private int year;
    private int countryCount;
    private int totalPopulation;
    private double averageLifeExp;
    private double averageGdpPercap;
    private String highestLifeExpCountry;
    private String lowestLifeExpCountry;



    public SumZeme(){}



    public void setContinent(String continent) {
        this.continent = continent;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setCountryCount(int countryCount) {
        this.countryCount = countryCount;
    }

    public void setTotalPopulation(int totalPopulation) {
        this.totalPopulation = totalPopulation;
    }

    public void setAverageLifeExp(double averageLifeExp) {
        this.averageLifeExp = averageLifeExp;
    }

    public void setAverageGdpPercap(double averageGdpPercap) {
        this.averageGdpPercap = averageGdpPercap;
    }

    public void setHighestLifeExpCountry(String highestLifeExpCountry) {
        this.highestLifeExpCountry = highestLifeExpCountry;
    }

    public void setLowestLifeExpCountry(String lowestLifeExpCountry) {
        this.lowestLifeExpCountry = lowestLifeExpCountry;
    }

    public String getContinent() {
        return continent;
    }

    public int getYear() {
        return year;
    }

    public int getCountryCount() {
        return countryCount;
    }

    public int getTotalPopulation() {
        return totalPopulation;
    }

    public double getAverageLifeExp() {
        return averageLifeExp;
    }

    public double getAverageGdpPercap() {
        return averageGdpPercap;
    }

    public String getHighestLifeExpCountry() {
        return highestLifeExpCountry;
    }

    public String getLowestLifeExpCountry() {
        return lowestLifeExpCountry;
    }
}
