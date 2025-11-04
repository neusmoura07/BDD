package main.java.bank.models;

import main.java.cucumber.Account;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TestDatabase {

    private Map<String, Integer> distances = new HashMap<>();
    private Map<String, FrequentFlyerMember> members = new HashMap<>();
    private static List<Account> accounts = new ArrayList<>();

    public static void createAccounts(List<Account> newAccounts) {
        accounts.addAll(newAccounts);
    }

    public static Account findAccountFor(String owner) {
        return accounts.stream()
                .filter(a -> a.getOwner().equals(owner))
                .findFirst()
                .orElse(null);
    }

    public static void clear() {
        accounts.clear();
    }

    public DistanceBuilder theDistanceBetween(String departure) {
        return new DistanceBuilder(departure);
    }

    public FrequentFlyerMember getMember(String name) {
        if (!members.containsKey(name)) {
            members.put(name, new FrequentFlyerMember(name));
        }
        return members.get(name);
    }

    public class DistanceBuilder {
        private String departure;

        public DistanceBuilder(String departure) {
            this.departure = departure;
        }

        public DestinationBuilder and(String destination) {
            return new DestinationBuilder(departure, destination);
        }
    }

    public class DestinationBuilder {
        private String departure;
        private String destination;

        public DestinationBuilder(String departure, String destination) {
            this.departure = departure;
            this.destination = destination;
        }

        public void is(int distance) {
            String key = departure + "-" + destination;
            distances.put(key, distance);
        }
    }
}