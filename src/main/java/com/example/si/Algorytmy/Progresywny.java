package com.example.si.Algorytmy;

import com.example.si.Interface.IProgressive;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Progresywny implements IProgressive {


    private List<String> knowledgeBase;
    private Set<String> factSet;

    public Progresywny() {
        knowledgeBase = new ArrayList<>();
        factSet = new HashSet<>();
    }


    @Override
    public boolean loadKnowledgeBaseSet(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                knowledgeBase.add(line.trim());
            }
        } catch (IOException e) {
            System.err.println("Błąd we wczytywaniu reguł z pliku :( " + e.getMessage());
            return false;
        }
        return true;
    }

    @Override
    public boolean loadFactSet(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] tab = line.split(",");
                for (String fact : tab) {
                    factSet.add(fact.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Błąd we wczytywaniu faktów z pliku :( " + e.getMessage());
            return false;
        }
        return true;
    }


    @Override
    public void eraseFactSet() {
        factSet.clear();
    }


    @Override
    public void eraseKnowledgeBase() {
        knowledgeBase.clear();
    }

    @Override
    public List<String> returnCurrentFactSet() {
        return new ArrayList<>(factSet);
    }


    public List<String> execute() {
        int choice = 1;

        if (choice == 1) {
            int maxIterations = 100;
            int currentIteration = 0;
            while (currentIteration < maxIterations) {

                List<String> applicableRules = knowledgeBase.stream()
                        .filter(rule -> {
                            String[] ruleParts = rule.split("<-");
                            if (ruleParts.length == 2) {
                                String[] conditions = ruleParts[1].split(",");
                                return Arrays.stream(conditions)
                                        .map(String::trim)
                                        .allMatch(factSet::contains);
                            }
                            return false;
                        })
                        .collect(Collectors.toList());

                for (String rule : applicableRules) {
                    String[] ruleParts = rule.split("<-");
                    String derivedFact = ruleParts[0].trim();

                    if (factSet.add(derivedFact)) {
                        System.out.println("Przetwarzana metoda: " + rule);
                        System.out.println("Dodano nowy fakt: " + derivedFact);

                        knowledgeBase.remove(rule);
                    }
                }

                if (applicableRules.isEmpty()) {
                    System.out.println("Nie można znaleźć więcej pasujących reguł.");
                    break;
                }

                currentIteration++;
            }
        }

        return new ArrayList<>(factSet);
    }


    public List<String> getKnowledgeBase() {
        return knowledgeBase;
    }
    public Set<String> getFactSet() {
        return factSet;
    }

}
