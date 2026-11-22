## 6.1 Sequence Diagrams

> [!note] Sequence Diagrams
> **Sequence Diagrams** model the interactions between various entities in a system, with respect to a *specific scenario*.
> - useful to model scenarios to *verify that the design of internal interactions* **meet** the expected outcomes.
> - used to model behaviours and **not** structures.
### Use cases
- model how *system components* **interact** (with each other) to respond to a certain user action.
- model how *objects in a component* **interact** to respond to a method received from another component (scoped to one component).
### Properties and Rules
- There should **not** be an underline beneath objects. Only the **use of colons** to denote objects.
- can use to figure out which methods we need or what methods we intend to provide to the user.
#### Example
1. Assume `m:Machine` has been instantiated.
2. call `m.producePrototype()`.
3. instantiate `prototype:Unit` using `Unit()` constructor
4. loop and call `prototype.stressTest()` 5 times.
5. return `prototype`

	![sequence-diagram-sample|330](../assets/sequence-diagram-sample.png)

```java
class Machine {
    Unit producePrototype() {
        Unit prototype = new Unit();
        for (int i = 0; i < 5; i++) {
            prototype.stressTest();
        }
        return prototype;
    }
}
class Unit {
    public void stressTest() {

    }
}
```
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### Basic Notation
![sequence-diagram-basic-notations|500](../assets/sequence-diagram-basic-notations.png)

> [!example] Properties of Notation
> 1. **Method calls** invoked with **solid arrows** and method name, **return of control** (and values) using **dashed arrows**.
> <br>
> 2. In sequence diagrams, the class/object name is not underlined (unlike for object diagrams).
> <br>
> 3. **Synchronous** method calls *(i.e. blocked until return)*: use **filled arrowheads**
> 	- applies to most Java method calls
> <br>
> 4. **Asynchronous** method calls (i.e. not blocked, don't have to wait until return): use **lined arrow** heads.
> 	- non-blocking tasks on a single thread
> 	- out of scope for textbook
> 	  
> 	|synchronous|asynchronous|
|---|---|
|───────▶|───────**>**|

#### Minesweeper game
We invoke `:TextUi`, an unnamed instance of the class `TextUi`. This is only allowable if we have one instance. 
- for $\gt 1$ instance: make sure to name the objects, i.e. `TextUiA:TextUi` and `TextUiB:TextUi`.

**Steps**
1. Player calls `newgame()` on `:TextUi`.
2. `:TextUi` shows the minefield.
3. Player calls `clear(x,y)` on `:TextUi`
4. `:TextUi` shows the updated minefield.

	![sequence-diagram-sample-2|175](../assets/sequence-diagram-sample-2.png)

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
#### Erroneous Notations
1. ==🟡**Activation bar is too long**==
	- activation bar of method cannot start before method arrives 
	- activation bar of method cannot end after it returns (saying the method continues execution after it returns)

	![activationBarTooLong|375](../assets/activationBarTooLong.png)


2. ==🟡**Broken activation bar**==
	- activation bar should be unbroken while the method is execution, even if it calls another function (i.e. from invocation until return)

	![brokenActivationBar|430](../assets/brokenActivationBar.png)

### Loop Notation
Loops are represented by a rectangle with a tag of `loop` and a `[condition]`.
- corner of the inner box must be cut off.

	![sequence-diagram-loop|150](../assets/sequence-diagram-loop.png)

#### Example
Player calls `TextUi#mark(x,y)` or `TextUi#clear(x,y)` until game is either `won` or `lost`.
- if so then we return `minefield` (updated)

	![sequence-diagram-loop-eg|190](../assets/sequence-diagram-loop-eg.png)
### Object Creation
Instantiating object consists of two parts:
1. Arrow representing the constructor arrives at side of the box representing the instance itself (i.e. the object).
2. Activation bar *attached to the object* represents the period in which the constructor is being executed.

	![sequence-diagram-obj-creation|280](../assets/sequence-diagram-obj-creation.png)

#### Example
`Logic` object creates a new `Minefield` object.
![sequence-diagram-obj-creation-eg|250](../assets/sequence-diagram-obj-creation-eg.png)

> [!warning] Minimal Notation
> We can discard **activation bars** and **return arrows**, if the omission *does not result in ambiguities* or *loss of information relevant to purposes of the sequence diagram*.
> - omit return arrows if there are no return values.
> - can also **omit method parameters** if they don't matter to the purpose of sequence diagram, i.e. `foo(...)` vs `foo(int size, double weight)`.
> 
> 	![sequence-diagram-minimal-eg|300](../assets/sequence-diagram-minimal-eg.png)

### Object Deletion
UML uses an `X` at the end of a lifeline of an object to indicate deletion.
- indicating `X` $=$ object ceases to exist at that point

![sequence-diagram-obj-deletion|250](../assets/sequence-diagram-obj-deletion.png)


We can use object deletion notation to indicate when objects are ready to be garbage-collected (i.e. no longer referenced).
- Java doesn't support a `delete` operation per se.
#### Example: Deletion of Minefield Object
1. Call `reset()` on `:Logic`.
2. While executing `reset()`, `:Logic` deletes the `:Minefield` object.
3. `reset()` returns to its caller.

![sequence-diagram-obj-deletion-eg|270](../assets/sequence-diagram-obj-deletion-eg.png)

#### Example: Clean-up of Dish Object

```java
class Chef {
	void cook() {
		Dish d = new Dish();
	}
}
```

1. Call `cook()` on `:Chef`
2. Initialize `d:Dish` using constructor
3. When `cook()` ends, `d:Dish` becomes eligible for garbage collection.
4. `cook()` returns to caller

	![sequence-diagram-obj-deletion-eg2|250](../assets/sequence-diagram-obj-deletion-eg2.png)

$$
\begin{align}
\\\\
\end{align}
$$
### Self-invocation
We can show an object *calling its own methods* as follows.

1. call `foo()` on `:Gizmo`
2. when executing `foo()`, call `bar()` on `:Gizmo`
3. `bar()` returns a result to its caller `foo()`
4. `foo()` returns to its caller


	![sequence-diagram-self-invocation|210](../assets/sequence-diagram-self-invocation.png)
#### Example of a Callback
This is a callback because Book calls a method in Chapter and while handling that Chapter calls a method in Book.

1. call `write()` on `:Book`
2. while executing `write()`, call `getText()` on `:Chapter`
3. while executing `getText()`, call `getAuthor()` on `:Book`
4. `getAuthor()` returns to caller `getText()`
5. `getText()` returns to caller `write()`
6. `write()` returns to its caller

	![sequence-diagram-callbacks|320](../assets/sequence-diagram-callbacks.png)

#### Unrolling methods
One long chained method
```java
new Book().add(new Chapter());
```

Break down the above into three steps.
- Initialize Book
- Initialize Chapter
- Add Chapter to book $\textemdash$ `add(c)`
```java
Book b = new Book();
Chapter c = new Chapter();  // c is a temporary variable used for unrolling
b.add(c);
```

![unrolling-methods-1|175](../assets/unrolling-methods-1.png)

One long chained method
```java
Person person;
person.getAddress().printStreet();
```

Break down the above into three steps.
- Initialize `person:Person`
- call `getAddress()` on `person` to get `a:Address`
- call `printStreet()` on `a`

![unrolling-methods-2|250](../assets/unrolling-methods-2.png)

### Alternative Paths
UML uses **`alt` frames** to indicate **alternative paths.**
- each frame consists of $\ge 1$ partition.
- **no more than one alternative partition** is executed in an `alt` frame $\implies$ can have none of the partition execute; but cannot have multiple partitions executing.
- meant for `if`-`else` blocks

	![sequence-diagram-alt-paths|200](../assets/sequence-diagram-alt-paths.png)

#### Example
If `mined_cell` is `true` then:
- `setMine()` called on `:Cell`

Otherwise:
- `setCount(count)` called on `:Cell`

	![sequence-diagram-alt-paths-eg|220](../assets/sequence-diagram-alt-paths-eg.png)

### Optional Paths
UML uses **`opt` frames** to indicate **optional paths.**
- each frame has an `opt` label with a condition associated with it.

	![sequence-diagram-opt-paths|200](../assets/sequence-diagram-opt-paths.png)


#### Example
We want to only start the timer if it is the ***first move***.
1. call `markCellAt(x,y)` on `:Logic`
2. If `first_move` is set, then call `start()` on `:Timer`

	![sequence-diagram-opt-paths-eg|270](../assets/sequence-diagram-opt-paths-eg.png)

### Static Methods
Method calls to static methods (i.e. class-level methods) are received by the class itself and not an object of that class.
- use `<<class>>` to show that a participant is a class.
#### Example
1. Assume `m:Main` and `p:Person` are constructed already.
2. call the `static` method `getMaxAge()` on `Person` class
3. `getMaxAge()` returns `maxAge` to the caller, `m`
4. call `setAge(5)` on `p`
5. `setAge(5)` returns to its caller `m`

	![sequence-diagram-static-method|220](../assets/sequence-diagram-static-method.png)

#### Another Example
1. `createParser()` of an existing `ParserFactory` object is called.
2. `createParser()` makes a self-call `checkParams()` of the same `ParserFactory` object
3. `checkParams()` returns control to `createParser()`
<br>
4. if `[valid]` is set to `true`, then a new `Parser` object is created.
5. the new `Parser` object calls the `getInfo()` method on the `ParserFactory` object
6. The creation operation returns control back to `createParser()`
<br>
7. If `forward` is `true`, then the factory calls `set()` on the `Parser` object
8. If `backward` is `true`, then the factory calls `reset()` on the `Parser` object
9. The `Parser` object is destroyed.

	![sequence-diagrams-parserFactory-example|350](../assets/sequence-diagrams-parserFactory-example.png)

### Parallel Paths
Parallel paths are indicated using `par` frames in UML.
- parallel paths indicate a multi-threaded Java application $\implies$ unlike asynchronous, here tasks are ran on multiple parallel threads.

	![sequence-diagram-parallel-paths|200](../assets/sequence-diagram-parallel-paths.png)
#### Example
1. An existing `Logic` object calls `poll()` on an existing `CloudServer` object
2. Concurrently, the `Logic` object calls `poll()` on an existing `LocalData` object

	![sequence-diagram-parallel-paths-eg|330](../assets/sequence-diagram-parallel-paths-eg.png)
### Reference Frames
> [!note] `ref` frame
> A **reference frame** is used to allow a segment of the interaction to be omitted and shown as a separate sequence diagram.
> - help to break complicated sequence diagram into multiple parts or omit details not worth showing (i.e. abstraction) $\implies$ similar to another method call
> - somewhat like a map inset

![sequence-diagram-ref-frame|220](../assets/sequence-diagram-ref-frame.png)

- `ref` contains the abstracted method name
- `sd` contains the method name and the actual implementation of the method

#### Example
![sequence-diagram-ref-frame-eg|750](../assets/sequence-diagram-ref-frame-eg.png)


## 6.2 Architectural Diagrams
Architectural diagrams **solve** the problem of needing to:
- remember where *each functionality* lives
- **predict** what **areas** of code that a *change will affect*

Architectural diagrams are beneficial as software and teams grow. They help to answer trivial questions like:
- where does the new code belong?
- where does each part run?
- how do parts communicate?
- which parts matter the most?

> [!note] Software Architecture
> **Software Architecture** is the *set of significant decisions* about a system's organization.
> - identification of **major parts**, their *responsibilities*, *interactions* and ways in which they are deployed.
> - talks about **structures** of software systems (i.e. software elements, externally visible properties, interrelations between elements).
> - concerned with the *public side of interfaces* only; *private details* of elements (i.e. internal implementation) are **not** architectural.

#### Example $\textemdash$ Architectural Diagram for Invoice Management app
Users can create invoices, set due dates and mark invoices as paid.
![architecture-diagram-sample|100](../assets/architecture-diagram-sample.png)

Dashed arrows show a **dependency relationship** between components
- the part at the tail required the part at the head (i.e. `Ui` requires `Logic` and `Logic` requires `Storage` etc.)

> [!note] Detail Design Decisions
> **Detailed design decisions** refer to **specific choices** that a team takes relating to a **specific part**, like the number of classes in a `Logic` component, whether a user command has to be validated or which collection type holds invoices.

> [!note] Architectural Decisions
> **Architectural decisions** affect *many parts* of a system. 
> 
> They can constraint what parts can do, shapes what the system can achieve and becomes expensive to reverse once the rest of the system is built.

> [!example] Properties of Software Architecture
> - architectural and detailed design decision **differ** in **how much of the system** they affect
> <br>
> - the **boundary** between architectural and detailed design is ***not absolute***. A detailed design (or *internal*) decision can become an ==🟠architecturally significant== when it has **major effects** on other parts of the system (i.e. affects the system as a whole).
> <br>
> - **every** software system has an architecture, even if no one planned for it.
> 	- its parts will still depend on one another, but the connections could be messy and unclear.
> 	- deciding on an **architecture** provides **value** because it helps the team understand how the system's parts work together.
> <br>
> - architecture is a **shared understanding** that **changes** over time.
> 	- teams scaffolds the system architecture early as *changes can be more costly later*. However, they can change it as the requirements change as well.
> 	- An architect can lead this planning work, but the whole team who builds the system must understand the plan.
> 	- architecture is a technical decision made by the development team. Not just the project manager or the architect, whose role is mainly coordination.
> <br>
> - architecture is **more than just a diagram**, as it includes the **constraints** to work within and the **reasons for the design choices**.
$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
### Why architecture?
A useful architecture **limits the "reach" of changes** throughout the system, so changing one part often requires *minimal changes* elsewhere.
##### Example
- If we store invoices in a DB instead of a file: **main change** will just stay **within the `Storage` class** (provided the existing interface can still express what is required)
- Adding a new CLI alongside a GUI: new code belongs within `Ui`, since both have the same `Logic` still (i.e. `iP`).
- Able to test operations in `Logic` directly **without launching** the `Ui`, since logic does not depend on `Ui`
- Several developers can work on the same project at once if there are **clear component boundaries**.

Even good architecture **cannot confine changes** to one portion
- some changes require updates across several parts, since each part handles a different portion of the change (i.e. changes that affect all interfaces, `Logic` and `Storage` format).
- i.e. a new attribute is created affecting all components like an optional `priority` field affecting `Ui`, `Logic`, `Storage` and `Model`

> [!note] Quality Attributes
> **Quality Attributes** are properties of a system that decide if software is good enough for its purpose. They can be specified through Non-Functional Requirements.
> 
> | Quality Attribute | NFR                                                 |
|-------------------|-----------------------------------------------------|
| Performance       | System must respond to search request within 2 sec. |

Architecture **shapes** the system's **quality attributes**, some of which are:
- ==🟠**modifiability:**== ease of adaptation
- ==🟠**performance:**== how fast it responds
- ==🟠**reliability:**== how well it keeps working, given that something has failed
- ==🟠**security:**== resistance and protection against data misuse
- ==🟠**deployability:**== how easily new versions reach users

> [!warning] Architecture involves trade-offs  
> Improving one quality can make another worse off.
> 
> - **Splitting work across machines** can enhance scalability, but adds network delays and possible failures (reliability drops).
> - **Separating components** can keep changes contained (isolation increases), but adds interfaces to learn and maintain.

No one architecture is **best at every quality attribute**.
### Components, interfaces and dependencies
These are common concepts in architecture descriptions.

> [!note] Component
> A **component** is a major part of a system with ***one coherent responsibility***.
> - `Storage`'s job concerns persistent data $\implies \therefore$ it is a component.
> - `Invoice` class is too small to be an architectural component

$$
\begin{align}
\\\\\\\\\\\\\\
\end{align}
$$
> [!note] Interface
> **Interfaces** are agreements stating how the rest of the system may *use a component*. It's more than a list of operations as it dictates:
> - the ***data*** that operations accept and return
> - ***interactions*** that occur when operations succeed/fail
> - ***format*** and ***protocol*** of messages for reaching a component over the network.
#### Example of interface
`Storage` component can offer `Storage#saveInvoices()` and `Storage#readInvoices()` to save and read invoices from a data file.
- able to specify that a particular corrupt file causes a particular error (error handling)

> [!note] Dependency
> **Dependencies** exist when one component relies on another to do its job.
> 
> Dependencies have a direction, which is indicated by a ***dependency arrow***, which may not always mean a method call.

**Dashed arrows** show a dependency relationship between components.
- `Logic` depends on `Storage` because it cannot save files without it
- `Storage`has no dependency on `Logic` as it can be compiled/tested/understood w/o knowing that commands exist.

> [!warning] Remark: Components are not special programming constructs
> $\not\exists$ a `component` keyword. 
> 
>A component is simply a unit of code that is treated as one part with a single responsibility (i.e. a separate library, module or entirely separate program that can be reached via network).
>- In Java, this refers to a package or group of packages $+$ a type declaring what is offered.
>
>	![components-example-java|450](../assets/components-example-java.png)
>
### Different Diagrams of one system
Architecture diagrams can differ in what and how much detail is shown.
- both 4 $+$ 1 and C4 models are meant for large systems as they value-add when a system has many components in several places.

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Common Views
Some of the common views of the system include:
1. **Logical view** $\textemdash$ show major parts and which parts depend on which (i.e. dependency relations)
	- says nothing about where any of it runs

2. **Deployment view**  $\textemdash$ show *where* the parts actually run
	- i.e. Desktop invoice manager is run as one program on a computer

	![logical-deployment-view|300](../assets/logical-deployment-view.png)

> [!warning] Remark: separation of views
> Ideally, we should **keep the logical and deployment views separate** to prevent confusion.
> - i.e. Having four components in a system does not mean using four computers' resources. In fact, all four components could run on the same computer.
> 	- adding a server to allow for invoices changes the **deployment view dramatically**, but limits the changes on the logical view.
#### (A) 4 $+$ 1 view model
Organization of different kinds of architectural information, which **extends** the common view.

> [!note] 4 $+$ 1 view model
> The **4 $+$ 1 view model** describes systems using five standard views $\textemdash$ four covering system *functionality* (i.e. Logical), *code organization* (i.e. Development), *runtime processes* (i.e. Process) and *deployment* (i.e. Physical). 
> 
> The additional view uses scenarios to show how the system works in specific situations.
> 
> ![4+1_view|450](../assets/4+1_view.svg)

1. Logical View $\textemdash$ i.e. `Logic`, `Ui`, `Model` and `Storage` in `tP`.
2. Development $\textemdash$ source tree of the code (i.e. `/src`, `/test`, `/resources` etc.)
3. Process $\textemdash$ i.e. JavaFX input events, command handling, shared memory model and local file I/O (synchronous read/write)
4. Physical $\textemdash$ Java runtime running on user's computer and accessing local JSON files.
5. Scenarios $\textemdash$ i.e. `delete 4` command entered on AB3.

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
#### (B) C4 model
Provide a multi-tiered view of the static structure of an application

> [!note] C4  model
> The **C4 model** organizes diagrams of a system's static structure by level of detail, with four core level zooming in from system's surroundings to its code.
> 
> 1. ==🟠**System Context diagram**== to show the system, its users and other systems it interacts with.
> 2. ==🟠**Container diagram**== to show *system application and data stores* (a.k.a. **containers**), which are runnable apps or data stores (and not a Docker container).
> 3. ==🟠**Component diagram**== to show main components and their relationships.
> 4. (Optional Level) ==🟠**Code diagram**== to show how a given component is implemented. Can make use of UML class and sequence diagrams generated by IDEs.
> 
> ![C4-Levels|520](../assets/C4-Levels.svg)
##### Example
AB3 has component diagrams for `Ui`, `Storage`, `Logic` and `Model` (Level 3), as well as Code diagram (sequence and class diagrams), matching Level 4.

> [!warning] Remark on Architectural Models
> Neither model (4+1 or C4) contains *new diagram notation* (can just use UML or another ad-hoc notation). Rather, they are guides on **what areas or components** to show.
> - $4+1$ shows different aspects of the system.
> - C4 shows the structure at different levels of detail.

> [!tip] Usage of the Architectural Models
> Use **4+1 or C4** for large systems with many parts running in different places, where different readers need different views of the architecture.
### Reading Architecture Diagrams
There are **no universally adopted notations** for architecture diagrams, unlike UML.
- can use different shapes, colours and arrows
- relies on the reader to work out what the symbols mean (via the legend)
#### Questions to ask (when reading)
1. What *view* is this? $\textemdash$ code organization, deployment etc.
2. What are the **major parts**?
3. What is each part responsible for? $\textemdash$ names, labels and text help us determine this
4. What do the **relationships** mean? $\textemdash$ follow direction, use legend to find out the meaning (i.e. dependency, sequencing etc.)
$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
### Multi-level design
We can show the design of the entire system in one place, but this is not possible for bigger systems.
- need to show design of large systems at **multiple levels.**
#### Address Book Diagrams
Better to have the AB3 diagram (high + low levels) as compared to the below (AB2).
![AB2-archi-diagram|550](../assets/AB2-archi-diagram.png)
##### Architecture of high-level component interactions vs sub-components interactions

| ![AB3-archi-diagram\|250](../assets/AB3-archi-diagram.png) | ![AB3-UI\|700](../assets/AB3-UI.png) |
| ---------------------------------------------------------- | ------------------------------------ |

> [!warning] AI's impact on Architecture Diagrams 
> AI makes diagrams easier to produce, but **more important** to **check**.
> - Agents can draft/update diagrams from code, so drawing boxes and arrows by hand matters less.
> - But AI may pick the **wrong view**, show **too much detail**, or confuse **current code structure with intended architecture**.
> 	- devs must still choose the right view/detail level and verify that diagrams are accurate.

## 6.3 Logging

> [!note] Logging
> **Logging** is the deliberate recording of certain information during program execution for future reference.
> - logs are written typically to files and can be also stored in databases and remote servers.
>

$$
\begin{align}
\\
\end{align}
$$
> [!tip] Uses of Logging and Analogy   
> **Logging** is useful for *troubleshooting problems*. A good logging system records some system information regularly.
> - log files can ==🔴indicate what went wrong== and ==🔴actions to take== to prevent problems from reoccurring (i.e. help to understand what went wrong after the fact).
> - log files are like the ***black box*** of a plane

### Overview
![java-logging-api-architecture|300](../assets/java-logging-api-architecture.png)

1. All logging is done via `Logger` instances.
2. `Logger`s gather data to be logged into a `LogRecord`, which is then forwarded to `Handler`.
3. `Handler` determines what to do with `LogRecord`s (i.e. written to file on disk or sent over network to a storage system)
	- `Handler` or `Logger` can pass `LogRecord` through `Filter` to determine if it should be forwarded or not.
	- `Handler` can use `Formatter` to format `LogRecord`s
#### Log Level
 - log level is an **`integer`** determining the *importance of a message* (i.e. SEVERE, WARNING, INFO, CONFIG, FINE, FINER, FINEST). Higher number $=$ more important
- `Logger` can have a **minimum log level** set on it, which determines if it gets forwarded.
	- e.g. setting the level to `WARNING` **keeps `WARNING` and `SEVERE`**, but *drops `INFO`* and everything below it (lower severity = lower number), such that those messages are **not written** to the log.
#### Hierarchy of `Logger`s
- `Logger`s further down the hierarchy will forward messages to ancestors above it.
- Log levels and messages can be filtered, switched on/off for branches of the hierarchy as required.
#### `LogManager`
Holds the `Logger` hierarchy, with the global logging configuration (typically stored in a file).
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### Implementing Logging
Most programming environments come with logging systems that allow sophisticated forms of logging.
- features include ability to enable/disable logs, as well as changing logging intensity (amount of info to record).
- we can use Java's in-built logging API inside `java.util.logging` package. Note that there are other popular logging APIs like Log4J, SLF4J, LogBack etc.

To use it we need to:
1. Import the relevant Java package
	```java
	import java.util.logging.Level;
	import java.util.logging.Logger;
	```

2. Create a new `Logger` in each class that needs to log
	- instance is typically `static final` so that all instances of the class can use it.
	- typical to use class name $+$ package name as a name for the logger
	```java
	private static Logger logger = Logger.getLogger(<ClassName>.class.getName());
	```

3. Use the `Logger` as required using the various levels
	- In the below example, `Level.INFO` refers to an informational message, `Level.WARNING` refers to a warning message and `Level.SEVERE` refers to a critical message
	- can also optionally use `logger.entering(...)` and `logger.exiting(...)` to track method entrance and exit
	```java
	// log a message at INFO level
	logger.log(Level.INFO, "going to start processing");
	
	processInput();
	
	if (error) {
	    // log a message at WARNING level
	    logger.log(Level.WARNING, "processing error", ex);
	}
	
	try{
		//... something that can throw an exception
	} catch (Exception e) {
		logger.log(Level.SEVERE, "Error doing XYZ", e);
	}
	
	logger.log(Level.INFO, "end of processing");
	```

### `Logger`
`java.util.logging.Logger` is the **main access point** to the in-built logging API.
- `getLogger()` is a factory method for passing in the name of the `Logger`
- can use `getName()` to retrieve the name that was set.

#### `log()` methods
- group of methods to log a message at a certain log level, which is passed in as a parameter.
- able to use one of the level constants such as `Level.SEVERE` and take other object parameters

```java
logger.log(Level.SEVERE, "Hello logging: {0} ", "P1");
```

Output:
```bash
08-01-2012 14:45:12 logging.LoggingExamples main
SEVERE: Hello logging: P1
```
$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
#### Handlers
Each Logger object has access to *several handlers*, which **receives the log message** and **exports it** to a certain target.
- can add handlers with `logger.addHandler()`
- We can also have an array of different types of handlers, i.e. `Handler[] handlers = logger.getHandlers()`
- handlers can be turned off with the `setLevel(Level.OFF)` method and turned on with just `setLevel()`, i.e. with no arguments passed.

Loggers which have levels of `INFO` and above will be automatically written to the console.

> [!example] Examples of handlers
> 1. `ConsoleHandler`: write log message to console.
> 2. `FileHandler`: write log message to a file.
#### Formatter
The output of each handler can be configured using a formatter.
> [!example] Examples of formatters
> 1. `SimpleFormatter`: generates all messages as text.
> 2. `XMLFormatter`: generates XML output of logs.
> 3. Defining one's own formatter
> ```java
> import java.util.logging.Handler;
> import java.util.logging.Formatter;
> import java.util.logging.LogRecord;
> 
> class myFormatter extends Formatter {
> 	public String format(LogRecord record) {
> 		// implementation
> 	}
> 	
> 	public getHead(Handler handler) {
> 		// implementation
> 	}
> }
> ```

## 6.4 Debugging
> [!note] Debugging
> **Debugging** is the process of ***finding the cause*** of and then ***fixing*** a known problem in a program. The difficulty is usually in the diagnosis, rather than the correction.
### Terminology
> [!note] Mistakes
> **Mistakes** are the human/AI act that started the known problem.

> [!note] Defects
> **Defects** are the *resulting errors* in the software.
> - what is commonly referred to as a bug
> - usually in code or from a configuration, data from a previous version, dependencies or wrong requirement(s).

> [!note] Infection
> An **infection** is the resulting error in the program state at runtime.
> - when the defective line executes, some variable holds a wrong value.
> - it can spread or propagate: one wrong variable can cause another variable to have a wrong value too.
> 	- becomes a failure only when it *propagates out* to something **observable**
> 	- possible for defect to stay unnoticed too if it does not propagate..

> [!note] Failure
> A **failure** is the visible wrong behaviour.
> - i.e. result emitted, program crash

These **form a chain**. 

The **biggest part** of debugging is searching for the defect from the observed failure.
- chain makes it hard to find defect, which infects the state only when the line executes.

![debugging-terminology-chain|550](../assets/debugging-terminology-chain.svg)

#### Example
Original Code
```java
class Cart {
    private final List<Item> items = new ArrayList<>();

	// add method ...

    List<Item> getItems() {
        return items;
    }

    int computeTotal() {
        int total = 0;
        List<Item> pending = getItems();
        while (!pending.isEmpty()) {
            total += pending.remove(0).price();
        }
        return total;
    }
}
```

**Intended contracts**
Computing a total must not change the cart, and `getItems()` lets callers read the items without owning the list.
- **_Mistake_**: the programmer assumed `getItems()` hands back a copy.
- **_Defect_**: `getItems()` hands out the live internal list, which `computeTotal()` then empties $\textemdash$ breaking both contracts at once.
- **_Infection_**: after `computeTotal()` returns, the cart's own `items` list is empty.
- **_Failure_**: the next attempt to display the cart **shows nothing**.

$$
\begin{align}
\\\\\\\\\\\\\\
\end{align}
$$
##### Possible Solutions
**Option 1: Make `getItems()` return a copy**
```java
List<Item> getItems() {
    return new ArrayList<>(items);
}
```

**Option 2: Make `computeTotal()` not mutate the `items` list**
```java
int computeTotal() {
    int total = 0;
    for (Item item : getItems()) {
        total += item.price();
    }
    return total;
}
```
### Difficulties in debugging
1. **Distance** between *defect and failure* $\textemdash$ focusing only on code around area indicated by error message may not yield results.
2. **Not possible** to inspect everything $\textemdash$ can only look at a small part of running state of programs (very time consuming otherwise).
3. Mental model of the code is wrong $\textemdash$ debugging while holding pre-existing incorrect assumptions can reproduce *blind spots*. 
	- debugging needs to be driven by evidence from running the program, in addition to reasoning.

> [!tip] How to not debug programs ❌
> When debugging programs, we should produce information instead of just producing activity (which the following do not do).
> 1. **Stare and hope** (for the bug to reveal itself) $\textemdash$ inspection of code, but not the state
> 2. **Shotgun debugging** $\textemdash$ just blindly changing whichever looks suspicious and rerunning to hope it works $\implies$ doesn't confirm or eliminate explanation as to why $\exists$ a failure.
> 3. **Fixing the symptom instead of the cause** $\textemdash$ failure is gone, but defect still stays.
> 	- i.e. wrapping crash using empty `catch` without addressing the root issue causing the crash
> 4. **Not documenting** what one has tried.

Adding print statements is ok for diagnosis, but it is often not enough to tackle non-trivial bugs.
### Debugging Steps: TRAFFIC
TRAFFIC is the mnemonic for the debugging process by Andreas Zeller.
- TRAFFIC is a **map**, not a mandatory sequence $\textemdash$ tasks can be reordered, and steps 4-6 (FFI) often loop before landing on the cause
- The most common mistake is jumping straight to C (Step 7)

> [!tip] Scientific Debugging*
> TRAFFIC is the **scientific method** applied to a program: unexplained phenomenon $\rightarrow$ proposed explanation $\rightarrow$ test.
> - **Observe** $\textemdash$ collect the input, expected result, actual result and state already inspected.
> - **Hypothesize** $\textemdash$ propose a specific, testable explanation (e.g. "`items` is empty when `computeTotal()` returns").
> - **Predict** $\textemdash$ state what you would see if the hypothesis is true, and if it is false.
> - **Experiment** $\textemdash$ run the *smallest probe* that tells the two apart (breakpoint, assertion, targeted print).
> - **Conclude** $\textemdash$ **reject** the hypothesis or **record it as supported**; stop only when the explanation accounts for the **whole** failure.
$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
##### Sample Debugging log
Good record keeping is part of the scientific method $\textemdash$ logs of **hypothesis**, **prediction** *of behaviour*, **observation** and **conclusion**.

![sample-debugging-log|500](../assets/sample-debugging-log.png)

Note: Rejecting Hypothesis 1 is what is suggested by hypothesis 2.

> [!quote] Debugging fatigue
> Debugging is **harder** when you’re tired because it takes focus to keep track of how the program works.
#### 1. Track
State what the **correct behaviour** is and **why** it is such.
- need to justify why the behaviour is correct or risk searching in code that was actually correct.
- **record the problem somewhere durable** (i.e. use an *issue/ticket*), not just in your head.
- "for this case, `XYZ` is the exact result expected".
- ⚠️ sometimes the fault is with the **test** written and not the SUT under investigation $\implies$ should check both!
#### 2. Reproduce (the failure)
**Reliable reproduction** makes the experiment **cheap** and serves as a way to confirm that *later fix worked*.
- recreate everything that the failure depends on (i.e. input data, program version, environment and config, sequence of actions etc.)

We can still investigate a failure despite not being able to reproduce it.
- examine evidence left behind, differences between runs that failed and succeeded.
- immediate goal is to make the failure **more *observable* or *frequent***.

#### 3. Automate and simplify
**Automate** reproduction of failure as a test case asap.
- make it a command that can be ran on demand
- this can become a regression test once a fix is derived.

**Simplifying** allows us to shrink the search space in the code for the defect.
- every element removed while failure still persists eliminates a whole category of possible causes.
- ==🟠***shrinking the input space:***== keep cutting input space in half and test each half (kind of like binary search). Sometimes halving search space doesn't work as failure needs two elements that were separated.
- ==🟠***simplify the code path***:== strip away unrelated features, config and method calls until only the failing core remains.
#### 4. Find origins
Origins are place where the state could have first gone wrong.
- state is correct before and wrong after it.

**==Reason backwards from wrong value:==** ask the statements causing the failure and tracing the statements that produce their inputs.
- **backward slicing:** following data and control dependencies backwards $\implies$ narrows candidates down

**==Rubber duck debugging:==** explaining the code to someone, AI or inanimate object
- forces one to state assumptions taken for granted and identify wrong assumptions

$$
\begin{align}
\\
\end{align}
$$
**==Read the existing evidence==** before generating defect candidates.
- i.e. exception message (failing expression), stack trace (method calls leading there) or diffs (what has changed)
#### 5. Focus
Order in which we check candidate origins determines how long the search takes.
- Prioritize **recently changed code** to stable code, written code to library code and library code to compiler / OS.
- Hypothesize about the chosen origin before checking: makes debugging more systematic and narrowed-down.
#### 6. Isolate
Running **one check** (at a time), then *discarding that part of the search space that is ruled out* and repeating until we find the root issue.
- binary search over the execution of the program to find where state **infections** occur.

- binary search over versions to find when code used to work. Use the **`git bisect` tool** to check the *history* rather than the code.
	- works best for self-contained commits
	- a.k.a. diff debugging

- swap a suspect component that one is trusted (somewhat like stub idea).

- change *one thing at a time* so that we can narrow down where the infection is.

- *record conclusions*, then start the next turn of the loop.

> [!tip] Making bugs easier to find
> Easier to have bugs that "announce themselves".
> - **fail fast:** check preconditions and invariants on entry to methods
> - **keep scopes small**
> - **prefer immutability**: value cannot be changed cannot be changed incorrectly
> - **develop incrementally and test as you go**
> - **use pre-existing static checks** $\textemdash$ compiler warnings, linters, `@Override`, generics and `final`
> - **Log at component boundaries** so that failures reported from the field arrive with context attached.
#### 7. Correct

> [!example] Principles of Correcting / Fixing Bugs
> 1. Don't settle on a fix until the whole **failure is explainable**.
> 	- actual fixes require an account to explain each observed behaviour $\implies$ if you can't explain why a fix works, it might not actually be fixed.
> 	- good to predict what will happen when the change is implemented, then verify the prediction.
> 	- still fine to make temporary changes as experiments.
> <br>
> 2. **Fix** the **cause**, not the infection nor the failure.
> 	- "handling" the failure by using exception handling removes the symptom but leaves the cause.
> 	- consider whether the issue is a coding error (code that does not perform as intended) or a design error (intention itself is wrong), which require different solutions
> <br>
> 3. Sometimes there is **more than one way** to fix something and we can decide on which.
> 	- choose based on purposes and not which is fastest or easiest to implement $\implies$ ensures you avoid messing up the rest of the system

Once a candidate fix surfaces, we can:
- **look for defect relatives** (i.e. sibling classes, copy-pasted code etc.)
- **verify against failure reproduction**, then run the full test suite
- add a **regression test** that fails before the fix and passes after it
- **remove temporary probes** (i.e. `print()` statements, leftover breakpoints, commented-out experiments etc.)
- **commit the fix on its own** and don't include unrelated clean-up so that the history is bisectable.
### Debugging Tools
> [!note] Probe
> Every way of looking inside a running program **is** a **probe** $\textemdash$ a means of answering one specific question about the program's state.
#### Probe Examples
1. ==🟡**print statements**==, which are the easiest to start with but most expensive to iterate with.
	- easiest to insert, but each needs an edit-run-build cycle
	- guessing where the bug may be (which may require a few iterations to identify the defect site)
	- edits are chances to insert fresh defects

2. **==🟡Logging==**, which is the disciplined and permanent form of printing
	- they are levelled and filterable
	- log statements stay in the code always

3. **==🟡assertions==** are probes that check themselves
	- assertion states what should be the case and fail when it is not $\implies$ turns silent infection into a loud, located failure
	- Java's `assert` needs assertions enabled in the **run configuration** (i.e. in `build.gradle`). This is unlike JUnit assert that is always run during testing.

4. **==🟡debugger==**, which attaches itself to running programs and can be used to answer questions interactively w/o changing the code.

> [!quote] When to use each?
> - reproducible and local $\implies$ **debugger**
> - needs to survive production $\implies$ **logging**
> - want to catch problem at the *origin* $\implies$ **assertions**
#### Using a Debugger
Enables one to **pause** a running program, **inspect** and **control** it without modifying the code.
- works from **outside** the program as a **separate process** $\textemdash$ it launches or attaches to the program, then asks the OS/JVM to pause it; your code stays untouched.
- IDEs like IntelliJ bundle a debugger, while there are **standalone** debuggers like `jdb`.
##### Breakpoints
Determines where programs pause. Should be set **before** the suspected region (so can observe before and after state).
- **line breakpoints:** pause on reaching a specific line
- **conditional breakpoint:** pause when a certain condition holds (which can be set)
- **exception breakpoint:** pause when exception is thrown, before stack unwinds and discards the state that one needs to examine
- **field watchpoint:** pause when field's value changes (**not** at a location) $\implies$ good for when attributes are reassigned.
##### Stepping commands
Determines how execution advances
- **step over:** runs the next line including any call as one step
- **step into:** enters the method being called
- **step out:** finishes the current method and pauses at the next line after the method call in the caller
- **run to cursor:** continue to chosen line
- **resume:** continue until the *next breakpoint* or the program ends
$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
##### Inspection views
Tells us the state of the program.
- **call stack:** shows how execution has reached this point. Selecting stack frames reveals that method's variables.
- **variable view:** shows variables currently in scope and *watchers* track a chosen expression as we debug.
- **evaluate expression:** runs arbitrary code at the paused point.
	- can use to test hypotheses without editing or rerunning, but actually runs the call $\implies$ can potentially change program state.

> [!example] Debugging the Cart Example
> ```java
> class Cart {
>     private final List<Item> items = new ArrayList<>();
>
> 	// doesn't modify items list?
>     void add(Item item) { 
> 	    items.add(item); 
>     }
>
>     List<Item> getItems() { 
> 	    return items; 
> 	}
>
>     int computeTotal() {
>         int total = 0;
>         List<Item> pending = getItems();
>         while (!pending.isEmpty()) {
>             total += pending.remove(0).price();
>         }
>         return total;
>     }
> }
> ```
> 1. Set a **line breakpoint** on `total += pending.remove(0).price();`, then add three items and call `computeTotal()`.
> 2. At the first pause, the **variables view** shows `pending` holding all three items $\textemdash$ nothing looks wrong yet.
> 3. **Evaluate expression** `pending == items` $\rightarrow$ `true` $\textemdash$ that is the diagnosis: the list being emptied is the cart's own.
> 4. The **call stack** shows `computeTotal()` called from the display code, so the frame where the failure surfaces is not the frame the defect is in.
> 5. **Resume** and watch `items.size()` fall in the variables view as the loop runs.
>
> A field watchpoint on `items` **would not help**: it is assigned once at declaration, so it fires at the point of construction and not for the `remove(0)` call. A watchpoint catches a field being **reassigned**, not the object it points to being **modified**.

> [!warning] Remark: reliability of AI
> AI assistants are **useful** for some parts of debugging and **unreliable** for others.
> - good for explaining unfamiliar errors, inspecting unfamiliar code and proposing candidate hypotheses and serving as a rubber duck,
> - not good for diagnosing defect that they cannot run (static analysis) and they will produce confident but incorrect explanations
>   
> **Systematic method of debugging:** treat AI suggestions as a hypothesis and verify it against the running program by oneself.
> - circumvent the instance where agents give wrong diagnosis or change code until the symptom disappears without finding and fixing the cause.
> - need good debugging skills as there will be more code that one does not write.

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
#### Reading Stack Traces
Stack traces are precise reports of where a program failed and the call path leading there.

Read them in order:
1. **exception type** and **message** $\textemdash$ frequently name the problem outright.
2. **topmost** stack frame in your code $\textemdash$ where the failure surfaced.
3. **chain of callers** beneath it $\textemdash$ shows how execution arrived there (usually the cause is further down the call stack). 


> [!tip] Wrapped Exceptions
> For *wrapped exceptions*, read the `Caused by:` chain from bottom up.

![common-exception-list-java|550](../assets/common-exception-list-java.png)

## 6.5 Intermediate IDE Features
IDE features help one to write code matter less now (i.e. autocompletion, code snippets and shortcuts save less time once we use agents)

Features that help one to read and check code matter more (i.e. jumping to definition, finding instances and reading a diff before accepting it)
- IDE increasingly becomes a place of inspecting code $\implies$ navigation and debugging features are worth learning well
### Debugging
Need to **start program in debug mode** after setting a breakpoint.

Can use add watch to keep track of variables or expressions that can be evaluated.

![week6-tutorial-task|800](../assets/week6-tutorial-task.png)
$$
\begin{align}
\\
\end{align}
$$
#### Setting conditional breakpoint
Right click an existing breakpoint and then set a condition
- use `.equals(<expression>)` for strings

![week6-tutorial-task-2|550](../assets/week6-tutorial-task-2.png)
### Navigation and Shortcuts in Intellij
Navigation via navigation bar and tool windows.
- breadcrumb trail can be used or disabled where necessary

Can use `Ctrl-Shift-E` to bring up recent locations.
Can use `Ctrl-N` to search classes and `Shift-Ctrl-Alt-N` to search for methods
Use `Shift` twice to bring up all search menu.

Navigate to previous location using `Ctrl-Alt-Left Arrow`.

Navigating between tests and methods they are testing using `Ctrl-Shift-T`



