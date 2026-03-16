package main;

import java.util.*;

public class ChampionshipStatistics {

    public static double averagePoints(List<Driver> drivers) {

        int total=0;

        for(Driver d:drivers)
            total+=d.getPoints();

        return (double)total/drivers.size();
    }

    public static String mostSuccessfulCountry(List<Driver> drivers){

        Map<String,Integer> map=new HashMap<>();

        for(Driver d:drivers){

            map.put(d.getCountry(),
                    map.getOrDefault(d.getCountry(),0)+d.getPoints());
        }

        return Collections.max(map.entrySet(),
                Map.Entry.comparingByValue()).getKey();
    }
}