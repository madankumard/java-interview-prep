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
alice.deposit(50);  // alice: 150, bob: still 50
```

- Assigning one variable to another **copies the reference, not the object**, so both variables now point to the same account.
```java
BankAccount alias = alice;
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
public ElectricCar(String model) {
    super();             // added by the compiler if you leave it out
    this.model = model;
}
```

- Inside one class, **instance field initializers and instance blocks run in the order they are written**, right after `super()` returns and before the rest of the constructor body.
  - The compiler actually copies them into every constructor, just after the `super()` call.
```java
private int batteryKwh = 75;                          // 1st
{ System.out.println("ElectricCar instance block"); }  // 2nd
public ElectricCar(String model) { super(); /* 3rd: the body */ }
```

- A classic trap is a parent constructor calling an **overridable method**: the child's version runs before the child's fields are set, so it sees default values.
```java
// Vehicle() calls describe(), and ElectricCar overrides it:
protected void describe() {
    System.out.println(batteryKwh + " " + model);  // prints "0 null"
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
