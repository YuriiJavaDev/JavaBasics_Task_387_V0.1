## Record: syntax, advantages.

### 1. The "DTO Classes" Problem: Why Do We Need Record Classes?

Let's be honest: how many times have you written a class like this?

```java
public class Point {
    private final int x;
    private final int y;
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Point point = (Point) o;
        return x == point.x && y == point.y;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
    
    @Override
    public String toString() {
        return "Point{" + "x=" + x + ", y=" + y + '}';
    }
}
```

It seems simple, but count the lines! Now imagine you have 10 such classes, each with 5-6 fields. Even the IDE gets tired of generating this boilerplate code. And if you decide to add a new field, you'll have to edit the constructor, getter, **equals, **hashCode, **toString**... Boring, routine, and a source of errors.

**Such classes are called DTO (Data Transfer Object) or Value Object.** They simply store data—that's all. But the boilerplate code makes them difficult to maintain.

If this doesn't seem like a big deal to you, just wait until you have to change 50 of these classes at once. Then you'll remember record classes with particular fondness!

### 2. Introduction to Record: The Syntax and Magic of Java 16+

With Java 16, everything has changed. A new type of class has been introduced—record. They're specifically designed for cases where you simply need to store a collection of data. The syntax is almost like a tuple in other languages.

#### How do I declare a record?

```java
    public record Point(int x, int y) {
    }
```

And... that's it! You've just created an immutable class with two fields, a constructor, getters, equals, hashCode, and toString. No more unnecessary writing.

#### What does Java do under the hood?

- **Fields** **x** and **y** become **private final**.
- **Getters** are created automatically: **int x()** and **int y()**.
- **Constructor**: **public Point (int x, int y)**.
- **equals/hashCode**: compare all fields by value.
- **toString**: returns a string like "**Point [ x = 1, y = 2 ]**".

You could say that a record is a "DTO on steroids": less code, more guarantees, fewer bugs.

#### Immutability

All fields of a record class are automatically **final**. Once an object is created, it cannot be changed—the compiler guarantees this.

If you try to add a setter or make a field non-final**, the compiler will stop you. Such concern for your peace of mind is rare!

### 3. Example of using a record class

#### A typical class (lots of code):

```java
public class Client {
    private final String name;
    private final int id;
    
    public Client(String name, int id) {
        this.name = name;
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    public int getId() {
        return id;
    }
    
    / equals, hashCode, toString ...
}
```

#### Record class (one line!):

```java
    public record Client(String name, int id) {
    }
```

#### Usage:

```java
public class Main {
    public static void main(String[] args) {
        Client client = new Client("Ivan", 123);
        System.out.println(client.name()); // Ivan
        System.out.println(client.id()); // 123
        System.out.println(client); // Client[name=Ivan, id=123]
    }
}
```

**Note:**

- Field access methods have the same names as the fields: **name(), id()**. - No **setName()** or **setId()** — the object can't be changed after creation.

### 4. Advantages of Record Classes: Less Code, Fewer Bugs

#### Less Code, More Happiness

Why write 40 lines when you can get by with just one? Record classes save time and effort, especially in large projects with many DTOs and value objects.

#### Immutability by Contract

- Record classes are always final and immutable.
- The object cannot be tampered with or accidentally modified.
- No "strange" bugs due to object state changing in unexpected places.
- Safe to use in multithreaded programs (if all fields are also immutable).

#### Automatic equals/hashCode/toString generation

No need to manually write comparison methods, hash calculations, and pretty output. Everything is done automatically and correctly.

```java
    Client c1 = new Client("Anna", 42);
    Client c2 = new Client("Anna", 42);
    
    System.out.println(c1.equals(c2)); // true
    System.out.println(c1.hashCode() == c2.hashCode()); // true
    System.out.println(c1); // Client[name=Anna, id=42]
```

#### Ideal for collections and keys

Record objects can be used as keys in a HashMap, elements in a HashSet, etc. – everything will work correctly because equals and hashCode take all fields into account.

```java
import java.util.HashMap;
import java.util.Map;

    Map<Client, String> clients = new HashMap<>();
    clients.put(new Client("Anna", 42), "VIP");
    
    System.out.println(clients.get(new Client("Anna", 42))); // VIP
```

#### Explicit Data Description

The syntax of a record class immediately indicates what data is stored and that the object is immutable. This makes the code clearer for other developers (and for you in six months).

### 5. Table: Comparison of a Regular Class and a Record Class

| | **Regular Class** | **Record Class** |
| --- | --- | --- |
| **Syntax** | Lots of code | One line |
| **Immutability** | Must be explicitly defined | Guaranteed by the compiler |
| **Method Autogeneration** | No | Yes (equals, hashCode, toString) |
| **Fields can be added** | Yes | Record components only |
| **Inheritance** | Can be inherited | Always final, cannot be inherited |
| **Using in collections** | Methods must be implemented correctly | Works out of the box |

### 6. Developing a sample application: Example with a record class

Let's say your sample banking application needs to store account transactions: date, amount, and transaction type (e.g., "deposit" or "withdrawal").

#### Before Java 16:

```java
public class Transaction {
    private final LocalDate date;
    private final double amount;
    private final String type;
    
    public Transaction(LocalDate date, double amount, String type) {
        this.date = date;
        this.amount = amount;
        this.type = type;
    }
    
    public LocalDate getDate() {
        return date;
    }
    public double getAmount() {
        return amount;
    }
    public String getType() {
        return type;
    } 
    
    // equals, hashCode, toString ...
}
```

#### With Java 16 and record:

```java
import java.time.LocalDate;

    public record Transaction(LocalDate date, double amount, String type) {
    }
```

#### Usage:

```java
    Transaction t = new Transaction(LocalDate.now(), 100.0, "deposit");
    System.out.println(t); // Transaction[date=2024-06-01, amount=100.0, type=deposit]
    System.out.println(t.amount()); // 100.0
```

### 7. Visualization: What Record Generates

Let's look at the expanded Record class (approximately what the compiler will generate):

```java
public final class Point extends java.lang.Record {
    private final int x;
    private final int y;
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int x() {
        return x;
    }
    public int y() {
        return y;
    }
    
    @Override
    public boolean equals(Object o) {
        /* comparison by fields */
    }
    
    @Override
    public int hashCode() {
        /* calculation by fields */
    }
    
    @Override
    public String toString() {
        /* pretty output */
    }
}
```

#### Briefly: When to use record

- When you need an **immutable** object with a data set.
- When you need "honest" equals/hashCode/toString without hand-coding.
- When you're creating a DTO, Value Object, pairs, triples, color, point, range, collection key, etc.

**📊 📌 RECORD — what you can and can't do**

| Possibility | Possible? | Comment |
| --- | --- | --- |
| **Inherit from class (`extends`)** | ❌ | already inherits `java.lang.Record` |
| **Be a parent (it is inherited)** | ❌ | record = `final` |
| **Implement interfaces (`implements`)** | ✔️ | very commonly used |
| **Have your own methods** | ✔️ | any (without changing state) |
| **Override `equals()`** | ✔️ | e.g. for arrays |
| **Override `hashCode()`** | ✔️ | required along with equals |
| **Override `toString()`** | ✔️ | for custom output |
| **Override getters (accessors)** | ✔️ | can change behavior |
| **Have a constructor** | ✔️ | compact or full |
| **Add static methods/fields** | ✔️ | unlimited |
| **Add new instance fields** | ❌ | only those in the declaration |
| **Change fields after creation** | ❌ | immutable |
| **Setters** | ❌ | against the concept |
| **Inherit another record** | ❌ | also a class → not allowed |
| **Use mutable fields (arrays, etc.)** | ⚠️ possible | but dangerous (breaks equals/immutability) |

---

**📌 🔥 Built-in (automatic)**

record automatically creates:

- `equals()`
- `hashCode()`
- `toString()`
- `getters` (accessors)
- `constructor`

---

**📌 🚨 Common pitfalls**

| problem | why |
| --- | --- |
| arrays | equals by reference |
| mutable objects | can "break" immutability |
| forgot hashCode | HashSet/HashMap breaks |
| think Comparable affects | ❌ doesn't affect equals |

### 8. Common mistakes when working with record classes

**Error №1: Trying to add a setter or modify a field after creation.**

A record class doesn't allow you to modify its fields. If you try to add a method like **setX(int x)**, the compiler will immediately say "no." The same applies if you try to modify a field directly.

**Error №2: Trying to add a non-static field.**

A record class can only declare components (fields listed in parentheses after the record name) and **static** fields. Regular non-static fields cannot be added—the compiler won't let you.

**Error №3: Using a record for mutable logic.**

Record classes are not designed for objects with mutable state. If you need to change something after creation, use a regular class.

**Error №4: Forgetting that record is always final.**

A record class cannot be inherited and cannot be made a superclass. Attempting to violate this restriction will result in a compilation error. The key is not trying to "extend" record: it is designed as a complete, immutable type.

**Error №5: Ignoring auto-generated methods.**

If you override equals, hashCode, or toString, be careful not to violate their contract, otherwise collections and comparisons will work incorrectly.
