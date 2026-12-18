# Interfacce · Guida completa

## 1. Che cos'è un'interfaccia

Un'interfaccia è un **contratto**: stabilisce **che cosa** un oggetto sa fare, senza dire **come** lo fa.

- La classe che implementa l'interfaccia **promette** di fornire tutti i comportamenti dichiarati.
- Chi usa l'oggetto conosce solo il contratto e ignora i dettagli dell'implementazione.

Un'interfaccia **non è una classe**: non ha costruttori, non ha stato d'istanza e non si può istanziare con `new`. È però un **tipo** a tutti gli effetti: si può usare per dichiarare variabili, parametri, valori di ritorno, array e collezioni.

```java
public interface Riproducibile {
    String riproduci();
}
```

> **Regola pratica.** Una classe risponde alla domanda *"che cosa è?"* (`Canzone` **è un** `Brano`). Un'interfaccia risponde alla domanda *"che cosa sa fare?"* (`Canzone` **sa essere** `Riproducibile`). Per questo i nomi delle interfacce sono spesso aggettivi in *-bile*: `Stampabile`, `Esportabile`, `Comparable`, `Serializable`.

---

## 2. Anatomia di un'interfaccia

Il contenuto ammesso in un'interfaccia è cresciuto con le versioni di Java.

| Membro | Da | Modificatori impliciti | Ha un corpo? | Note |
|---|---|---|---|---|
| Metodo astratto | 1.0 | `public abstract` | No | Va implementato dalla classe concreta |
| Costante | 1.0 | `public static final` | — | Deve essere inizializzata nella dichiarazione |
| Metodo `default` | 8 | `public` | Sì | Ereditato dalle classi, può essere ridefinito |
| Metodo `static` | 8 | `public` | Sì | Appartiene all'interfaccia, **non** viene ereditato |
| Metodo `private` | 9 | — | Sì | Codice di supporto per i metodi `default` e `static` |
| Tipo annidato (classe, enum, interfaccia) | 1.0 | `public static` | — | Usato raramente |

Esempio con tutti i membri principali:

```java
public interface Forma {

    // Costante: implicitamente public static final
    String COLORE = "blu";

    // Metodi astratti: implicitamente public abstract
    double calcolaArea();
    double calcolaPerimetro();

    // Metodo default (Java 8+): comportamento già pronto
    default String descrivi() {
        return "Area: " + formatta(calcolaArea())
             + " - Perimetro: " + formatta(calcolaPerimetro());
    }

    // Metodo static (Java 8+): utilità legata all'interfaccia
    static Forma piuGrande(Forma a, Forma b) {
        return a.calcolaArea() >= b.calcolaArea() ? a : b;
    }

    // Metodo private (Java 9+): supporto interno, invisibile all'esterno
    private String formatta(double valore) {
        return String.format("%.2f", valore);
    }
}
```

Scrivere esplicitamente `public abstract` davanti ai metodi non è un errore, ma è ridondante: per convenzione si omette.

---

## 3. Implementare un'interfaccia

Una classe aderisce al contratto con la parola chiave `implements`.

```java
public class Cerchio implements Forma {

    private final double raggio;

    public Cerchio(double raggio) {
        this.raggio = raggio;
    }

    @Override
    public double calcolaArea() {
        return Math.PI * raggio * raggio;
    }

    @Override
    public double calcolaPerimetro() {
        return 2 * Math.PI * raggio;
    }
    // descrivi() non è obbligatorio: è già implementato come default
}
```

### Regole da ricordare

1. **Tutti** i metodi astratti vanno implementati, **compresi quelli in overload**: `calcolaPerimetro()` e `calcolaPerimetro(double moltiplicatore)` sono due metodi distinti e vanno scritti entrambi.
2. I metodi implementati devono essere **`public`**. Ometterlo significa ridurre la visibilità (da `public` a *package*) e il compilatore segnala un errore:
   ```
   m() in C cannot implement m() in A
   ```
3. L'annotazione `@Override` non è obbligatoria ma va **sempre** usata: se si sbaglia la firma, il compilatore se ne accorge (vedi [Annotazioni]()).
4. Una **classe astratta** può implementare un'interfaccia senza implementarne tutti i metodi: l'obbligo passa alla prima sottoclasse concreta.
5. Una **sottoclasse** eredita l'implementazione del padre: se `Rettangolo implements FiguraGeometrica`, allora `Quadrato extends Rettangolo` è già una `FiguraGeometrica` senza scrivere nulla.

```java
public abstract class Brano implements Riproducibile {
    // riproduci() può restare non implementato: Brano è astratta
}

public class Canzone extends Brano {
    @Override
    public String riproduci() {   // qui diventa obbligatorio
        return "♪ in riproduzione...";
    }
}
```

---

## 4. L'interfaccia come tipo: polimorfismo

Il vero valore di un'interfaccia emerge quando la si usa **come tipo della variabile**. In questo modo il codice dipende dal contratto e non dalla classe concreta.

```java
Forma[] forme = {
    new Rettangolo(7, 8),
    new Cerchio(5),
    new Cerchio(9)
};

for (Forma f : forme) {
    System.out.println(f.descrivi());   // ogni oggetto risponde a modo suo
}
```

Il ciclo non sa (e non deve sapere) quali classi concrete esistano. Se domani si aggiunge `Triangolo implements Forma`, il ciclo funziona senza modifiche.

Lo stesso principio si applica ogni giorno con le collezioni:

```java
List<String> nomi = new ArrayList<>();   // tipo = interfaccia, oggetto = classe concreta
```

Dichiarare `List` invece di `ArrayList` permette di passare a `LinkedList` cambiando una sola riga. Questo è il principio **"programma verso l'interfaccia, non verso l'implementazione"** (vedi [Polimorfismo](../M05_OOP_Pilastri/06_Polimorfismo.md) e [SOLID](../M11_Design_Pattern/02_SOLID.md)).

### Accesso ai metodi e `instanceof`

Attraverso una variabile di tipo interfaccia si vedono **solo** i metodi del contratto:

```java
Forma f = new Cerchio(3);
f.calcolaArea();     // OK
// f.getRaggio();    // ERRORE: Forma non conosce getRaggio()

if (f instanceof Cerchio c) {   // pattern matching, Java 16+
    System.out.println(c.getRaggio());
}
```

L'operatore `instanceof` funziona anche con le interfacce: `oggetto instanceof Stampabile` è `true` se la classe dell'oggetto (o una sua superclasse) implementa `Stampabile`. Per i dettagli sui cast si veda [Typecasting degli oggetti]().

---

## 5. Ereditarietà multipla di tipo

Java vieta l'ereditarietà multipla tra **classi**, ma la consente con le **interfacce**.

| Costrutto | Quanti? | Esempio |
|---|---|---|
| Classe `extends` classe | **una sola** | `class Canzone extends Brano` |
| Classe `implements` interfacce | **quante si vuole** | `class ReportFinale implements Esportabile, Stampabile` |
| Interfaccia `extends` interfacce | **quante si vuole** | `interface Documento extends Esportabile, Stampabile` |
| Interfaccia `extends` classe | **mai** | — |

> **Attenzione.** Un'interfaccia non *implementa* altre interfacce: le **estende**. La parola chiave `implements` è riservata alle classi.

Quando una classe estende e implementa insieme, `extends` va scritto **prima**:

```java
public class Canzone extends Brano implements Riproducibile, Comparable<Canzone> {
    // ...
}
```

Gerarchia di interfacce:

```java
public interface Stampabile  { void stampa(); }
public interface Esportabile { void esporta(); }

public interface Documento extends Stampabile, Esportabile {
    String titolo();
}

// Chi implementa Documento deve implementare stampa(), esporta() e titolo()
public class Fattura implements Documento { /* ... */ }
```

Un oggetto `Fattura` è contemporaneamente un `Documento`, uno `Stampabile` e un `Esportabile`: può essere passato a qualsiasi metodo che richieda uno di questi tipi.

---

## 6. Metodi `default`

### Perché esistono

Prima di Java 8, aggiungere un metodo a un'interfaccia già pubblicata **rompeva** tutte le classi che la implementavano. I metodi `default` risolvono il problema della **retrocompatibilità**: il nuovo metodo arriva già con un corpo, quindi le classi esistenti continuano a compilare.

È esattamente ciò che è accaduto con `List.sort(...)` e `Iterable.forEach(...)`, aggiunti in Java 8 a interfacce esistenti da anni.

### Cosa possono fare

- Chiamare **altri metodi dell'interfaccia**, anche quelli astratti (sarà l'oggetto concreto a fornirne l'implementazione).
- Usare le costanti dell'interfaccia.

### Cosa non possono fare

- Accedere a campi d'istanza (l'interfaccia non ne ha).
- Ridefinire `equals`, `hashCode` o `toString`: il compilatore lo vieta.
  ```
  default method toString in interface A overrides a member of java.lang.Object
  ```

### Ridefinire un default e richiamare l'originale

Una classe può fare override di un metodo `default` e, se serve, richiamare la versione dell'interfaccia con la sintassi `NomeInterfaccia.super.metodo()`:

```java
public class Cerchio implements Forma {
    // ...
    @Override
    public String descrivi() {
        return "Questo è un CERCHIO. " + Forma.super.descrivi();
    }
}
```

### Il problema del diamante

Se una classe implementa due interfacce che forniscono **lo stesso metodo `default`**, il compilatore non può scegliere e segnala un errore:

```java
interface Volante   { default String muovi() { return "volo"; } }
interface Nuotante  { default String muovi() { return "nuoto"; } }

class Anatra implements Volante, Nuotante { }
// ERRORE: types Volante and Nuotante are incompatible
```

La soluzione è ridefinire il metodo nella classe, eventualmente combinando le due versioni:

```java
class Anatra implements Volante, Nuotante {
    @Override
    public String muovi() {
        return Volante.super.muovi() + " e " + Nuotante.super.muovi();
    }
}
```

### Regole di risoluzione

Quando lo stesso metodo arriva da più parti, Java applica queste regole in ordine:

1. **Vince la classe.** Un metodo definito nella classe o in una superclasse ha sempre la precedenza su un `default`.
2. **Vince l'interfaccia più specifica.** Se `B extends A` e entrambe definiscono il default, prevale quello di `B`.
3. **Altrimenti è ambiguo.** La classe deve ridefinire il metodo esplicitamente.

---

## 7. Metodi `static`

Un metodo `static` di un'interfaccia appartiene **all'interfaccia stessa**, non agli oggetti e non alle classi che la implementano.

```java
Forma maggiore = Forma.piuGrande(cerchio, rettangolo);   // OK
// Cerchio.piuGrande(cerchio, rettangolo);               // ERRORE: cannot find symbol
```

A differenza dei metodi `static` delle classi, quelli delle interfacce **non vengono ereditati**: si chiamano sempre con il nome dell'interfaccia.

Usi tipici:

- **metodi di utilità** legati al contratto (`Forma.piuGrande(...)`);
- **metodi fabbrica** che restituiscono implementazioni pronte, come `Comparator.comparing(...)` o `List.of(...)`.

```java
@FunctionalInterface
public interface CalcoloGeometrico {
    double calcola(double a, double b);

    static CalcoloGeometrico areaRettangolo() {
        return (a, b) -> a * b;
    }
}
```

Per il significato generale di `static` si veda [Static]().

---

## 8. Metodi `private` (Java 9+)

Quando più metodi `default` condividono la stessa logica, la si può estrarre in un metodo `private` per evitare duplicazioni. Il metodo resta **invisibile** fuori dall'interfaccia e non fa parte del contratto.

```java
public interface Esportabile {

    String contenuto();

    default String esportaCsv()  { return intestazione("CSV") + contenuto(); }
    default String esportaJson() { return intestazione("JSON") + contenuto(); }

    private String intestazione(String formato) {
        return "# Esportazione " + formato + "\n";
    }
}
```

Esiste anche la variante `private static`, utilizzabile dai metodi `static` dell'interfaccia.

---

## 9. Costanti

Ogni campo dichiarato in un'interfaccia è automaticamente `public static final`: è una **costante** e va inizializzata subito.

```java
public interface Configurazione {
    int MAX_TENTATIVI = 3;   // equivale a: public static final int MAX_TENTATIVI = 3;
}
```

Non è possibile dichiarare variabili d'istanza: un'interfaccia **non ha stato**.

> **Da evitare: la "constant interface".** Creare un'interfaccia che contiene solo costanti, per poi implementarla e usarle senza prefisso, è considerato un anti-pattern: espone dettagli interni nel tipo pubblico della classe. Per un insieme chiuso di valori si usa un [Enum](01_Enum.md); per costanti generiche, una classe `final` con costruttore `private`.

---

## 10. Tipologie di interfacce

### Interfacce "normali"

Descrivono un **oggetto** con più comportamenti: `Forma`, `FiguraGeometrica`, `List`, `Map`.

### Interfacce funzionali

Hanno **un solo metodo astratto** (SAM, *Single Abstract Method*). Descrivono un **comportamento** e si possono implementare con una **lambda**.

```java
@FunctionalInterface
public interface Operazione {
    int esegui(int a, int b);
}

Operazione somma    = (a, b) -> a + b;
Operazione prodotto = (a, b) -> a * b;
```

- I metodi `default` e `static` **non contano** nel calcolo: un'interfaccia funzionale può averne quanti vuole.
- L'annotazione `@FunctionalInterface` è facoltativa, ma fa sì che il compilatore segnali un errore se si aggiunge un secondo metodo astratto.
- Java ne fornisce di pronte in `java.util.function`: `Predicate<T>`, `Function<T,R>`, `Consumer<T>`, `Supplier<T>`.
- Anche interfacce storiche come `Comparator<T>` e `Runnable` sono funzionali.

Lo stesso contratto si può implementare in tre modi, dal più verboso al più compatto:

```java
// 1. Classe concreta in un file separato
CalcoloGeometrico p1 = new PerimetroRettangolo();

// 2. Classe anonima
CalcoloGeometrico p2 = new CalcoloGeometrico() {
    @Override
    public double calcola(double base, double altezza) {
        return 2 * (base + altezza);
    }
};

// 3. Lambda
CalcoloGeometrico p3 = (base, altezza) -> 2 * (base + altezza);
```

### Interfacce marker

Interfacce **vuote**, senza alcun metodo. Servono solo a "marcare" una classe e a segnalare una capacità alla JVM o a una libreria. Esempi: `Serializable`, `Cloneable`.

```java
public class Studente implements Serializable { /* ... */ }
```

Oggi per questo scopo si preferiscono spesso le [Annotazioni](11_Annotazioni.md), ma le marker interface hanno un vantaggio: definiscono un **tipo**, quindi il controllo avviene in compilazione.

### Interfacce generiche

Un'interfaccia può avere parametri di tipo, così il contratto si adatta alla classe che lo implementa:

```java
public class Prodotto implements Comparable<Prodotto> {
    @Override
    public int compareTo(Prodotto altro) { /* ... */ }
}
```

Si vedano [Comparable](08_Comparable.md) e [Generics](../M09_Collections_Generics/01_Generics.md).

### Interfacce `sealed` (Java 17+)

Un'interfaccia `sealed` dichiara **esplicitamente** quali classi possono implementarla. Serve quando l'insieme delle implementazioni è chiuso e noto in anticipo.

```java
public sealed interface Pagamento permits Carta, Bonifico, Contanti { }

public final class Carta      implements Pagamento { }
public final class Bonifico   implements Pagamento { }
public non-sealed class Contanti implements Pagamento { }
```

Ogni classe ammessa deve dichiararsi `final`, `sealed` oppure `non-sealed`.

---

## 11. Interfaccia o classe astratta?

Dopo Java 8 le due strutture si sono avvicinate, ma restano differenze sostanziali.

| Aspetto | Classe astratta | Interfaccia |
|---|---|---|
| Relazione espressa | **è un** (identità) | **sa fare** (capacità) |
| Stato (campi d'istanza) | Sì | No, solo costanti |
| Costruttori | Sì | No |
| Visibilità dei metodi | Qualsiasi | `public` (o `private` dal 9) |
| Ereditarietà | Una sola superclasse | Più interfacce |
| Metodi con corpo | Sì | Sì, come `default`, `static`, `private` |

**Scegli una classe astratta quando:**

- le sottoclassi condividono **stato** (campi) e **codice** comuni;
- serve un costruttore che inizializzi la parte comune;
- esiste una chiara relazione gerarchica (`Brano` → `Canzone`, `Podcast`).

**Scegli un'interfaccia quando:**

- classi non imparentate devono condividere una **capacità** (`Prodotto` e `FiguraGeometrica` possono entrambi generare HTML);
- una classe deve aderire a **più contratti** contemporaneamente;
- vuoi disaccoppiare chi usa un servizio da chi lo realizza (ad esempio un DAO).

Le due soluzioni spesso convivono: un'interfaccia definisce il contratto, una classe astratta fornisce un'implementazione parziale, le classi concrete completano il lavoro. È lo schema usato dalla Java Collections Framework (`List` → `AbstractList` → `ArrayList`).

Per il confronto lato classi astratte si veda [Classi astratte · approfondimento](10_Astrazione.md).

---

---

## 13. Errori frequenti

**Istanziare l'interfaccia.**
```java
Forma f = new Forma();   // ERRORE: Forma is abstract; cannot be instantiated
```

**Dimenticare `public` nell'implementazione.** Vedi §3: la visibilità non si può ridurre.

**Chiamare un metodo `static` tramite la classe che implementa.** Vedi §7: si usa sempre `NomeInterfaccia.metodo()`.

**Scrivere `implements` tra due interfacce.** Tra interfacce si usa `extends`.

**Implementazioni "vuote" generate dall'IDE.** Lasciare `return 0;` o `return null;` con un `// TODO` fa compilare il codice, ma **tradisce il contratto**: chi usa l'oggetto si aspetta un risultato corretto. Se un metodo non ha senso per una classe, è il segnale che l'interfaccia è troppo ampia e andrebbe divisa (principio di *Interface Segregation*, la **I** di SOLID).

**Metodi che dipendono dall'ordine di chiamata.** Se `presentaFigura()` legge un campo `area` che viene valorizzato solo da `calcolaArea()`, il risultato è corretto solo se il chiamante ricorda di invocare prima `calcolaArea()`. Un contratto ben fatto non impone un ordine nascosto: `presentaFigura()` dovrebbe richiamare direttamente `calcolaArea()`.

```java
@Override
public String presentaFigura() {
    return "Rettangolo: area " + calcolaArea() + ", perimetro " + calcolaPerimetro();
}
```

**Nomi in minuscolo.** Le interfacce sono tipi e seguono la convenzione *PascalCase* delle classi: `GeneraDati`, non `generaDati`.

---

## 14. Verifica

1. Perché la seguente classe non compila? Come si corregge?
   ```java
   interface Saluto { void saluta(); }
   class Italiano implements Saluto { void saluta() { System.out.println("Ciao"); } }
   ```
2. Un'interfaccia contiene tre metodi astratti, due `default` e un `static`. È un'interfaccia funzionale?
3. `class Anfibio implements Terrestre, Acquatico`: entrambe le interfacce definiscono `default String muovi()`. Che cosa succede e come si risolve?
4. Dato `Forma f = new Cerchio(2);`, si può chiamare `f.getRaggio()`? Motivare la risposta.
5. Progettare l'interfaccia `Scontabile` con un metodo astratto `double getPrezzo()`, la costante `SCONTO_MASSIMO = 0.5` e un metodo `default double applicaSconto(double percentuale)` che non applichi mai più dello sconto massimo. Implementarla in `Prodotto`.

<details>
<summary>Soluzioni</summary>

1. Il metodo `saluta()` in `Italiano` ha visibilità *package*, mentre nell'interfaccia è implicitamente `public`: non si può ridurre la visibilità. Si corregge con `public void saluta()`.
2. No: ha tre metodi astratti. I metodi `default` e `static` non contano, ma ne serve **esattamente uno** astratto.
3. Errore di compilazione per ambiguità. La classe deve ridefinire `muovi()`, eventualmente richiamando `Terrestre.super.muovi()` e/o `Acquatico.super.muovi()`.
4. No: il tipo della variabile è `Forma`, che non dichiara `getRaggio()`. Serve un controllo con `instanceof Cerchio c` e poi `c.getRaggio()`.
5. Una possibile soluzione:
   ```java
   public interface Scontabile {
       double SCONTO_MASSIMO = 0.5;

       double getPrezzo();

       default double applicaSconto(double percentuale) {
           double sconto = Math.min(percentuale, SCONTO_MASSIMO);
           return getPrezzo() * (1 - sconto);
       }
   }

   public class Prodotto implements Scontabile {
       private final double prezzo;

       public Prodotto(double prezzo) {
           this.prezzo = prezzo;
       }

       @Override
       public double getPrezzo() {
           return prezzo;
       }
   }
   ```
</details>

---
Repo