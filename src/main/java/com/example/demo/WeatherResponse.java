package com.example.demo;
// This tells Java to ignore the 50 other pieces of data we don't care about
public class WeatherResponse {
    public Main main;
    public String name;

    public static class Main {
        public double temp;
        public int humidity;
    }
}