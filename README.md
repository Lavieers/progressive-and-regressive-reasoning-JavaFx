# PROJEKT: System Ekspertowy – Wnioskowanie Progresywne i Regresywne

## Opis Projektu

Ten projekt stanowi implementację podstawowego **Systemu Ekspertowego (SE)**, wykorzystującego dwa kluczowe mechanizmy wnioskowania z logiki produkcyjnej: **Wnioskowanie Progresywne (Forward Chaining)** oraz **Wnioskowanie Regresywne (Backward Chaining)**.

Aplikacja, oparta na interfejsie **JavaFX**, umożliwia użytkownikowi załadowanie bazy wiedzy (reguł) oraz zbioru faktów z plików tekstowych, a następnie przetwarza te dane za pomocą wybranego algorytmu w celu wyprowadzenia nowych wniosków lub sprawdzenia założonego celu.

## Moduły i Algorytmy

### 1. Wnioskowanie Progresywne (Forward Chaining)
* **Klasa:** `com.example.si.Algorytmy.Progresywny`
* **Zasada Działania:** Algorytm Wnioskowania w Przód. Rozpoczyna od początkowego zbioru faktów i iteracyjnie dodaje nowe wnioski do zbioru, jeśli wszystkie warunki reguły są spełnione.

### 2. Wnioskowanie Regresywne (Backward Chaining)
* **Klasa:** `com.example.si.Algorytmy.Regresywny`
* **Zasada Działania:** Algorytm Wnioskowania Wstecz. Rozpoczyna od zadanego **celu** i próbuje udowodnić jego prawdziwość, rekurencyjnie sprawdzając, czy warunki reguł są spełnione.

### 3. Interfejs Użytkownika (JavaFX)
* **Funkcje GUI:**
    * Wczytywanie reguł i faktów z plików tekstowych.
    * Automatyczne dynamiczne generowanie dostępnych celów do sprawdzenia (na podstawie głów reguł).
    * Uruchamianie i wizualizacja rezultatów wnioskowania obu typów.

## Struktura Danych i Logika

* **Baza Reguł:** Reguły są ładowane z plików w formacie `Wniosek<-Warunek1,Warunek2,...` (np. `h<-a,s`).
* **Zbiór Faktów:** Fakty są ładowane z plików, oddzielone przecinkami (np. `b,c,p,q`).

## Technologie

* **Język Programowania:** Java
* **Interfejs Użytkownika (UI):** JavaFX
* **Środowisko Rozwojowe:** IntelliJ IDEA

## Autorzy

Projekt został zrealizowany przez zespół:

* **Kinga Łopata**
* **Amelia Kucharz**
* **Piotr Kula**
