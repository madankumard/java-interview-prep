# Java Interview Prep — Questions

## How to use this file

**Daily workflow (with Claude Code, see CLAUDE.md):**
1. Pick the next question and ask Claude Code by its ID, e.g. `Basics 3` or `Conc 7`.
2. Claude writes the interview answer to `notes/<topic>.md` and shows the code to type in chat.
3. Type the code yourself into JavaLab (`javalab/`), run it, and check the output.
4. Tick `[x]` here once you can **explain it out loud** AND **point to code** that shows it.

**Question IDs:** `Basics`, `Core`, `Coll` (Collections), `JVM`, `Conc` (Concurrency), `Modern` (Java 8–25), `Design` + number.

**Suggested order:** Basics → Core → Coll → Modern → Conc → JVM → Design.

⭐ = high priority (do these first if short on time).

---

## Question Bank

### 1. Java Basics & OOP (ID: Basics)
- [x] ⭐ **1.** JVM vs JRE vs JDK
- [x] ⭐ **2.** What is a class and what is an object?
- [x] ⭐ **3.** What exactly happens when you create an object (class loading, memory, default values, initializer blocks, constructor chain)?
- [ ] ⭐ **4.** Instance variables vs static variables (and static blocks)
- [ ] **5.** Why can't static methods access non-static members directly?
- [ ] ⭐ **6.** Constructors: default constructor, overloading, `this()` and `super()` chaining
- [ ] ⭐ **7.** The four OOP pillars: abstraction, encapsulation, inheritance, polymorphism
- [ ] ⭐ **8.** Method overloading vs overriding (rules for return types, exceptions, access)
- [ ] **9.** Can you overload or override a static method? (method hiding)
- [ ] **10.** Can you overload or override a private method?
- [ ] ⭐ **11.** Access modifiers (incl. protected vs default) and non-access modifiers (static, final, abstract, synchronized, transient, volatile)
- [ ] ⭐ **12.** `==` vs `equals()`
- [ ] ⭐ **13.** Is Java pass-by-value or pass-by-reference?
- [ ] **14.** Wrapper classes, autoboxing, and the Integer cache (why `==` fails above 127)

### 2. Core Language (ID: Core)
- [ ] ⭐ **1.** Why is String immutable? How does the string pool work? String vs StringBuilder vs StringBuffer
- [ ] ⭐ **2.** Abstract class vs interface (default, static and private methods)
- [ ] ⭐ **3.** Checked vs unchecked exceptions: how do you design exception handling (custom exceptions, try-with-resources)?
- [ ] **4.** final, finally, finalize: differences, and why finalize is deprecated
- [ ] ⭐ **5.** Immutability: how do you design an immutable class?
- [ ] **6.** Shallow vs deep copy; how does `clone()` fall short?
- [ ] **7.** How does serialization work, and why is it risky?
- [ ] ⭐ **8.** Generics, type erasure, and wildcards (`? extends` vs `? super`, PECS)
- [ ] **9.** Enums beyond constants: fields, methods, `EnumMap`, enums in `switch`
- [ ] **10.** Nested classes: static nested vs inner vs local vs anonymous

### 3. Collections (ID: Coll)
- [ ] ⭐ **1.** The collections hierarchy: List vs Set vs Map vs Queue — when to use which
- [ ] ⭐ **2.** ArrayList vs LinkedList
- [ ] ⭐ **3.** How does HashMap work internally, and what changed in Java 8?
- [ ] ⭐ **4.** The equals/hashCode contract, and what breaks with mutable keys
- [ ] ⭐ **5.** HashMap vs ConcurrentHashMap vs Hashtable (and `Collections.synchronizedMap`)
- [ ] **6.** HashMap vs LinkedHashMap vs TreeMap (LRU cache with LinkedHashMap)
- [ ] ⭐ **7.** Comparable vs Comparator
- [ ] **8.** Fail-fast vs fail-safe iterators; ConcurrentModificationException
- [ ] **9.** Immutable collections: `List.of` vs `Collections.unmodifiableList` vs `Arrays.asList`

### 4. JVM & Memory (ID: JVM)
- [ ] ⭐ **1.** Heap, stack and metaspace: what lives where?
- [ ] ⭐ **2.** How does garbage collection work? Compare G1, ZGC and Shenandoah
- [ ] ⭐ **3.** What causes OutOfMemoryError and StackOverflowError?
- [ ] ⭐ **4.** How do you find and fix a memory leak?
- [ ] **5.** How does the class loader work (delegation model)?
- [ ] **6.** What is JIT compilation? Explain tiered compilation
- [ ] **7.** Strong, soft, weak and phantom references: use cases?
- [ ] **8.** Common JVM flags (heap sizing, GC choice, container awareness, GC logs) and why you'd set them
- [ ] ⭐ **9.** A Java service is slow or using high CPU in production. How do you investigate (thread dumps, JFR, GC logs)?

### 5. Concurrency (ID: Conc)
- [ ] ⭐ **1.** Thread basics: lifecycle, Runnable vs Callable, ways to create threads
- [ ] ⭐ **2.** What is the Java Memory Model? Explain happens-before
- [ ] ⭐ **3.** volatile vs synchronized vs atomic classes
- [ ] **4.** ReentrantLock vs synchronized; ReadWriteLock and StampedLock
- [ ] ⭐ **5.** How does ThreadPoolExecutor work? How do you size a pool and shut it down?
- [ ] ⭐ **6.** What is a deadlock? How do you detect and prevent it?
- [ ] ⭐ **7.** Future vs CompletableFuture: chaining, combining and error handling
- [ ] **8.** Producer–consumer: `wait`/`notify` vs `BlockingQueue`
- [ ] **9.** CountDownLatch vs CyclicBarrier vs Semaphore
- [ ] **10.** ThreadLocal pitfalls (leaks in thread pools) and ScopedValue
- [ ] ⭐ **11.** What are virtual threads, and what is pinning?
- [ ] **12.** How does ForkJoinPool work (work stealing)?

### 6. Modern Java, 8 → 25 (ID: Modern)
- [ ] ⭐ **1.** Lambdas, functional interfaces and method references: how do they compile (invokedynamic)?
- [ ] ⭐ **2.** Streams: lazy evaluation, intermediate vs terminal operations, map vs flatMap
- [ ] ⭐ **3.** Collectors: groupingBy, partitioningBy, toMap (and the duplicate-key pitfall)
- [ ] **4.** Parallel streams: when do they help, and what are the risks?
- [ ] ⭐ **5.** Optional: correct usage and misuse
- [ ] ⭐ **6.** Records: what they give you and their limits
- [ ] **7.** Sealed classes and pattern matching (switch patterns, record patterns)
- [ ] ⭐ **8.** What changed between Java 8, 11, 17, 21 and 25 that matters most?
- [ ] **9.** `var` and text blocks: any downsides?

### 7. Design & Patterns (ID: Design)
- [ ] ⭐ **1.** Explain SOLID with a real example
- [ ] ⭐ **2.** Singleton: how do you make it thread-safe? Why is an enum singleton preferred?
- [ ] ⭐ **3.** Creational patterns you've used: Factory and Builder
- [ ] ⭐ **4.** Behavioural patterns you've used: Strategy, Observer, Template Method
- [ ] **5.** Composition vs inheritance
