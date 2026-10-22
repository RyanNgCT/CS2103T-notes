## 10.1 Design Patterns
> [!note] Design Pattern
> A **design pattern** is an *elegant reusable solution* to a *commonly recurring problem* within a *given context* in software design.

There are patterns for both the **problem** and the **solution**.
#### Examples of Recurring Design Problems
The two recurring design problems are Design Context and Recurring Problem.

| Design Context                                                                                          | Recurring Problem                                                                             |
| ------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| Assembling a system that *makes use of other existing* systems implemented using different technologies | How to connect components using *different technologies*?                                     |
| UI needs to be updated when the data in the application backend changes                                 | How to initiate an update to the UI when data changes without coupling the backend to the UI? |
|                                                                                                         | i.e. multiple focal points in a single room.                                                  |

> [!tip] Design Patterns
> Design patterns are the "better solutions" that have been discovered and refined over time after repeated attempts to solve problems.
> -  *Design patterns* popularized by seminal book *"Design Patterns: Elements of Reusable Object-Oriented Software"* by the Gang of Four (GoF book)
> 	- organized into creational (for creating objects), structural, behavioural

Design patterns are domain-, problem-, technology-specific.
- don't have to learn all the details of the patterns, but just the context and the problem $\implies$ what is the problem and where does it happen?
- design patterns bring in the experience of others

**Patterns** are **not the solution** for **everything**. They have *benefits and costs* and we should only apply them when *==🟡benefits outweigh the costs==*.

noob + patterns = pro
#### Example of Patterns
1. Singleton
2. Façade
3. Command
4. Model-View-Controller
5. Observer
### Format of Design Patterns
A common format includes following 3 compulsory and 3 optional components:
1. **Context** $\textemdash$ situation or scenario where the design pattern was encountered.
2. **Problem** $\textemdash$ main difficulty to be resolved
3. **Solution** $\textemdash$  core of the solution (includes only the most general details; requires refinement for specific context).
4. **Anti-patterns** $\textemdash$  commonly-used solutions which are usually incorrect and/or inferior to the design pattern.
	- related to patterns, but not a must-have component.
	- stupid solutions to recurring problems that look like good ones.
5. **Consequences** $\textemdash$  identifying the pros and cons of applying the pattern
6. Other useful info $\textemdash$  code examples, known uses, other related patterns etc.
### Singleton Pattern
#### Context
> [!note] Singleton
> **Singletons** are the single instances of classes, which should not be instantiated more than once (i.e. the `ModelController` class of a system).

One and only one object of a certain class is shared by others (i.e. a single connection to a server or database at once).
#### Problem
A normal class can be instantiated multiple times by invoking the constructor.
#### Solution
Make the constructor of the singleton class `private` $\implies$ because `public` constructors allow others to instantiate the class at well.

Provide a `public` class level method to access the single instance.
#### Notation and Implementation
![logic-singleton|160](../assets/logic-singleton.png)
`<<Singleton>>` uses UML stereotype notation, used to optionally indicate the purpose/role played by the element.
- general format is `<<role/purpose>>`

```java
class Logic {
    private static Logic theOne = null;

    private Logic() {
        // ...
    }

    public static Logic getInstance() {
        if (theOne == null) {
            theOne = new Logic();
        }
        return theOne;
    }
}
```
- `private` constructor to prevent instantiation from outside the class.
- single instance maintained by `private` class-level (or `static`) variable `theOne` (of type `Logic`).
	- keep the sole `Logic` object within the class itself.
- Access is provided by `public static` method `getInstance()`  to instantiate a single copy of the singleton class. Subsequent calls to this return just the single instance of the class.
	- can call the constructor within the same class.

*Invoked using:*
```java
// somewhere else in the system
Logic m = Logic.getInstance();
```
#### Why not make everything `static`?
This will **decrease Object Oriented principles** and **Testability**.
- in OO, which should be able to create objects.
- making everything `static` will not work $\implies$ need to `override` behaviour in the `Stub` class.
#### Evaluation
> [!success] Pros of Singletons
> - easy to apply.
> - effective for achieving its goal with minimal effort.
> - provides easy way to access singleton object from within the codebase.

> [!fail] Cons of Singletons
> - singleton acts like a *global variable*, which **increases coupling**.
> - difficult to replace Singleton objects with stubs during testing (since `static` methods cannot be overridden) $\implies$ **reduces testability**.
> - Singleton objects carry data from one test to another, even though we may want to guarantee test independence.

Since there are some significant cons, should apply Singleton pattern when the risk of creating **multiple objects** (by mistake) has **real negative consequences**.
- use it only when there are problems with multiple objects of a specific class.
### Façade Pattern
#### Context
Components need to access functionality **deep inside other components**.
- i.e. `Ui` component of a `Library` system may need to access functionality of `Book` contained within `Logic` component
#### Problem
Access to the component should be allowed **without exposing internal details** $\implies$ less freedom w.r.t. changes (have to worry about affecting clients).
- *increased coupling* between internal structure and external clients
- i.e. `Ui` can access `Book` without knowing that `Logic` contains it.
#### Solution
Include a façade class sitting between the component internals and users of the components $\implies$ channel the access through the added Façade class.
- sort of like a receptionist in the office who connects calls
#### Notation
![facade-general-notation|330](../assets/facade-general-notation.png)

- Double-angled brackets show the role played by the entity.

*Example:*
![LibraryLogic-facade-eg|280](../assets/LibraryLogic-facade-eg.png)

*Another example:*
![Storage-facade-eg|290](../assets/Storage-facade-eg.png)

#### Identifying Facades
All incoming arrows lands at a Façade class.
- need to look deeper whether they are actually just connect clients to components.

> [!success] Pros of Facade
> - **reduces coupling**

> [!fail] Cons of Facade
> - **extra code** $\textemdash$ introduction of additional layer and class to do the connections
> - **slower performance**
### Command Pattern
##### Context
A system is required to execute a number of commands, each doing a different task.
- i.e. system might support `Sort`, `Reset`, `List` commands etc.
#### Problem
Preferable that some part of the code executes the commands without having to know the different command types.
- i.e. $\exists$ a `CommandQueue` object which is responsible for queueing and executing commands without knowledge of what each of them does.
#### Solution
Essential elements is to have a **general `<<Command>>` object** that can be passed around, stored, executed etc. without knowing its type, using **polymorphism**. 
#### Notation
General Notation is as follows.

![command-pattern-notation|450](../assets/command-pattern-notation.png)
- `<<Client>>` creates a `<<ConcreteCommand>>` object and passes it to the `<<Invoker>>`.
- `<<Invoker>>` treats commands as the general `<<Command>>` type and calls `execute()` without knowing their concrete types.
	- If undo is supported, `<<ConcreteCommand>>` saves the state needed to undo the operation **before execution changes that state**.
- `<<ConcreteCommand>>` may need to be linked to its `<<Receiver>>` before being passed to the `<<Invoker>>`.

#### Example of notation use
![command-type-eg|420](../assets/command-type-eg.png)
- `CommandCreator` creates the `List``Sort` and `Reset` command objects and adds them to the `CommandQueue`.
- `CommandQueue` treats all of them as `Command` objects and performs the execute/undo without knowledge of the specific `Command` types.
- Each `Command` object will have access to `DataStore` to carry out its task.
	- `Command` can be an *abstract class* or *interface*.
### Abstraction Occurrence Pattern
**Context**


## 10.2 Defensive Programming
> [!note] Defensive Programmer
> A **defensive programmer** codes under assumption that "if you leave room for things to go wrong. they will go wrong".
> 
> Thus, he proactively eliminates any room from things to go wrong.

We don't have to worry that much if our code is defensive in nature.

Defensive programming has costs associated with it $\textemdash$ requires extra effort, may complicate and slow down the code.
#### Design by Contract
Approach that one can take $\textemdash$ preconditions, postconditions and invariants.
- programming environment can help us support this.

#### Example: Immutability of `Config` object.
`MainApp#getConfig` allows us to retrieve the `Config`object.
```java
class MainApp {
    Config config;
    
    /** Returns the config object */
    Config getConfig() {
        return config;
    }
}
```

If it is not meant to be modified, then one would ensure that even if the returned `Config` object is modified, it will not affect the original `config` object inside `MainApp`.
```java
    /** Returns a copy of the config object */
    Config getConfig() {
        return config.copy(); // return a defensive copy
    }
```

### (a) Enforcing compulsory associations
When an association has a multiplicity of `1`, i.e. compulsory for variable to hold an object, then this needs to be enforced in code.

#### Example 1: `Account` and `Guarantor`
When association is not made compulsory, possible to make the variable to hold the object to be `null`.

```java
class Account {
    Guarantor guarantor;

    void setGuarantor(Guarantor g) {
        guarantor = g;
    }
}

// instantiation and invocation
Account a = new Account();
a.setGuarantor(null);
```

Defensive programming practices like below allow us to proactively enforce the multiplicity constraint.
```java
class Account {
    private Guarantor guarantor;

    public Account(Guarantor g) {
        if (g == null) {
            stopSystemWithMessage(
				"multiplicity violated. Null Guarantor");
        }
        guarantor = g;
    }
    public void setGuarantor(Guarantor g) {
        if (g == null) {
            stopSystemWithMessage(
				"multiplicity violated. Null Guarantor");
        }
        guarantor = g;
    }
    
    private static void stopSystemWithMessage(String message) {
	    System.err.println(message);
	    System.exit(1); // non-zero status indicates failure
	}
}
```

#### Example 2: `Manager` and `Account`
```java
class Manager {
	List<Account> accounts;
	
	public Manager(List<Account> accts) throws Exception {
		if (accts.size() > 8) {
			throw new Exception(
				"Multiplicity violated. Manager cannot have more than 8 accounts.");
		}
		accounts = accts;
	}
	
	public void addAccount(Account acct) {
		if (accounts.size() < 8 && !accounts.contains(acct)) {
			accounts.add(acct);
		}
	}
}
```

#### Example 3: `Marriage`*
```java
class Marriage {
	public Man husband = null;
	public Woman wife = null;
	
	public Marriage(Man m, Woman w) {
		if (m == null || w == null) {
			throw new Exception("No man/woman.");
		}
		husband = m;
		wife = w;
	}
}
```

### (b) Enforcing 1:1 associations

### (c) Enforcing referential integrity

### When to use
Not necessary to be 100% defensive all the time because it can be more complicated and slower to run.
- even though it can make the code less susceptible to misuse.

Suitability includes factors like:
- criticality of the system
- who will use the code (other programmers)?
- level of programming language support for defensive programming
- overheads of being defensive

## 10.3 Test Cases: Introduction (Quality Assurance)
> [!note] Exhaustive Testing
> **Exhaustive Testing** is not practical, aside from trivial SUTs, as it often requires a massive or infinite number of test cases.

Exhaustive testing of operation to add string object to a collection may take loads of test cases.

> [!quote] Testing Quote by Djikstra
> Program testing can be used to show the presence of bugs, but not show their absence.
### Properties of Testing
Each test case adds monetary, manpower, and computing costs, so test cases should make ***optimal use*** of testing resources.
- testing should be **effective** $\textemdash$ finds a high percentage of existing bugs (i.e. quantity of bugs)
- testing should be **efficient** $\textemdash$ has a high rate of success (i.e. using a smaller # test cases to find the same number of # defects).

To improve both, each new test should target a potential fault **not already targeted by existing test cases**. Test case design techniques help achieve this.
- requires us to understand the SUT better.
### Positive vs negative test cases
> [!note] Positive test case
> A **positive test case** is designed to produce a *valid or expected behaviour*.

> [!note] Negative test case
> A **negative test case** is designed to produce a behaviour indicating an *invalid or unexpected situation*, such as an error message.
##### Example
Testing of `print(Integer i)`.
- positive test case $\textemdash$ `i == new Integer(50);`
- negative test case $\textemdash$ `i == null;`
### Terminology
Test case design can be of three types, depending on **how much of SUT's internal details are considered** on the end of the *tester* $\implies$ based on how much is revealed.
1. **Black-box approach** (a.k.a. specification-based/responsibility-based) $\textemdash$ test case design exclusively based on on SUT's specified external behaviour.
	- does not know anything about the SUT, other than what it is supposed to do.
2. **White-box approach** (a.k.a. glass-box/structured/implementation-based) $\textemdash$ test case design based on SUT's implementation code.
	- can see what is inside $\implies$ testing the code branches, algorithms etc.
3. **Gray-box approach** $\textemdash$ test case design ***use some important and relevant info*** about the implementation.
	- most of the internals are largely unknown.
	- i.e. use of different sorting algorithms based on list size $\implies$ more meaningful tests added to verify correctness of *both algorithms*.

### Testing based on use cases
Use cases can be used for system testing & acceptance testing.
- MSS can be one test case.
- each variation or extension can be another test case.

Testers need to choose the data input by considering *equivalence partitions* and *boundary values*.
- use case do not specify the exact data to be entered into the system.
- combinations of considerations can result in use cases producing many test cases.

To increase effectiveness and efficiency of tests, use cases of higher priority should be prioritized.
- i.e. use of **[[Week 8/Week 8 - Drawing Diagrams and Testing#Scripted Testing|scripted approach]]** to test high priority cases and use of **[[Week 8/Week 8 - Drawing Diagrams and Testing#Exploratory Testing|exploratory approach]]** to test other areas.

## 10.4 Equivalence Partitioning
Most SUTs process inputs **only in a few distinct ways**, treating *groups of input* in the similar manner $\implies$ processing of all inputs is done in a **small number of distinct ways**.
- no need and impractical to test all possible values, i.e. `[-MIN_INT, MAX_INT]`.

> [!note] Equivalence Partitioning (EP)
> **Equivalence Partitioning** is a test case design technique utilizing the fact that inputs are processed in a small number of distinct ways, to ***improve the efficiency and effectiveness*** of testing.

> [!note] Equivalence Partition
> Equivalence Partition (a.k.a. equivalence class) is a group of test inputs that are likely to be processed by the SUT in the same way.

Given all possibilities, *how to partition them* such that each partition will have **inputs that are treated similarly**.
- often, the output space is smaller than the input space.
- may not be a 1:1 map between input and outputs.

Always need to consider if we can **subdivide partitions** or if we have missed certain partitions (i.e. null values).

> [!success] Advantages of Equivalence Partitioning
> Diving possible inputs into EPs:
> - **avoids testing too many inputs from a single partition** $\textemdash$ unlikely to find bugs in the same partition. 
> 	- **increases the efficiency of testing** by reducing redundant test cases.
> - ensure all partitions are tested $\textemdash$  missing partitions can result in bugs going unnoticed.
> 	- **increases the effectiveness of testing** by increasing the chance of finding bugs
### Basic Components of EP
1. Equivalence Partitions are usually derived from the **specifications** of the SUT.

> ##### Example: `isValidMonth`
> ```java
> public boolean isValidMonth(int month) {
> 	if (month >= 1 && month <= 12) {
> 		return true;
> 	}
> 	return false;
> }
> ```
> 
> <u>Cases to consider</u>
> - **`MIN_INT` to `0`**: invalid months → `false`
> - **`1` to `12`**: valid months → `true`
> - **`13` to `MAX_INT`**: invalid months → `false`

2. When the SUT has **multiple inputs**, EPs are needed for **each input**.

> ##### Example
> `duplicate(String s, int n): String`
> - requires testing and EPs for both `s` and `n`.

3. An EP **may not have adjacent values** (i.e. consecutive values may be present in different EPs).
	- boundaries are the edge of a partition, rather than the group of values $\implies$ i.e. prime numbers.

> ##### Example
> For `isPrime(i)`:
> - **Prime numbers:** `2, 3, 5, 7, 11, …` → returns `true`
> - **Non-prime numbers:** `…, -1, 0, 1, 4, 6, 8, 9, …` → returns `false`
> 
> For example, `5` and `7` belong to the same EP even though `6`, which lies between them, belongs to the other EP.


4. If an input has few possible values and each may behave differently, treat **each value** as its **own equivalence partition**.

> ##### Example
> For `showStatusMessage(GameStatus s): String`, returning a unique `String`:
> - `GameStatus` is an `enum` $\implies$ each `s` will be considered as its own partition.


5. EP is a **heuristic**: manually chosen partitions depend on assumptions about the SUT’s internal behaviour. White-box or gray-box application can make them more precise.

> ##### Revisited Example: `isValidMonth`
> 1. `1 … 12`: the range that produces true
> 2. all other integers: the range that produces false

> ##### Another Example
> 
> |Specification|Equivalence partitions|
|---|---|
|`isValidFlag(String s): boolean`  <br>Returns `true` if `s` is one of [`"F"`, `"T"`, `"D"`]. The comparison is case-sensitive.|[`"F"`] [`"T"`] [`"D"`] [`"f"`, `"t"`, `"d"`] [any other string][null]|
|`squareRoot(String s): int`  <br>Pre-conditions: `s` is a `String` that represents a positive integer e.g., `"23"`.  <br>Returns the square root of `s` if the square root is an integer; returns `0` otherwise.|[`s` does not represent a valid number] [`s` is a negative integer] [`s` has an integer square root] [`s` does not have an integer square root]|
##### Another Example: `addName`
Name must be between 5 and 50 characters and not already in the name list.
- take all possible inputs and divide it $\implies$ start with the biggest partition of values.
```java 
// input is a String, or null-delimited character array
public void addName(String name) {
	if (name.length() >= 5 && name.length() <= 50 && !names.contains(name)) {
		names.add(name);
	}
}
```

If name values that are **too small** (i.e. $\lt 5$) and **too large** (i.e. $\gt 50$) can be considered as the same or different partitions, depending on the context.

**One grouping of the partitions**
- can consider other cases like *case sensitivity*, *presence of leading or trailing spaces* and the *data type not being a string* (for languages like Python) $\implies$ more helpful to be treated as separate partitions.
![ep-partition|300](../assets/ep-partition.png)
### Intermediate Components of EP
Need to identify the EP of all data participants that can potentially influence the behaviour of the method:
- *target object* of the method call
- *input parameter* of the method call
- *other data/objects* accessed by the method like global variables.
	- may not be applicable if using black box $\implies$need to know 

#### Example 1: `DataStack`
The `Datastack` class has the `push(Object o): boolean` method
- adds `o` to stack top if not full
- returns `true` if `push` is successful and `false` if not
- throws
	- `MutabilityException` if the global flag `FREEZE==true`.
	- `InvalidValueException` if  object to be pushed `o` is `null`.

Then the EPs are as follows
- `DataStack` object: `[full] [not full]`
- `o`: `[null] [not null]`
- `FREEZE`: `[true][false]` $\implies$ prevents stack changes when enabled.

#### Example 2
`markCellAt(int x, int y)` can contain boundary checks for the variable `x`, such as: `(x > 0 && x <= (W-1))`.
- come up with a combination of valid and invalid inputs (valid inputs are bolded).
	- `Logic`: PRE_GAME, **READY**, **IN_PLAY**, WON, LOST
	- `x`: [MIN_INT..-1] **[0..(W-1)]** [W..MAX_INT] (assuming a minefield size of $W \times H$)
	- `y`: [MIN_INT..-1] **[0..(H-1)]** [H..MAX_INT]
	- `Cell` at `(x,y)`: **HIDDEN**, MARKED, CLEARED
## 10.5 Boundary Value Analysis (BVA)
> [!note] Boundary Value Analysis
> **Boundary Value Analysis** is a test case design heuristic based on the observations that bugs often arise from the *incorrect handling of boundaries* of equivalence partitions.
> - end points of boundaries are often used in branching instructions $\implies$ where programmers *can often make mistakes*.

When picking test inputs from an equivalence partition, **boundary values** are **more likely** to have bugs.
- boundary values are also known as *corner cases* $\implies$ more effective to test values *near* equivalence partitions.
- does not suggest that we should test only values on the EP boundary.
### Steps
1. Decide how many test cases that one can afford to have.
2. Pick boundaries of the partitions.
3. In we can afford, we can test very near the boundaries (inside, outside boundaries and non-boundary values) $\implies$ code might work for normal values but fail precisely on boundary values.
#### Example: `isPrime`
`isPrime(i) : boolean`
- returns `true` if `int i` is a prime number and `false` otherwise. 

Find the boundary: prime numbers and non-primes.
- prime numbers treated in a certain way, while non-primes are treated in other ways.
- in this case, equivalence partitions **do not have boundaries.**
### Implementing BVA
Should try to test both boundary and non-boundary values, but prioritize boundary over non-boundary.
- i.e. pick one non-boundary value from each EP. If one can afford more test cases, then can pick two non-boundary value.

|Equivalence partition|Some possible test values (boundaries are in bold)|
|---|---|
|[1-12]|0,**1**,2, 11,**12**,13|
|[MIN_INT, 0]  <br>(MIN_INT is the minimum possible integer value allowed by the environment)|**MIN_INT**, MIN_INT+1, -1, **0** , 1|
|[any non-null String]  <br>(assuming string length is the aspect of interest)|**Empty String**, **a String of maximum possible length**|
|[prime numbers]  <br>[“F”]  <br>[“A”, “D”, “X”]|No specific boundary  <br>No specific boundary  <br>No specific boundary|
|[non-empty Stack]  <br>(assuming a fixed size stack)|Stack with: no elements, **one element**, two elements, **no empty spaces**, only one empty space|


