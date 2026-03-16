package main;

import java.util.*;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private String location;
    private Map<Integer,String> results = new HashMap<>();

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
    }

    public void recordResult(Driver driver, int position, int points) {
        driver.addPoints(points);
        results.put(position, driver.getName() + " - " + points + " points");
    }

    public List<String> getResults() {

        List<String> list = new ArrayList<>();

        list.add("Race: " + raceName + " (" + location + ")");

        for(int i=1;i<=results.size();i++)
            list.add(" Position " + i + ": " + results.get(i));

        return list;
    }
}