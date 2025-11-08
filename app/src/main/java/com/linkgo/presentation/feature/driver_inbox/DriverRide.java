package com.linkgo.presentation.feature.driver_inbox;

public class DriverRide {
    private final String title;
    private final String route;
    private final String time;
    private final String status;

    public DriverRide(String title, String route, String time, String status) {
        this.title = title;
        this.route = route;
        this.time = time;
        this.status = status;
    }

    public String getTitle() { return title; }
    public String getRoute() { return route; }
    public String getTime()  { return time; }
    public String getStatus(){ return status; }
}
