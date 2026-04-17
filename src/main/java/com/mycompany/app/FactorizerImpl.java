package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class FactorizerImpl implements Factorizer {
    
    private static FactorizerImpl instance = null;

    private static final Map<String, Long> WORD_TO_NUMBER = Map.ofEntries(
        Map.entry("null", 0L),
        Map.entry("eins", 1L),
        Map.entry("zwei", 2L),
        Map.entry("drei", 3L),
        Map.entry("vier", 4L),
        Map.entry("fünf", 5L),
        Map.entry("sechs", 6L),
        Map.entry("sieben", 7L),
        Map.entry("acht", 8L),
        Map.entry("neun", 9L),
        Map.entry("zehn", 10L)
    );

    private FactorizerImpl() {
    }

    public static FactorizerImpl getInstance() {
        if(instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    @Override
    public void run(String[] args) {
        Stream.of(args)
            .forEach(arg -> {
                Long n = parseNumber(arg);
                if (n != null) {
                    List<Long> factors = factorize(n);
                    boolean isPrime = factors.size() == 1 && factors.get(0).equals(n);
                    String primeLabel = isPrime ? " (isPrime)" : "";
                    System.out.println(
                        String.format(" - n=%s -> %s%s", arg, factors, primeLabel));
                } else {
                    System.out.println("Invalid number: " + arg);
                }
            });
    }

    @Override
    public List<Long> factorize(Long n) {
        if (n < 0) {
            throw new IllegalArgumentException("illegal negative parameter: n");
        }
        List<Long> factors = new ArrayList<>();
        for (long i = 2; i <= n; i++) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }
        return factors;
    }
    
    private Long parseNumber(String input) {
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            return WORD_TO_NUMBER.get(input.toLowerCase());
        }
    }
}
