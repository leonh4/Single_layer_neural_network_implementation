# Language Classifier - Perceptron Implementation

Projekt stanowi implementację systemu rozpoznawania języka naturalnego opartego na sztucznych sieciach neuronowych. Program analizuje tekst pod kątem rozkładu częstotliwości 26 liter alfabetu łacińskiego i na tej podstawie przypisuje go do jednej z trzech kategorii: język polski, niemiecki lub francuski.

## Zasada działania

Program przetwarza surowy tekst na znormalizowane wektory cech w przestrzeni 26-wymiarowej. Każdy wymiar odpowiada jednej literze alfabetu (a-z).

1. **Ekstrakcja cech**: Zliczanie wystąpień liter alfabetu łacińskiego (z ignorowaniem wielkości liter i znaków specjalnych).
    
2. **Normalizacja**: Przekształcenie wektora liczbowego na wektor jednostkowy w celu uniezależnienia wyniku od długości tekstu.
    
3. **Klasyfikacja**: System posiada oddzielny perceptron dla każdego wspieranego języka.
    
4. **Decyzja**: Wynik końcowy jest wybierany na podstawie najwyższej wartości aktywacji
    
## Struktura projektu

- **Vec**: Klasa reprezentująca wektor cech (znormalizowane częstości liter) wraz z etykietą języka.
    
- **Perceptron**: Implementacja pojedynczego neuronu z własnym progiem i wagami. Zawiera logikę uczenia (reguła deltowa) oraz obliczania iloczynu skalarnego.
    
- **Siec**: Główny moduł zarządzający kolekcją perceptronów. Odpowiada za wczytywanie danych z plików, proces uczenia w zadanej liczbie epok oraz testowanie skuteczności.
    
- **Run**: Klasa startowa obsługująca interfejs użytkownika w konsoli.