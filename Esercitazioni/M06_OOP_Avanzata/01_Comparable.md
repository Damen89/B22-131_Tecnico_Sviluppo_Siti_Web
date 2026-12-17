# Esercizi · Comparable e Comparator

Riferimenti: appunto [Comparable](../../01_Appunti/M06_OOP_Avanzata/08_Comparable.md) · lezione `m06_oop_avanzata.l10_comparable` · soluzioni in [`soluzioni/m06/comparable`](soluzioni/m06/comparable).

---

## 1. Libri in ordine di pubblicazione
Crea la classe `Libro` (titolo, autore, anno, pagine) che implementa `Comparable<Libro>`: l'ordinamento naturale è per **anno crescente** e, a parità di anno, per **titolo**.
Nel `main` crea almeno 5 libri in una `List`, ordinali con `Collections.sort` e stampali. Stampa poi il libro più vecchio con `Collections.min`.

## 2. Classifica di un torneo
Crea la classe `Squadra` (nome, punti, golFatti, golSubiti). L'ordinamento naturale è da classifica:
1. **punti decrescenti**;
2. a parità di punti, **differenza reti** decrescente (golFatti − golSubiti);
3. a parità anche di differenza reti, **nome alfabetico**.

Stampa la classifica numerata (1°, 2°, …).

## 3. Ordinamenti alternativi
Riprendi `Libro` dell'esercizio 1 e scrivi tre `Comparator` come classi separate:
- `PerAutore` (alfabetico, ignorando maiuscole e minuscole);
- `PerPagine` (crescente);
- `PerPagineDecrescente`, ottenuto **senza scrivere un nuovo compare**: usa `Collections.reverseOrder(...)`.

Crea un menu da console che chiede all'utente come ordinare e stampa la lista.

## 4. Trova l'errore
Spiega perché questo `compareTo` è sbagliato e correggilo. Poi spiega cosa succede inserendo in un `TreeSet` due prodotti diversi con lo stesso prezzo.

```java
public int compareTo(Prodotto altro) {
    return (int) (this.prezzo - altro.prezzo);
}
```
