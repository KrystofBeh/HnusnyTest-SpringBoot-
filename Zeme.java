package org.example.springtest;

public class Zeme {
    private String country;
    private int year;
    private int pop;
    private String continent;
    private double lifeExp;
    private double gdpPercap;


    public Zeme(String country, int year, int pop, String continent, double lifeExp, double gdpPercap) {
        this.country = country;
        this.year = year;
        this.pop = pop;
        this.continent = continent;
        this.lifeExp = lifeExp;
        this.gdpPercap = gdpPercap;
    }

    public Zeme(){}

    public void setCountry(String country) {
        this.country = country;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPop(int pop) {
        this.pop = pop;
    }

    public void setContinent(String continent) {
        this.continent = continent;
    }

    public void setLifeExp(double lifeExp) {
        this.lifeExp = lifeExp;
    }

    public void setGdpPercap(double gdpPercap) {
        this.gdpPercap = gdpPercap;
    }

    public String getCountry() {
        return country;
    }

    public int getYear() {
        return year;
    }

    public int getPop() {
        return pop;
    }

    public String getContinent() {
        return continent;
    }

    public double getLifeExp() {
        return lifeExp;
    }

    public double getGdpPercap() {
        return gdpPercap;
    }

    @Override
    public String toString() {
        return this.country;
    }
}
