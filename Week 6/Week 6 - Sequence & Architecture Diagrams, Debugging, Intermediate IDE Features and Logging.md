## 6.1 Sequence Diagrams

> [!note] Sequence Diagrams
> **Sequence Diagrams** model the interactions between various entities in a system, with respect to a *specific scenario*.
> - useful to model scenarios to *verify that the design of internal interactions* **meet** the expected outcomes.
> - used to model behaviours and **not** structures.
### Use cases
- model how system components interact (with each other) to respond to a certain user action.
- model how objects in a component interact to respond to a method received from another component.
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
\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Erroneous Notations
1. **Activation bar is too long**
	- activation bar of method cannot start before method arrives 
	- activation bar of method cannot end after it returns (saying the method continues execution after it returns)

	![activationBarTooLong|375](../assets/activationBarTooLong.png)


2. **Broken activation bar**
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

$$
\begin{align}
\\\\
\end{align}
$$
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

### Self-invocation
We can show an object calling its own method as follows.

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

$$
\begin{align}
\\\\
\end{align}
$$
### Alternative Paths
UML uses `alt` frames to indicate alternative paths.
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
UML uses `opt` frames to indicate optional paths.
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
> A reference frame is used to allow a segment of the interaction to be omitted and shown as a separate sequence diagram.
> - help to break complicated sequence diagram into multiple parts or omit details not worth showing (i.e. abstraction) $\implies$ similar to another method call
> - somewhat like a map inset

![sequence-diagram-ref-frame|220](../assets/sequence-diagram-ref-frame.png)

- `ref` contains the abstracted method name
- `sd` contains the method name and the actual implementation of the method

#### Example
![sequence-diagram-ref-frame-eg|750](../assets/sequence-diagram-ref-frame-eg.png)


## 6.2 Architectural Diagrams
Architectural diagrams solve the problem of needing to:
- remember where each functionality lives
- predict what areas of code that a change will affect

Architectural diagrams are beneficial as software and teams grow. They help to answer trivial questions like:
- where does the new code belong?
- where does each part run?
- how do parts communicate?
- which parts matter the most?

> [!note] Software Architecture
> **Software Architecture** is the set of significant decisions about a system's organization.
> - identification of major parts, their responsibilities, interactions and ways in which they are deployed.
> - talks about structures of systems (i.e. software elements, externally visible properties, interrelations between elements).
> - concerned with public interfaces and private details of elements (not concerned with internal implementation details).

#### Example $\textemdash$ Architectural Diagram for Invoice Management app
Users can create invoices, set due dates and mark invoices as paid.
![architecture-diagram-sample|100](../assets/architecture-diagram-sample.png)

Dashed arrows show a dependency relationship between components
- the part at the tail required the part at the head (i.e. `Ui` requires `Logic` and `Logic` requires `Storage` etc.)

> [!example] Properties of Architectural Diagrams
> - architectural description deliberately leaves out the details of each part (i.e. doesn't say how many classes inside the `Logic` component or how commands are validated)
> <br>
> - architecture and detailed design differ in how far a decision reaches
> 	- architecture decision: constraints what parts can do and the qualities the system can achieve
> 	- detailed design: how many classes a component uses
> <br>
> - boundary between architectural and detailed design is not absolute
> 	- internal choice becomes architecturally significant when it affects the rest of the system
> <br>
> - every software system has an architecture, even if not deliberately designed.
> 	- deciding on an architecture provides value because the team can understand and reason about it.
> <br>
> - architecture is a shared and evolving technical understanding.
> 	- if archi is determined early, then decisions are expensive to reverse as project progresses, but they can test it against real requirements
> 	- it is possible that one person is appointed an architect, but everyone building the system needs to understand it
> <br>
> - architecture is more than a diagram, as it shows the constraints that everyone must work within and the *reasons for those choices*
### Why architecture?
Useful architecture **limits the "reach" of changes** throughout the system.
###### Example
- If we store invoices in a DB instead of a file: main change will just stay within the `Storage` class (provided the existing interface can still express what is required)
- Adding a new GUI alongside a GUI: new code belongs within `Ui`, since both have the same `Logic`.
- Able to test operations in `Logic` directly without launching the `Ui`, since logic does not depend on `Ui`
- Can have several developers work on the project at once.

Architecture **does not restrain** the spread of **every change**
- some changes cross several responsibilities (i.e. changes that affects all the interfaces, logic and storage format)
- i.e. a new property is created affecting all components like an optional `priority` field affecting `Ui`, `Logic`, `Storage` and `Model`

Architecture **shapes** the system's **quality attributes** (i.e. the properties determining whether the software is good enough for its intended purpose)
- **modifiability:** ease of adaptation
- **performance:** how fast it responds
- **reliability:** how well it keeps working, given that something has failed
- **security:** resistance and protection against data misuse
- **deployability:** how easier new versions reach users

No one architecture is best at every attribute.

### Components, interfaces and dependencies
These are common concepts in architecture descriptions.

> [!note] Component
> A **component** is a major part of a system with ***one coherent responsibility***.
> - `Storage`'s job concerns persistent data $\implies \therefore$ it is a component.
> - `Invoice` class is too small to be an architectural component


> [!note] Interface
> **Interfaces** are agreements stating how the rest of the system may *use a component*. More than a list of operations as it dictates:
> - the data that operations accept and return
> - interactions that occur when operation succeed/fail
> - format and protocol of messages for reaching a component over the network.
#### Example of interface
`Storage#saveInvoices()` and `Storage#readInvoices()` to save and read invoices from a data file.
- able to specify that a particular corrupt file causes a particular error (error handling)


> [!note] Dependency
> **Dependencies** exist when one component relies on another to do its job.
> 
> Dependencies have a direction, which is indicated by a ****dependency arrow***.
> - dependency arrows don't necessarily mean a method call.

Dashed arrows show a dependency relationship between components.
- `Logic` depends on `Storage` because it cannot save files without it
- `Storage`has no dependency on `Logic` as it can be compiled/tested/understood w/o knowing that commands exist.

> [!warning] Remark: Components are not special programming constructs
> $\not\exists$ a `component` keyword. 
> 
>A component is simply a unit of code that is treated as one part with a single responsibility (i.e. a separate library, module or entirely separate program that can be reached via network).
>- In Java, this refers to a package or group of packages $+$ a type declaring what is offered.
>
>	![components-example-java](../assets/components-example-java.png)
>
### Different Diagrams of one system
Architecture diagrams can differ in what and how much detail is shown.
- both 4 $+$1 and C4 models are meant for large systems as they value-add when a system has many components in several places.

Some of the common views of the system include:
1. Logical view $\textemdash$ show major parts and which parts depend on which (i.e. dependency relations)
	- says nothing about where any of it runs

2. Deployment view  $\textemdash$ show *where* the parts actually run
	- i.e. Desktop invoice manager is ran inside on program on a computer

	![logical-deployment-view|270](../assets/logical-deployment-view.png)

> [!warning] Remark: separation of views
> Ideally, we should keep the views separate to prevent confusion.
> - system has four components vs system runs on four computers (logical vs deployment)
#### (A) 4 $+$ 1 view model
Organization of different kinds of architectural information.

> [!note] 4 $+$ 1 view model
> The **4 $+$ 1 view model** describes systems using five standard views $\textemdash$ four covering system functionality, runtime processes, code organization and deployment. 
> 
> The additional view uses scenarios to show how the system works in specific situations.
> 
> ![4+1_view|400](../assets/4+1_view.svg)

#### (B) C4 model
Provide a multi-tiered view of the static structure of an application

> [!note] C4  model
> The **C4 model** organizes diagrams of a system's static structure by level of detail, with four core level zooming in from system's surroundings to its code.
> 
> 1. **Context diagram** to show the system, its users and other systems interacted with.
> 2. **Container diagram** to show **system application and data stores** (a.k.a. containers).
> 3. **Component diagram** to show main components and their relationships.
> 4. (Optional) **Code diagram** to show how a given component is implemented. Can make use of UML class and sequence diagrams generated by IDEs.
> 
> ![C4-Levels|520](../assets/C4-Levels.svg)
### Reading Architecture Diagrams
There are no universally adopted notations for architecture diagrams, unlike UML.
- can use different shapes, colours and errors
- relies on the reader to work out what the symbols mean (via the legend)

#### Questions to ask (when reading)
1. What view is this? $\textemdash$ code organization, deployment etc.
2. What are the major parts?
3. What is each part responsible for? $\textemdash$ names, labels and text help us determine this
4. What do the relationships mean? $\textemdash$ follow direction, use legend to find out the meaning (i.e. dependency, sequencing etc.)
### Multi-level design
We can show the design of the entire system in one place, but this is not possible for bigger systems.
- need to show design of large systems at **multiple levels.**

#### Address Book Diagrams
Better to have the AB3 diagram (high + low levels) as compared to the below (AB2).
![AB2-archi-diagram|550](../assets/AB2-archi-diagram.png)

| ![AB3-archi-diagram\|250](../assets/AB3-archi-diagram.png) | ![AB3-UI\|700](../assets/AB3-UI.png) |
| ---------------------------------------------------------- | ------------------------------------ |

## 6.3 Debugging
> [!note] Debugging
> Debugging is the process of **finding the cause** of and then **fixing** a known problem in a program.
### Terminology
**Mistakes** are the human/AI act that started the known problem.

**Defects** are the resulting error in the software.
- what is commonly referred to as a bug
- usually in code or from a configuration, data from a previous version, dependencies or wrong requirement(s).

An **infection** is the resulting error in the program state at runtime.
- when defective line executes, some variable holds a wrong value.
- can spread or propagate: one wrong variable can cause another variable to have a wrong value too.
	- becomes a failure only when it propagates out to something **observable**
- possible for defect to stay unnoticed

A **failure** is the visible wrong behaviour.
- result emitted
- program crash

They **form a chain**. 

The **biggest part** of debugging is searching for the defect from the observed failure.
- chain makes it hard to find defect, which infects the state only when the line executes.

![debugging-terminology-chain|550](../assets/debugging-terminology-chain.svg)

#### Example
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
- _Mistake_: the programmer assumed `getItems()` hands back a copy.
- _Defect_: `getItems()` hands out the live internal list, which `computeTotal()` then empties $\textemdash$ breaking both contracts at once.
- _Infection_: after `computeTotal()` returns, the cart's own `items` list is empty.
- _Failure_: the next attempt to display the cart **shows nothing**.
### Difficulties in debugging
1. Distance between defect and failure $\textemdash$ focusing only on code around area indicated by error message may not yield results.
2. Not possible to inspect everything $\textemdash$ can only look at a small part of running state of programs
3. Mental model of the code is wrong $\textemdash$ debugging while holding pre-existing incorrect assumptions can reproduce blind spots. 
	- debugging needs to be driven by evidence from running the program, in addition to reasoning.

> [!tip] How to not debug programs
> When debugging programs, we should produce information instead of just producing activity (which the following do not do).
> 1. **Stare and hope** (for the bug to reveal itself) $\textemdash$ inspection of code, but not the state
> 2. **Shortgun debugging** $\textemdash$ just blindly changing whichever looks suspicious and rerunning to hope it works $\implies$ doesn't confirm or eliminate explanation as to why $\exists$ a failure.
> 3. **Fixing the symptom instead of the cause** $\textemdash$ failure is gone, but defect still stays.
> 	- i.e. wrapping crash using empty `catch` without addressing the root issue causing the crash
> 4. **Not documenting** what one has tried.

Adding print statements is ok for diagnosis, but it is not often not enough to tackle non-trivial bugs.
### Debugging Steps


