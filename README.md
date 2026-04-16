# Multi-Technology Library Implementations

Repozytorium zawiera implementacje tej samej biblioteki w różnych wariantach technologicznych.  
Każdy branch przedstawia tę samą logikę biznesową, zaimplementowaną przy użyciu innej technologii.

## Cel projektu

- Porównanie różnych technologii backendowych  
- Nauka różnych modeli przechowywania danych  
- Demonstracja architektury backendowej  

---

## Dostępne implementacje

### ORM (Object-Relational Mapping)

Implementacja oparta o podejście ORM.

Cechy:
- Relacyjna baza danych (PostgreSQL)  
- Mapowanie encji na tabele  
- Obsługa relacji między danymi  
- Możliwość wykonywania złożonych zapytań  

---

### MongoDB

Implementacja wykorzystująca bazę dokumentową.

Cechy:
- Baza danych MongoDB  
- Elastyczny schemat danych  
- Model dokumentowy (JSON/BSON)  

---

### Redis (Cache na MongoDB)

Warstwa cache oparta o Redis działająca nad MongoDB.

Cechy:
- Przyspieszenie dostępu do danych  
- Redukcja obciążenia głównej bazy danych  
- Strategia cache (np. cache-aside)  

---

### Cassandra

Implementacja oparta o bazę NoSQL typu wide-column.

Cechy:
- Wysoka skalowalność  
- Odporność na awarie  
- Optymalizacja pod duże wolumeny danych  

---

### Kafka (Event-Driven Architecture)

Implementacja wykorzystująca architekturę zdarzeniową.

Cechy:
- Apache Kafka jako broker wiadomości  
- Przetwarzanie asynchroniczne  
- Komunikacja oparta o zdarzenia  

---

## Podsumowanie

Projekt pozwala porównać różne podejścia do:
- przechowywania danych (SQL vs NoSQL),
- komunikacji między komponentami,
- skalowalności i wydajności systemów backendowych.

Każdy wariant pokazuje inne podejście do rozwiązania tego samego problemu.
