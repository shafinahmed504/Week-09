package main;

import java.util.*;

public class ChampionshipManager {

    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    private ChampionshipManager(){}

    public static ChampionshipManager getInstance() {

        if(instance == null)
            instance = new ChampionshipManager();

        return instance;
    }

    public void registerDriver(Driver d) {
        drivers.add(d);
    }

    public void addRace(RallyRaceResult race) {
        races.add(race);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }

    public Driver getLeader() {

        return drivers.stream()
                .max(Comparator.comparingInt(Driver::getPoints))
                .orElse(null);
    }

    public int getTotalPoints() {

        int total=0;

        for(Driver d:drivers)
            total+=d.getPoints();

        return total;
    }
}