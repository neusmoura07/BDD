package main.java.cucumber;

import java.util.ArrayList;
import java.util.List;

public class InTestDatabase {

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
}
