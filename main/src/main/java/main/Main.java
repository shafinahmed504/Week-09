package main;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        GravelCar gravel = new GravelCar("Toyota", "GR Yaris", 380, 100);
        AsphaltCar asphalt = new AsphaltCar("Hyundai", "i20", 380, 150);

        Driver ogier = new Driver("Sébastien Ogier", "France", gravel);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravel);
        Driver tanak = new Driver("Ott Tänak", "Estonia", asphalt);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphalt);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyväskylä");

        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(rovanpera, 3, 15);
        race1.recordResult(neuville, 4, 12);

        manager.addRace(race1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco");

        race2.recordResult(rovanpera, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);

        manager.addRace(race2);

        List<Driver> drivers = manager.getDrivers();

        drivers.sort((a, b) -> b.getPoints() - a.getPoints());

        for (int i = 0; i < drivers.size(); i++) {
            System.out.println((i + 1) + ". " + drivers.get(i));
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        System.out.println(manager.getLeader().getName() +
                " with " + manager.getLeader().getPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + drivers.size());
        System.out.println("Total Races: " + manager.getRaces().size());

        System.out.printf("Average Points Per Driver: %.2f\n",
                ChampionshipStatistics.averagePoints(drivers));

        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry(drivers));

        System.out.println("Total Championship Points: " +
                manager.getTotalPoints());

        System.out.println("\n===== RACE RESULTS =====");

        for (RallyRaceResult race : manager.getRaces()) {
            for (String line : race.getResults()) {
                System.out.println(line);
            }
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: " +
                gravel.calculatePerformance());

        System.out.println("Asphalt Car Performance: " +
                asphalt.calculatePerformance());
    }
}