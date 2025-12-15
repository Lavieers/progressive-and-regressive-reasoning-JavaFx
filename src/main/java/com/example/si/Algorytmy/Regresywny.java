package com.example.si.Algorytmy;

import com.example.si.Interface.IRegressive;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Regresywny implements IRegressive {

    private List<String> rules;

    private Set<String> facts;

    public Regresywny() {
        rules = new ArrayList<>();
        facts = new HashSet<>();
    }


    private boolean loadFileToList(String filename, List<String> list) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                list.add(line.trim());
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean loadKnowledgeBaseSet(String kbFile) {
        return loadFileToList(kbFile, rules);
    }

    @Override
    public boolean loadFactSet(String factFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(factFile))) {
            String line = br.readLine();
            if (line != null) {
                String[] factArray = line.split(",");
                for (String fact : factArray) {
                    facts.add(fact.trim());
                }
            }
            return true;
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void eraseFactSet() {
        facts.clear();
    }


    @Override
    public void eraseKnowledgeBase() {
        rules.clear();
    }


    @Override
    public List<String> returnHeadsOfRulesSet() {
        List<String> heads = new ArrayList<>();
        for (String rule : rules) {
            String[] parts = rule.split("<-");
            if (parts.length == 2) {
                heads.add(parts[0].trim());
            }
        }
        return heads;
    }


    public List<String> getRules() {
        return rules;
    }

    public Set<String> getFacts() {
        return facts;
    }


    @Override
    public boolean execute(String goal) {
        System.out.println("Wybrany cel: [ " + goal + " ]");
        return backwardChaining(goal, new HashSet<>());
    }


    private boolean backwardChaining(String goal, Set<String> visited) {
        System.out.println("Sprawdzanie celu: [ " + goal + " ]");

        if (facts.contains(goal)) {
            System.out.println("Cel znaleziony w zbiorze faktów: [ " + goal + " ]");
            return true;
        }


        if (visited.contains(goal)) {
            System.out.println("Cel już sprawdzony: [ " + goal + " ]");
            return false;
        }

        visited.add(goal);

        for (String rule : rules) {
            String[] parts = rule.split("<-");
            if (parts.length == 2 && parts[0].trim().equals(goal)) {
                String[] conditions = parts[1].split(",");
                boolean allConditionsMet = true;
                for (String condition : conditions) {
                    if (!backwardChaining(condition.trim(), visited)) {
                        allConditionsMet = false;
                        break;
                    }
                }if (allConditionsMet) {
                    System.out.println("Wszystkie warunki spełnione dla celu: [ " + goal + " ]");
                    return true;
                }
            }
        }

        System.out.println("Cel nie może być osiągnięty: [ " + goal + " ]");
        return false;
    }
}
