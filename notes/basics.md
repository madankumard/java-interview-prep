# Basics — Notes

## Basics 1 — JVM vs JRE vs JDK

**Answer:**
- The **JVM** (Java Virtual Machine) is the program that runs compiled Java **bytecode**, the `.class` files that `javac` produces.

- The **JRE** (Java Runtime Environment) is the JVM plus the standard **class libraries** (`java.lang`, `java.util`, …), so it is everything you need to *run* a Java program.

- The **JDK** (Java Development Kit) is the JRE plus the **development tools** such as `javac`, `jar`, `jcmd` and `jlink`, so it is everything you need to *write and build* a Java program.
  - In short, the JDK contains the JRE, and the JRE contains the JVM.

**Key points:**
- A Java program goes through two steps: **`javac` compiles** the source into bytecode, and **`java` starts a JVM** that runs that bytecode.
```
javac HelloWorld.java   // HelloWorld.java -> HelloWorld.class (bytecode)
java HelloWorld         // a JVM loads HelloWorld.class and runs main()
```

- **Bytecode** is an instruction set for the JVM, not for a real CPU, so the same `.class` file runs on Windows, Linux and macOS.
  - This is what "**write once, run anywhere**" means.

- The JVM itself is **platform-specific**: there is a different JVM build for each operating system and CPU, and each one turns the same bytecode into that machine's native instructions.

- Inside the JVM, the main parts are the **class loader** (finds and loads `.class` files), the **execution engine** (an interpreter plus the **JIT compiler**) and the **garbage collector** (frees memory of objects nobody uses any more).

- **What changed in Java 11:** Oracle and most vendors stopped shipping a separate JRE download, so today you install a **JDK** even just to run programs.
  - If you want a small runtime for deployment, you build one with **`jlink`**, which packs only the modules your app needs.
```
jlink --add-modules java.base --output my-runtime
```

- The JDK ships useful **diagnostic tools** too: `jcmd` and `jstack` inspect a running JVM, and `jfr` records what it does.

**Follow-ups:**

### Q: Is the JVM platform-independent?
- No, the JVM is platform-specific, because each OS and CPU needs its own JVM build.

- It is the **bytecode** that is platform-independent, and the platform-specific JVM is what makes that possible.

---

### Q: Is Java compiled or interpreted?
- It is both, because `javac` first compiles source code into bytecode, and then the JVM runs that bytecode.

- The JVM starts by **interpreting** bytecode one instruction at a time, which is quick to start but slow to run.

- When a method runs often (a "**hot**" method), the **JIT** (Just-In-Time) compiler turns it into native machine code, so it runs at close to C speed after that.

---

### Q: Can you still download just a JRE?
- Since **Java 11**, Oracle no longer ships a standalone JRE, and you install a JDK instead.

- Some vendors (for example Eclipse Temurin) still offer JRE-only builds, but the modern way is to make a custom runtime with **`jlink`**.

---

### Q: What is a JIT compiler and why does Java need it?
- The **JIT compiler** compiles frequently used bytecode into native machine code while the program is running.

- Java needs it because interpreting bytecode is slow, and compiling only the hot code gives fast speed without a long compile step at startup.

- The JIT can also optimise using real runtime information, for example by **inlining** a small method that is called often (copying its body into the caller to skip the call).

## Basics 2 — What is a class and what is an object?

**Answer:**
- A **class** is a blueprint that describes the data (**fields**) and the behaviour (**methods**) that every object of that type will have.
  - For example, the `BankAccount` class says every account has an owner and a balance (fields) and can `deposit()` money (a method).

- An **object** is a real thing in memory, created from the class with `new`, that holds its own values for the fields, and it is also called an **instance** of the class.
  - For example, `new BankAccount("Alice", 100)` creates Alice's account, with the owner set to Alice and the balance set to 100.

- You write a class once, but you can create many objects from it, and each object keeps its **own copy** of the instance fields.

**Key points:**
- A class only describes the shape; nothing exists in memory for a balance until you create an object.
```java
class BankAccount {
    private final String owner;
    private long balance;
    void deposit(long amount) { balance += amount; }
}
```

- `new` creates the object on the **heap** (the memory area where all objects live) and gives back a **reference**, which is like the address of that object.
```java
BankAccount alice = new BankAccount("Alice", 100); // alice holds a reference, not the object itself
```

- Two objects of the same class have **separate state**, so changing one does not change the other.
```java
BankAccount alice = new BankAccount("Alice", 100);
BankAccount bob   = new BankAccount("Bob", 50);
alice.deposit(50);  // alice: 150, bob: still 50
```

- Assigning one variable to another **copies the reference, not the object**, so both variables now point to the same account.
```java
BankAccount alias = alice;  // alice is the account from above, now at 150
alias.deposit(25);  // alice is now 175 too
alias == alice;     // true: same object
```

- All objects of a class share the same method code and the same **`Class` object**, which is the JVM's runtime description of the class that `getClass()` returns.
```java
alice.getClass() == bob.getClass(); // true
```

- A `static` field belongs to the **class**, not to each object, so every object sees the same single value.

**Follow-ups:**

### Q: Where do objects and references live in memory?
- The object itself always lives on the **heap**.

- A local variable that holds the reference lives on the **stack** of the thread that is running the method, and the stack is freed when the method returns.

- The **garbage collector** can free an object once the running program has no way left to **reach** it.

---

### Q: What are the ways to create an object in Java?
- The usual way is the **`new`** keyword, which calls a constructor.

- Other ways are **reflection** (`SomeClass.class.getDeclaredConstructor().newInstance()`), **`clone()`** on a class that supports it, and **deserialization** (rebuilding an object from bytes).

- Factory methods like `List.of(...)` or `Integer.valueOf(...)` also create objects, but they call `new` inside.

---

### Q: What is the difference between an object and a reference?
- The **object** is the actual data on the heap, such as the owner and the balance.

- The **reference** is the value in the variable that tells the JVM where that object is.

- Many references can point to one object, and a reference can also be `null`, which means it points to nothing.

## Basics 3 — What exactly happens when you create an object?

**Answer:**
- The first time the program uses a class, the JVM **loads and initializes** it once, running its `static` field initializers and `static` blocks, and always does the **parent class first**.

- Then `new` **allocates memory** on the heap for the object and sets every field to its **default value** (`0`, `false` or `null`) before any of your code runs.

- Finally the **constructor chain** runs from the top down:
  - Each constructor first calls its parent constructor with `super()`, all the way up to `Object`.
  - Then, for each class from parent to child, the instance field initializers and instance blocks run, followed by the rest of that class's constructor body.
  - When the chain finishes, `new` returns the reference to the ready object.

**Key points:**
- The examples below use a parent class `Vehicle` and a child class `ElectricCar extends Vehicle`, where each electric car has a `model` name and a `batteryKwh` size.

- **Class loading** has three steps: **loading** reads the `.class` file, **linking** checks the bytecode and gives static fields their default values, and **initialization** runs the static initializers.
  - Initialization happens only **once per class**, so creating a second object skips this whole part.
```java
class Vehicle {
    static int vehicleCount = 0;             // runs once, on first use of Vehicle
    static { System.out.println("Vehicle static block"); }
}
```

- Before any constructor runs, every field already holds its **default value**: `0` for numbers, `false` for `boolean`, `'\u0000'` for `char` and `null` for references.

- Every constructor starts with either `this(...)` or `super(...)`, and if you write neither, the compiler inserts **`super()`** for you.
```java
class ElectricCar extends Vehicle {
    private String model;

    public ElectricCar(String model) {
        super();             // added by the compiler if you leave it out
        this.model = model;
    }
}
```

- Inside one class, **instance field initializers and instance blocks run in the order they are written**, right after `super()` returns and before the rest of the constructor body.
  - The compiler actually copies them into every constructor, just after the `super()` call.
```java
class ElectricCar extends Vehicle {
    private int batteryKwh = 75;                          // 1st, after super() returns
    { System.out.println("ElectricCar instance block"); }  // 2nd
    public ElectricCar(String model) {
        super();
        this.model = model;                               // 3rd: the rest of the body
    }
}
```

- A classic trap is a parent constructor calling an **overridable method**: the child's version runs before the child's fields are set, so it sees default values.
```java
class Vehicle {
    Vehicle() { describe(); }                 // calls the child's version
    protected void describe() { }
}

class ElectricCar extends Vehicle {
    private int batteryKwh = 75;
    private String model;
    ElectricCar(String model) { super(); this.model = model; }

    @Override
    protected void describe() {
        System.out.println(batteryKwh + " " + model);  // prints "0 null"
    }
}
```

- **What changed in Java 25:** **flexible constructor bodies** (JEP 513) let you write statements *before* `super(...)`, for example to validate arguments or set your own fields.
  - You still cannot use `this` to read fields or call instance methods there, because the object is not built yet.
```java
public ElectricCar(String model) {
    this.model = Objects.requireNonNull(model); // allowed before super() since Java 25
    super();
}
```

**Follow-ups:**

### Q: When exactly is a class initialized?
- A class is initialized on its **first active use**: creating an object with `new`, calling a `static` method, or reading or writing a `static` field that is not a constant.

- It is also initialized when a **subclass** is initialized, or when you load it with reflection such as `Class.forName("...")`.

- Just declaring a variable of that type, or reading a **compile-time constant** like `static final int MAX = 10`, does not initialize it, because the compiler copies the constant's value into the calling code.

---

### Q: Why should you not call an overridable method from a constructor?
- The parent constructor runs **before** the child's fields are initialized, so the child's overriding method sees `0` or `null` instead of the real values.

- This can cause wrong results or a `NullPointerException`, so constructors should only call `private`, `static` or `final` methods.

---

### Q: What is the difference between a static block and an instance block?
- A **static block** runs **once**, when the class is initialized, and is used to set up class-level data such as a lookup table.

- An **instance block** runs **every time** an object is created, before the constructor body, and is used for setup that all constructors share.

- Instance blocks are rare in real code, because the same setup is usually clearer in a constructor or a field initializer.

## Basics 4 — Instance variables vs static variables (and static blocks)

**Answer:**
- An **instance variable** is a field declared without `static`, and **every object gets its own copy** of it.
  - For example, in a `TemperatureSensor` class with a `room` field, a kitchen sensor object stores `"KITCHEN"` and a garage sensor object stores `"GARAGE"`, and neither one overwrites the other.

- A **static variable** is a field declared with `static`, and it belongs to the **class itself**, so there is **only one copy shared** by all objects.
  - For example, a static `sensorsCreated` counter in `TemperatureSensor` is a single number, so creating the kitchen sensor makes it 1 and creating the garage sensor makes it 2.

- A **static block** is a block of code marked `static { ... }` that runs **once**, when the class is first initialized, and is used to set up static fields that need more than one line of code.

**Key points:**
- Each object keeps its own instance fields, but all objects see the same static field.
```java
class TemperatureSensor {
    private static int sensorsCreated = 0; // one copy for the class
    private final int id;                  // one copy per object
    private final String room;             // one copy per object

    TemperatureSensor(String room) {
        this.room = room;
        this.id = ++sensorsCreated;        // each new sensor gets the next number
    }
}

var kitchen = new TemperatureSensor("KITCHEN"); // id 1, counter is now 1
var garage  = new TemperatureSensor("GARAGE");  // id 2, counter is now 2
```

- A static variable exists **even when no object exists**, and you read it through the **class name**.
  - Reading it through an object, like `kitchen.sensorsCreated()`, compiles but is misleading, because it looks like per-object data.
```java
public static int sensorsCreated() { return sensorsCreated; } // static getter in TemperatureSensor

TemperatureSensor.sensorsCreated(); // 0, before any sensor is created
```

- A static block is useful when a `static final` field needs several steps to build, such as parsing data or handling an exception.
  - It runs only once, together with the static field initializers, in the order they are written in the class.
  - In this example, the static block builds one shared table of correction values per room, which every sensor uses to adjust its raw reading.
```java
private static final Map<String, Double> CALIBRATION_OFFSETS;
static {
    var offsets = new HashMap<String, Double>();
    offsets.put("KITCHEN", -0.5);
    offsets.put("GARAGE", 1.2);
    CALIBRATION_OFFSETS = Map.copyOf(offsets);
}
```

- They **live for different lengths of time**: an instance field lives as long as its object is reachable, but a static field lives as long as its class is loaded, which is usually the whole run of the program.

- Both kinds of field get **default values** (`0`, `false`, `null`) if you don't set them, unlike local variables, which must be set before use.

- A static variable is **shared by all threads** too, so code like `++sensorsCreated` can lose updates when two threads create sensors at the same time.
  - The fix is an `AtomicInteger` or a `synchronized` method.

**Follow-ups:**

### Q: Where are static variables stored in memory?
- In HotSpot (the standard JVM), the values of static fields are stored with the class's `Class` object on the **heap**.

- The class's metadata, such as method code and field layout, lives in **Metaspace**, a native memory area outside the heap that replaced PermGen in **Java 8**.

---

### Q: Can a static variable cause a memory leak?
- Yes, because a static field keeps its value alive for as long as the class is loaded, which is usually the whole program.

- A common example is a `static Map` used as a cache that only ever gets new entries, so the objects in it can never be garbage collected.

- The fix is to limit the cache size, remove old entries, or not make the cache static.

---

### Q: What happens if a static block throws an exception?
- The first use of the class fails with an **`ExceptionInInitializerError`**, which wraps the original exception.

- The class is then marked as failed, so every later use of it throws **`NoClassDefFoundError`**, even though the class file exists.

---

### Q: When should a field be static and when should it be an instance field?
- Make a field an **instance field** when the value can be different for each object, like a sensor's room or reading.

- Make a field **static** when the value is the same for the whole class, like a constant, a shared counter or a lookup table.

- Prefer `static final` for shared data, because a static field that can change is shared global state, which is harder to test and not thread-safe.

## Basics 5 — Why can't static methods access non-static members directly?

**Answer:**
- A **non-static (instance) member** belongs to one particular object, but a **static method** belongs to the class and can run **without any object**.

- Inside a static method there is **no `this`** (the hidden reference to "the current object"), so the compiler cannot know *which* object's field you mean.
  - For example, if a `ShoppingCart` class has a `customer` field and you create carts for Anna and Ben, a static method that reads `customer` cannot say whether it means Anna or Ben.

- A static method can still use instance members **through an object reference**, such as an object passed in as a parameter.

**Key points:**
- Reading an instance field directly inside a static method is a **compile error**.
```java
class ShoppingCart {
    private String customer;          // instance: one per cart
    private static int cartsCreated;  // static: one for the class

    static String info() {
        return "carts: " + cartsCreated; // fine: static field
        // return customer;              // error: non-static variable customer cannot be referenced from a static context
    }
}
```

- The fix is to give the static method an object to work on.
```java
static String describe(ShoppingCart cart) {
    return cart.customer; // fine: we said which cart
}
```

- `main` is static too, so calling an instance method of the same class from `main` needs an object first.
```java
public static void main(String[] args) {
    // printFooter();                          // error: no object to run it on
    new StaticAccessRunner().printFooter();    // works
}
```

- The rule only goes one way: an instance method can freely use static members, because they always exist.

**Follow-ups:**

### Q: Why is `main` static?
- The JVM has to start the program **before any object exists**, so `main` must be callable on the class alone.

- **What changed in Java 25:** **instance main methods** (JEP 512) let you write `void main()` without `static`, and the JVM creates an object of the class first and then calls `main` on it.

---

### Q: Can a static method use `this` or `super`?
- No, because both refer to the current object, and a static method has no current object.

## Basics 6 — Constructors: default constructor, overloading, `this()` and `super()` chaining

**Answer:**
- A **constructor** is the special block that sets up a new object: it has the same name as the class, has no return type, and runs once for each `new`.

- If you write **no constructor at all**, the compiler adds a **default constructor**, which takes no arguments and only calls `super()`.

- A class can have several constructors with different parameter lists, which is **constructor overloading**.
  - One constructor can call another in the **same class** with **`this(...)`**, so the setup code is written only once.
  - A constructor calls a **parent class** constructor with **`super(...)`**, and if you don't write one, the compiler inserts `super()` for you.

**Key points:**
- The default constructor only exists while you write **no** constructor, so adding any constructor with parameters removes it.
```java
class VisitorBadge { }        // compiler adds: VisitorBadge() { super(); }
new VisitorBadge();           // works

class Employee {
    Employee(String name) { }  // any constructor with parameters
}
new Employee();               // error: no suitable constructor found for Employee(no arguments)
```

- With `this(...)`, the shorter constructors fill in default values and hand over to the one constructor that really sets the fields.
```java
class Employee {
    private final String name;
    private final String department;
    private final long salary;

    Employee(String name)                    { this(name, "General"); }
    Employee(String name, String department) { this(name, department, 50_000); }
    Employee(String name, String department, long salary) {
        this.name = name; this.department = department; this.salary = salary;
    }
}
```

- The chain runs **innermost first**: for `new Employee("Asha")`, the three-argument constructor finishes first, then the two-argument one, then the one-argument one.

- If the parent class has **no no-arg constructor**, the child must call `super(...)` with arguments, or it does not compile.
```java
class Manager extends Employee {
    private final int teamSize;

    Manager(String name, int teamSize) {
        super(name, "Management", 90_000); // without this line: no suitable constructor found for Employee(no arguments)
        this.teamSize = teamSize;
    }
}
```

- A constructor can call **either `this(...)` or `super(...)`, not both**, because a `this(...)` chain always ends in a constructor that calls `super(...)`.
  - **What changed in Java 25:** before Java 25, that call had to be the first statement, but now **flexible constructor bodies** (JEP 513) allow statements before it, for example to check the arguments.
```java
Manager(String name, int teamSize) {
    if (teamSize < 1) throw new IllegalArgumentException("team too small"); // allowed before super() since Java 25
    super(name, "Management", 90_000);
    this.teamSize = teamSize;
}
```

**Follow-ups:**

### Q: Can a constructor be private?
- Yes, and a private constructor means only code inside the class can create objects.

- It is used for **singletons** (exactly one object), for **static factory methods** like `Employee.of(...)`, and for utility classes that should never be created, like `Math`.

---

### Q: Is a constructor inherited, and can it be overridden?
- No, constructors are not inherited, so `Manager` does not get `Employee`'s constructors and must declare its own.

- Because they are not inherited, they also cannot be overridden, although they can be overloaded.

---

### Q: Can a constructor be `final`, `static` or `abstract`?
- No, because all three only make sense for inherited or class-level methods, and a constructor is neither.

## Basics 7 — The four OOP pillars: abstraction, encapsulation, inheritance, polymorphism

**Answer:**
- **Abstraction** means showing *what* an object can do and hiding *how* it does it, usually with an abstract class or an interface.

- **Encapsulation** means keeping an object's data `private` and letting other code change it only through methods that check the rules.

- **Inheritance** means a class can **extend** another class to reuse its fields and methods and add or change behaviour.

- **Polymorphism** means one call, like `method.pay(40)`, runs a different version depending on the **actual object** at runtime.

**Key points:**
- The examples use a payment system: an abstract `PaymentMethod` class with two subclasses, `CreditCard` (has a credit limit) and `Wallet` (has a balance you top up).

- **Abstraction:** `PaymentMethod` says every payment method can `pay(...)`, but leaves *how* to each subclass, and you cannot create a plain `PaymentMethod` object.
```java
abstract class PaymentMethod {
    abstract boolean pay(double amount);
}

new PaymentMethod();  // error: PaymentMethod is abstract; cannot be instantiated
```

- **Encapsulation:** `Wallet` keeps `balance` private, so the only way to change it is through `topUp(...)` and `pay(...)`, which both check the amount first.
```java
class Wallet extends PaymentMethod {
    private double balance;

    void topUp(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("top-up must be positive");
        balance += amount;
    }

    boolean pay(double amount) {
        if (amount > balance) return false;  // never lets the balance go below zero
        balance -= amount;
        return true;
    }
}

var wallet = new Wallet("Ravi");
wallet.balance = 1_000_000;  // error: balance has private access in Wallet
```

- **Inheritance:** `CreditCard` and `Wallet` both `extends PaymentMethod`, so they inherit its `label()` method and can call it without writing it again.
  - The `owner` field stays `private` in `PaymentMethod`, so the subclasses only pass it up with `super(owner)` and never touch it directly.
```java
abstract class PaymentMethod {
    private final String owner;
    String label() { return getClass().getSimpleName() + " (" + owner + ")"; }
}

class Wallet extends PaymentMethod { ... }  // gets label() for free
```

- **Polymorphism:** a list of `PaymentMethod` can hold both kinds, and the same `pay(40)` call runs each object's own version.
```java
var card = new CreditCard("Asha", 50);  // credit limit 50
var wallet = new Wallet("Ravi");
wallet.topUp(30);                       // balance 30

for (PaymentMethod method : List.of(card, wallet)) {
    method.pay(40);  // card: OK (under its limit), wallet: declined (not enough balance)
}
```

**Follow-ups:**

### Q: What is the difference between abstraction and encapsulation?
- **Abstraction** is about the design: deciding what a caller needs to see, like "a payment method can pay".

- **Encapsulation** is about protecting data: hiding fields and guarding every change, like "nobody can set the wallet's balance directly".

- They work together, because a clean method like `pay(...)` is also the only safe door into the hidden data.

---

### Q: What are the two kinds of polymorphism?
- **Compile-time polymorphism** is **method overloading**: several methods with the same name but different parameters, and the compiler picks one from the argument types.

- **Runtime polymorphism** is **method overriding**: a subclass replaces a parent method, and the JVM picks the version from the actual object while the program runs.

---

### Q: Why does Java not allow a class to extend more than one class?
- If two parent classes had the same method with different code, the child would not know which one to inherit, which is called the **diamond problem**.

- Java avoids it by allowing only one parent class, but a class can implement **many interfaces**.

- If two interfaces give the same `default` method, the class must override it and choose, so the conflict is always resolved in code.

---

### Q: What does "prefer composition over inheritance" mean?
- **Composition** means a class holds another object as a field and uses it, instead of extending it.

- It is often better, because inheritance ties the child tightly to the parent's inner workings, while a field can be swapped or changed more easily.

- Use inheritance only for a true "**is-a**" relation, like "a `Wallet` is a `PaymentMethod`", and composition for a "**has-a**" relation, like "an `Order` has a `PaymentMethod`".

---

### Q: Are private members inherited?
- No, by the Java rules a `private` field or method is **not inherited**, so the subclass cannot use it by name.
```java
abstract class PaymentMethod {
    private final String owner;
    protected PaymentMethod(String owner) { this.owner = owner; }
    String label() { return "owner " + owner; }
}

class Wallet extends PaymentMethod {
    Wallet(String owner) { super(owner); }                // the parent sets owner
    String who() { return owner; }  // error: owner has private access in PaymentMethod
}
```

- The field still **exists inside every child object**, because the parent's constructor sets it when the child calls `super(owner)`.

- The child can reach it only through the parent's non-private methods, like `label()`, or you can make it `protected` or add a `protected` getter if the child needs it directly.

## Basics 8 — Method overloading vs overriding

**Answer:**
- **Overloading** means several methods in the same class with the **same name but different parameter lists**, and the **compiler** picks one from the argument types.

- **Overriding** means a subclass writes its own version of a parent method with the **same name and the same parameters**, and the **JVM** picks the version from the **actual object** while the program runs.

- So overloading is **compile-time** polymorphism and overriding is **runtime** polymorphism.

**Key points:**
- The examples use a `ReportExporter` class with a subclass `PdfExporter extends ReportExporter`.

- **Overloading** needs a different number, type or order of parameters, and a different return type alone is not enough.
```java
class ReportExporter {
    String export(String title)             { ... }
    String export(String title, int copies) { ... }
    String export(Object content)           { ... }
    // int export(String title)             // error: method export(String) is already defined
}
```

- The overload is chosen from the **declared type** of the argument, not from the object it holds.
```java
ReportExporter exporter = new ReportExporter();
Object title = "Sales";
exporter.export(title);  // calls export(Object), because title is declared as Object
```

- **Overriding** has three rules for the subclass method, and `@Override` makes the compiler check them:
  - The **return type** must be the same or a **subtype**, which is called a **covariant return type**.
  - The **access** must be the same or **wider**, so a `protected` method can become `public` but never `private`.
  - It may throw the **same, fewer or narrower checked exceptions**, or none, but never new or broader ones.
```java
class ReportExporter {
    protected Object format() throws IOException { ... }
}

class PdfExporter extends ReportExporter {
    @Override
    public String format() { ... }  // wider access, String is a subtype of Object, no exception: all allowed
    // String format() { ... }                   // error: attempting to assign weaker access privileges; was protected
    // public String format() throws Exception   // error: overridden method does not throw Exception
}
```

- The overriding version is chosen from the **actual object**, even when the variable's type is the parent.
```java
ReportExporter exporter = new PdfExporter();
exporter.format();  // runs PdfExporter.format()
```

**Follow-ups:**

### Q: Can you override a static method?
- No, a subclass can only **hide** it by declaring a static method with the same signature, which is called **method hiding**.

- With hiding, the version is chosen from the **declared type** at compile time, not from the actual object.
```java
class ReportExporter { static String kind() { return "report"; } }
class PdfExporter extends ReportExporter { static String kind() { return "pdf"; } }

ReportExporter exporter = new PdfExporter();
exporter.kind();  // "report": the declared type wins, because static methods do not use the object
```

- Putting `@Override` on the static method does not compile, with the error "static method kind() cannot be annotated with @Override".

- You **can overload** a static method, because overloading only needs different parameters.

---

### Q: Can you override a private method?
- No, because a private method is **not inherited**, so the subclass cannot even see it.

- A method with the same name in the subclass is a **new, unrelated method**, and the parent's own code keeps calling its own private version.
```java
class ReportExporter {
    private String footer() { return "report footer"; }
    String printFooter()    { return footer(); }
}
class PdfExporter extends ReportExporter {
    private String footer() { return "pdf footer"; }  // does not override
}

new PdfExporter().printFooter();  // "report footer"
```

- You **can overload** a private method inside the same class.

---

### Q: Can you override a `final` method?
- No, a `final` method cannot be overridden, and trying it is a compile error.

- You can still overload it, because an overload is a different method.

## Basics 9 — Access modifiers and non-access modifiers

**Answer:**
- **Access modifiers** control **who can see** a class, field, method or constructor, and Java has four levels: `public`, `protected`, default (no keyword) and `private`.

- The difference people ask about most is **`protected` vs default**: default is visible **only inside the same package**, while `protected` is also visible to **subclasses in other packages**.

- **Non-access modifiers** change **how** something behaves instead of who sees it, for example `static`, `final`, `abstract`, `synchronized`, `transient` and `volatile`.

**Key points:**
- The four levels go from widest to narrowest:

| Modifier | Same class | Same package | Subclass in another package | Anywhere else |
|---|---|---|---|---|
| `public` | yes | yes | yes | yes |
| `protected` | yes | yes | yes | no |
| default (none) | yes | yes | no | no |
| `private` | yes | no | no | no |

- The examples use an `Account` class in package `bank`, with one field at each level.
```java
package bank;
public class Account {
    public String bankName = "JavaBank";  // everyone
    protected double balance = 100;       // same package + subclasses
    String branchCode = "BLR-01";         // same package only
    private String pin = "1234";          // Account only
}
```

- A subclass in **another package** can use the `protected` field, but not the default one.
```java
package branch;
public class SavingsAccount extends Account {
    String describe() {
        return bankName + " " + balance;  // fine: public and protected
        // return branchCode;             // error: branchCode is not public in Account; cannot be accessed from outside package
    }
}
```

- A common trap is that the subclass can use `protected` members **only through itself**, not through some other `Account` object.
```java
package branch;
public class SavingsAccount extends Account {
    double peek(Account other) {
        return other.balance;  // error: balance has protected access in Account
    }
}
```

- A **top-level class** can only be `public` or default, because `private` or `protected` would make it unusable from anywhere.

- **Non-access modifiers**, each in one line:
  - **`static`** makes a member belong to the class instead of to each object.
  - **`final`** means a variable cannot be reassigned, a method cannot be overridden, and a class cannot be extended.
  - **`abstract`** means a method has no body and a class cannot be created with `new`, so a subclass must fill in the missing parts.
  - **`synchronized`** lets only **one thread at a time** run a method or block for the same lock, which prevents two threads from changing the same data at once.
  - **`transient`** marks a field to be **skipped** when the object is turned into bytes with Java serialization, for example a password or a cache.
  - **`volatile`** makes every thread **see the latest value** of a field right away, but it does not make `count++` safe, because that is still a read followed by a write.

**Follow-ups:**

### Q: What is the difference between `final`, `finally` and `finalize()`?
- **`final`** is a modifier that stops reassigning, overriding or extending.

- **`finally`** is the block after `try` that **always runs**, whether or not an exception was thrown, and it is used for cleanup.

- **`finalize()`** was a method the garbage collector could call before freeing an object, but it is **deprecated for removal since Java 18** (JEP 421), and you should use try-with-resources or `Cleaner` instead.

---

### Q: What is the difference between `volatile` and `synchronized`?
- **`volatile`** only guarantees **visibility**, which means a change made by one thread is seen by other threads right away.

- **`synchronized`** guarantees visibility and also **atomicity**, which means a block of steps runs as one unit that no other thread can interrupt with the same lock.

- So `volatile` is enough for a simple `running = false` flag, but a counter that does `count++` needs `synchronized` or an `AtomicInteger`.

---

### Q: Which modifiers cannot be combined with `abstract`?
- `abstract` cannot go with **`final`**, because an abstract method must be overridden and a final one never can be.

- It cannot go with **`private`**, because a private method is not inherited, so no subclass could fill it in.

- It cannot go with **`static`**, because a static method belongs to the class and is not overridden.

## Basics 10 — `==` vs `equals()`

**Answer:**
- **`==`** compares **values** for primitives like `int`, but for objects it compares **references**, so it is `true` only when both variables point to the **same object**.

- **`equals()`** compares **content**, but only if the class overrides it, because the default `Object.equals()` is exactly the same as `==`.

- So use `==` for primitives (and enums), and `equals()` whenever you want to know if two objects mean the same thing, like two strings with the same text.

**Key points:**
- For primitives, `==` simply compares the numbers.
```java
int a = 1000;
int b = 1000;
a == b;  // true
```

- For strings, `new String(...)` always makes a **new object**, so `==` is `false` even though the text is the same.
  - Two string **literals** with the same text are `==`, because Java keeps one shared copy of each literal in the **string pool**.
```java
String literal = "java";
String created = new String("java");
literal == "java";        // true: same pooled object
created == literal;       // false: two different objects
created.equals(literal);  // true: same characters
```

- A class that does **not** override `equals()` only matches the **same object**.
```java
class LibraryCard {
    private final String number;
    LibraryCard(String number) { this.number = number; }
}

new LibraryCard("C-42").equals(new LibraryCard("C-42"));  // false: Object.equals() is just ==
```

- To compare by content, override `equals()`, for example a `Book` is equal to another `Book` with the same ISBN.
```java
class Book {
    private final String isbn;
    Book(String isbn) { this.isbn = isbn; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book other)) return false;
        return isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() { return isbn.hashCode(); }
}
```

- Calling `equals()` on a `null` variable throws a `NullPointerException`, so use **`Objects.equals(a, b)`**, which handles `null` safely.
```java
Book book = new Book("978-0134685991");
Book missing = null;
missing.equals(book);          // NullPointerException
Objects.equals(missing, book); // false, no exception
```

**Follow-ups:**

### Q: Why must you override `hashCode()` when you override `equals()`?
- The rule is that **equal objects must have the same hash code**, because `HashMap` and `HashSet` use the hash code to decide which bucket to look in.

- If `Book` overrides only `equals()`, two books with the same ISBN get different hash codes, so a `HashSet` holding one of them looks in the wrong bucket and `contains(theOther)` returns `false`.

---

### Q: Do you still need to write `equals()` by hand in modern Java?
- For simple data classes, no, because a **record** (since Java 16) generates `equals()`, `hashCode()` and `toString()` from its fields.
```java
record Point(int x, int y) { }
new Point(1, 2).equals(new Point(1, 2));  // true
```

---

### Q: Is it safe to compare enums with `==`?
- Yes, because each enum constant exists **only once**, so `==` and `equals()` give the same answer.

- `==` is even preferred, because it never throws a `NullPointerException` and the compiler checks that both sides are the same enum type.

## Basics 11 — Is Java pass-by-value or pass-by-reference?

**Answer:**
- Java is **always pass-by-value**, which means a method always gets a **copy** of what the caller passed.

- For a primitive like `int`, the copy is the **number itself**, so changing it inside the method never changes the caller's variable.

- For an object, the copy is the **reference** (the address of the object), so the method can change the **object's fields**, but it cannot make the caller's variable point to a different object.

**Key points:**
- The examples use a `Player` class with a `name` and a `score`, and an `addPoints(int)` method that adds to the score.

- A primitive is copied, so the caller's number stays the same.
```java
static void addBonusToNumber(int score) { score += 50; }  // changes only the copy

int score = 100;
addBonusToNumber(score);
score;  // still 100
```

- An object's reference is copied, but both copies point to the **same object**, so a change through the parameter is visible to the caller.
```java
static void addBonusToPlayer(Player player) { player.addPoints(50); }

var asha = new Player("Asha", 100);
addBonusToPlayer(asha);
asha;  // Asha 150: the same object was changed
```

- Reassigning the parameter only changes the method's copy of the reference, so the caller still points to the old object.
```java
static void replacePlayer(Player player) {
    player = new Player("Ghost", 999);  // the copy now points to a new object
}

replacePlayer(asha);
asha;  // still Asha 150
```

- This is why a `swap` method cannot work in Java: it only swaps the two copies.
```java
static void swap(Player first, Player second) {
    Player temp = first;
    first = second;
    second = temp;  // only the local copies are swapped
}
```

**Follow-ups:**

### Q: If Java is pass-by-value, why can a method change my object?
- Because the value being copied is the **reference**, and both the caller's reference and the copy point to the same object on the heap.

- The method can use its copy to change that object, but it can never change which object the caller's variable points to.

---

### Q: Why does a method that changes a `String` parameter not affect the caller?
- A `String` is **immutable**, which means it can never be changed after it is created, so methods like `toUpperCase()` return a **new** `String`.

- Assigning that new string to the parameter only changes the method's copy of the reference.
```java
static void shout(String text) { text = text.toUpperCase(); }

String greeting = "hello";
shout(greeting);
greeting;  // still "hello"
```

- To get the new value out, the method should **return** it, and the caller assigns the result.
```java
static String shout(String text) { return text.toUpperCase(); }

greeting = shout(greeting);  // now "HELLO"
```

## Basics 12 — Wrapper classes, autoboxing, and the Integer cache

**Answer:**
- A **wrapper class** is an object version of a primitive, for example `Integer` for `int`, `Long` for `long`, `Double` for `double` and `Boolean` for `boolean`.
  - We need them because collections and generics only hold **objects**, so a `List<int>` is not allowed but a `List<Integer>` is.

- **Autoboxing** is the compiler turning a primitive into its wrapper automatically, and **unboxing** is the reverse.

- `Integer.valueOf(...)`, which autoboxing uses, **reuses cached objects for -128 to 127**, so `==` happens to work for small numbers but fails for bigger ones like 128.

**Key points:**
- Autoboxing and unboxing are just method calls that the compiler writes for you.
```java
Integer boxed = 42;   // compiler writes: Integer.valueOf(42)
int unboxed = boxed;  // compiler writes: boxed.intValue()

List<Integer> scores = new ArrayList<>();
scores.add(7);        // 7 is boxed to an Integer
```

- Because of the cache, `==` on two `Integer` values is `true` for 127 but `false` for 128, since 128 creates two different objects.
```java
Integer small1 = 127, small2 = 127;
small1 == small2;     // true: the same cached object

Integer big1 = 128, big2 = 128;
big1 == big2;         // false: two different objects
big1.equals(big2);    // true: same value
```

- So **always compare wrappers with `equals()`**, or unbox them to primitives first.

- **Unboxing `null` throws a `NullPointerException`**, which often happens with `Map.get(...)` when the key is missing.
```java
Map<String, Integer> stock = new HashMap<>();
stock.put("apples", 10);

int pears = stock.get("pears");                 // NullPointerException: get() returned null
int safe  = stock.getOrDefault("pears", 0);     // 0, no exception
```

- The JVM option **`-XX:AutoBoxCacheMax=1000`** raises the upper end of the `Integer` cache, so `128 == 128` becomes `true`, which shows that the result depends on a setting and must never be relied on.

**Follow-ups:**

### Q: Which wrapper classes have a cache?
- `Integer`, `Short`, `Long` and `Byte` cache **-128 to 127**, `Character` caches **0 to 127**, and `Boolean` has just the two objects `TRUE` and `FALSE`.

- `Float` and `Double` have **no cache**, because there are too many possible values.

---

### Q: Why is `new Integer(5)` not used any more?
- `new Integer(...)` always creates a new object and skips the cache, so it wastes memory.

- It has been **deprecated since Java 9** and **marked for removal since Java 16**, and you should use `Integer.valueOf(5)` or plain autoboxing instead.

---

### Q: Why is `Long.valueOf(10).equals(10)` false?
- The `10` on the right is autoboxed to an **`Integer`**, not a `Long`.

- A wrapper's `equals()` returns `true` only for the **same wrapper type** with the same value, so a `Long` never equals an `Integer`.

---

### Q: When should you use `int` instead of `Integer`?
- Use **`int`** by default, because it is faster, uses less memory and can never be `null`.

- Use **`Integer`** only when you need an object, for example in a collection, in a generic type, or when `null` must mean "no value".
