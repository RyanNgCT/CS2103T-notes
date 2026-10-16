## 9.1 Conceptual Class Diagrams (OODMs)
Analytical process for identifying objects and classes is recognized as one of the most difficult areas of object-oriented development.
- OOP believes in structuring the solution to match entities and objects in the real world.

> [!note] Domain Modeling
> **Domain Modeling** refers to modeling the *problem domain*, including the relevant information required to be examined to understand a problem in the real world.
> - knowledge of the problem itself is the problem domain.
> - useful for understanding the problem domain and therefore the success of the project.
### How-to: domain modeling?
It can be done using:
- **domain-specific modeling notation**, provided this exists (i.e. modeling banking workflows using elements to represent loans, accounts, transactions etc.).
- **general-purpose modeling notation** such as **UML** (i.e. using UML activity diagram for modeling loan application workflows).
- other general-purpose notations (i.e. org chart to model organizational employee hierarchies).

> [!note] Conceptual Class Diagrams
> **Conceptual Class Diagrams** capture the class structures that exist in the problem domain.
> - are a might lighter version of class diagrams
> - a.k.a. OO domain models (or OODMs)

CCDs are only one of the many types of domain model for modeling OOP problems.

CCD/OODMs are the **structure** that **support certain behaviours** indicated by the *association labels*.
#### Example: CCD of snakes and ladders
- Played by two or more `Player`s using a `Board` and a `Die` 
- The `Board` has a number `Snake`s and `Ladder`s.
- `Board` has 100 `Square`s each marked `1` to `100`.
- Each `Player` owns a `Piece`, which can be moved from one square to another.
- `Player`s take `Turn`s to throw the die (even something conceptual like a `Turn` is modelled as a class).

![ccd-snakes-and-ladders|400](../assets/ccd-snakes-and-ladders.png)

> [!example] Properties of Conceptual Class Diagrams
> 1. CCDs **==🟡model the solution==** and **do not contain solution-specific classes** (i.e. classes $\in \text{Solution Domain}, \not\in \text{Problem Domain}$) $\implies$ are about the problem domain.
> 	- i.e. `DatabaseConnection` can appear in a class diagram, but not in a CCD since it is related to the solution but is not an entity in the problem domain.
> 	- *Class Diagrams* are about the *solution domain*.
> <br>
> 2. CCDs **represent the class structure of the problem domain** and *not their behaviour*.
> 	   - similar to class diagrams.
> 	   - to show behaviour, use sequence diagrams.
> <br>
> 3. CCD notation is a **subset of class diagram notation** that *omits methods and navigability*.
> 	- navigability and methods are considered to be part of the solution
> 	- we only concern ourselves with entities, attributes and connections.

Any class within an OODM should be something within the problem domain.
- A university's OODM can consist of `Student`, `Grade` and `AcademicMentor`.
- But a `StudentArrayList` is more likely to be found in the solution domain that one may build to solve the problem.
## 9.2 Activity Diagrams
> [!note] Workflows
> **Workflows** involved in software projects define the flow in which a process or set of tasks is executed.
> 
> Understanding workflows is *important* for the success of software projects.

Software needs to take into account workflows for various tasks in the real-world.
- i.e. handling insurance claims for an insurance companies.

> [!note] Activity Diagram
> **UML Activity Diagrams (AD)** can model workflows. They are the UML equivalent of flow charts.
> 
> An activity diagram captures an activity through its *actions* and *control flows* (that it is composed of).
> - allows us to understand and record workflows.
> 
> ![activity-diagram-sample|370](../assets/activity-diagram-sample.svg)

> [!note] Action
> An **action** is a *single step* in an activity diagram that is shown as a rectangle with **rounded corners**.
> - rounded boxes

### Linear Paths
> [!note] Control Flow
> **Control Flow** shows the flow of control from one action to the next. This is done by drawing a line with an arrowhead to indicate direction of flow.
> - there is a slight different between the start and end nodes, which represent the start and end of activity respectively.
>   
> ![control-flow-linear-path|180](../assets/control-flow-linear-path.png)

**Example:** bus
![activity-diagram-linear-path|350](../assets/activity-diagram-linear-path.png)

#### Rules
1. Start and end arrow heads need to be in the correct order.
2. Action boxes should have **rounded corners**.
3. There should not be any double-headed arrows, since a flow is sequential.

### Alternative Paths
We can have more than two paths, with each path having a Predicate or Condition.
> [!note] Branch Node; End Node
> A **branch node** shows the start of alternative paths.
> 
> A **merge node** shows the end of alternative paths.

Both branch and merge nodes are **diamond shapes**. 

> [!note] Guard Condition
> A **guard condition** is a boolean condition that *should be true* for execution to take that particular path.
> - ==🟡**exactly one of the guard conditions** should be **true**== and must be taken at a given branch node.
>   
> ![guard-condition-alt-paths|350](../assets/guard-condition-alt-paths.png)

There cannot be a case where multiple or none are true, as the workflow will get stuck as a result.

Guard conditions must be in **[square brackets]**.

**Example:** Alt paths for the activity *"shop for product"*.
![activity-diagram-alt-path-eg|200](../assets/activity-diagram-alt-path-eg.png)
#### Acceptable Simplifications
1. Omitting the merge node if it does not cause ambiguities.
2. **Multiple arrows** can **start** from the **same corner** of the branch node.
3. Omitting the `[else]` guard condition.
	- there are `n` alternative paths and we label `n-1` of them $\implies$ remaining path is automatically interpreted as `[else]`

	![alt-path-simplifications|300](../assets/alt-path-simplifications.png)

### Parallel Paths
Used when paths proceed in parallel.
> [!note] Fork Node; Join Node
> **Fork nodes** indicate the start of concurrent/parallel flows of control.
> 
> **Join nodes** indicate the end of parallel paths.
> 
> ![parallel-paths|400](../assets/parallel-paths.png)

Both fork and join nodes are indicated using a **bar**.
- we **cannot omit** the bar for the join node!

All parallel paths **should be completed** before the execution can start on the outgoing control flow of the join.
- i.e. both paths when there are two parallel paths.

**Example:** Parallel paths for online catalog browsing
![online-catalog-browsing-parallel-paths|200](../assets/online-catalog-browsing-parallel-paths.png)

> [!warning] Remark: Interleaving Steps in Parallel Paths
> In parallel paths, interleaving between steps are possible, as long as **all paths are completed eventually** and **actions** in each path **follow the given order**.
### Rake
> [!note] Rake Notation
> The **rake** notation indicates a part of an activity that is part of a separate diagram.

Used when we want to take part of the details out into another diagram (sort of like `sd` and `ref` in UML sequence diagrams).
- abstracts aaway the raked portion.
##### Example: `Move piece` in "Snakes and Ladders"
To not have the surrounding border for `move piece`
![oodm-rake-notation|550](../assets/oodm-rake-notation.png)

### Swim Lanes
In a situation where there are multiple entities, this tells us who will be doing which actions.
- organize them into swimlanes.

> [!note] Swimlane Diagrams
> It is possible to partition an activity diagram into **swimlanes** to show who is doing what action.
> 
> ![swimlane-eg|270](../assets/swimlane-eg.png)

## 9.3 Conceptualizing a Design
Can use models to analyse and design software before starting to implement it. We can find out the following:
- class structure able to **produce behaviour** expected?
- what **API** should each class have (defined as an interface)?
- **more classes** required?
#### Example: Minesweeper game design
Class diagrams detailing components.
- navigability and method signature is present in this case.

![conceptualizing-design-minefield-eg|450](../assets/conceptualizing-design-minefield-eg.png)

`TextUi` needs to collaborate with `Logic`to fulfil a `newGame()` request.
- return values are `W` (the width of the minefield) and `H` (the height of the minefield) $\implies$ assuming that **only these two fields are required** to display a `MineField` to the user.

![conceptualize-design-eg-sequence-diagram|320](../assets/conceptualize-design-eg-sequence-diagram.png)

Likely that a new `MineField` object is created in the call to `newGame()` (but is abstracted away).
- see diagram below for complete diagram.

![conceptualize-design-eg-sequence-diagram-updated|400](../assets/conceptualize-design-eg-sequence-diagram-updated.png)

Interactions between `Player` and `TextUi` for the game be shown also.

![minefield-eg-sequence-diagram|170](../assets/minefield-eg-sequence-diagram.png)
### Intermediate Modeling*

![int-design-seq-diagram-eg|600](../assets/int-design-seq-diagram-eg.png)

Additions to *`Logic` methods*:
- `clearCellAt(int x, int y)`
- `markCellAt(int x, int y)`
- `getGameState(): GAME_STATE` (not that `GAME_STATE` is an enum)

Additions to *`Logic` API*:
- `getAppearanceOfCellAt(int,int): CELL_APPEARANCE` (which is also an enum)

#### Updated Class
- `ConfigGenerator` class generates string containing the `MineField`'s information.

![intermediate-modeling-updated-cd|500](../assets/intermediate-modeling-updated-cd.png)

## 9.4 Drawing Architectural Diagrams
> [!tip] Guidelines for drawing architectural diagrams
> 1. **Name** each component **by** its **responsibility**, not its current implementation.
> 	- i.e. use the more generic `Storage` instead of `JsonFileHandler` $\implies$ requirements may change from using `Json` file to an actual DB.
> <br>
> 2. Show only **relevant portions** $\textemdash$ should only have a handful of components adhere to abstraction principles.
> <br>
> 3. Use **familiar symbols** and **explain** them in a **legend**.
> 	- explain symbols whose meanings may not be obvious. (i.e. two kinds of arrows describing different relationships).
> 	- i.e. drum shape $=$ DB. 
> <br>
> 4. Avoid **indiscriminate use** of double-headed arrows.
> 	- double-headed arrows should be used to showcase bidirectional dependencies/relationships.
> 	- in second diagram, use of double arrows between all components makes the genuine bidirectional dependency between `GUI` and `Logic` not be visible.
> 	  
> 	  ![archi-diagrams-indiscriminate-double-arrows-eg|450](../assets/archi-diagrams-indiscriminate-double-arrows-eg.svg)
> 

## 9.5 Design Principles

### A. Separation of Concerns (SoC)
> [!note] Separation of Concerns Principle
> **Separation of concerns** enables us to achieve better modularity by separating code into distinct sections s.t. each section addresses a separate concern.

SoC Principle proposed by Edsger Dijkstra.

> [!note] Concern
> **Concern** refers to the set of information that affects the code of a computer program.
> - code for specific features, aspects or entities within the software.
#### Application
Separation of concerns can be applied at **class levels** and **higher levels**.
- divide app into layers and ensure that each has a well-defined responsibility that does not overlap with others.
#### Results
> [!quote] Results of applying SoC
> 1. **Reduce functional overlaps** among code sections, makes changing one specific part is **less likely** to **affect other portions**.
> <br>
> 2. Should lead to **higher cohesion** and **lower coupling/dependencies between components**.

### B. Single Responsibility Principle (SRP)
> [!note] Single Responsibility Principle
> The **Single Responsibility Principle** states that a class should have one, and only one, reason to change.

Applies to classes and can more broadly applied to modules and packages.

Class only changes when there are **changes to that specific responsibility**.
- should gather things that change for the same reasons in class
- i.e. `TextUi` classes parsing user commands and interacts with the user only required to change when the formatting of the UI changes or when the syntax or user commands change.

### C. Liskov Substitution Principle (LSP)
> [!note] Liskov Substitution Principle
> The **Liskov Substitution Principle** states that derived classes must be substitutable for their base classes.

Goes beyond [[Week 1/Week 1 - Recap and Introduction to Git#1.3g Substitutability|Substitutability]].

LSP implies that a subclass **should not be more restrictive** than the behaviour specified by its superclass.
- if subclass is more restrictive than its parent $\implies$ code that works in parent *may not work* in the child.

Java has support for *Substitutability*. But if LSP is not followed, then the subclass object for a given superclass can potentially break the code's functionality.
#### Example
Suppose that `Payroll` depends on Staff's behaviour.
![LSP-conformance-violation-eg|400](../assets/LSP-conformance-violation-eg.png)

Assume that `Staff#adjustMySalary` works on all **positive percentage values**. Then 
- `Admin#adjustMySalary` method works for both *negative and positive* percent values.
- `Academic#adjustMySalary` method works for percent values `1..100` only.

`Staff#adjustMySalary()` promises to accept **all positive percentages**.
- **`Admin` follows LSP:** accepts all positive values, plus negative ones.
- **`Academic` violates LSP:** accepts only `1–100`, so replacing `Staff` with it could break `Payroll`.

A subclass may accept more inputs, but **must not reject** inputs its parent promises to accept.

### D. Open-Closed Principle (OCP)
> [!note] Open-Closed Principle
> **Open-Closed Principle** states that a module should be open for extension but closed for modification. That is, modules should be written such that they can be extended, without requiring modification to accommodate extension.

Aims to make code entity **easy to adapt** w/o need to modify the code entity itself.

Often requires separating the specification (i.e. *interface*) from the (code) implementation in OOP.
#### Example 1: `Command` and `CommandQueue`
`CommandQueue` (per below) can support new commands by adding classes that implement `Command` (e.g. `Delete`), without modifying `CommandQueue` itself. This follows OCP: **open for extension, closed for modification**.

![OCP-eg-1|300](../assets/OCP-eg-1.png)

#### Example 2: Generic class `ArrayList<E>`
Behaviour can be altered by passing a different class as a parameter (i.e. replacing `E`).
- pass either `Student` or `Admin` objects without having to alter code of `ArrayList`

```java
ArrayList students = new ArrayList<Student>();
ArrayList admins = new ArrayList<Admin>();
```

### E. Law of Demeter (LoD)
Name comes from the Greek Goddess.

> [!note] Law of Demeter
> The **Law of Demete**r states that:
> - an object should have limited knowledge of another object.
> - an object should only interact with objects that are closely related with it.

A.k.a. *==🟡don't talk to strangers==* or *==🟡principle of least knowledge.==*
- "talking" here refers to invoking methods $\implies$ talk to ourselves or associates, or those "referred" to us.
	- don't reach through a parameter to an unknown object's internal structure.
- prevent access to another object inside an existing object that we already have access to $\implies$ hard to see
	- method is dependent on the type of a parameter passed to a class method.

> [!example] Properties of LoD
> A method `m` of object `O` should invoke methods of:
> - The object `O` itself
>   Objects passed as parameters of `m`
> - Objects instantiated inside `m` (directly or indirectly)
> - Objects from direct association of `O` $\implies$ Objects held by instance variables of `O`
> 	<br>
>
>LoD aims to **prevent objects** from **navigating** the internal structures of **other objects.**
> - i.e. In Facebook, we can see post from direct friends, but cannot see the posts of friends of friends.

Alright to invoke methods of objects created within the method `m` itself.

Following **Law of Demeter** helps us to ==🟠**reduce coupling**== (*degree of dependency* between components) because an object needs to know less about other object's internal structure.

#### Examples
1. Violates LoD because `g.doSomething()` is analogous to talking to strangers.

	```java
	void foo(Bar b) {
	    Goo g = b.getGoo();
	    g.doSomething();
	}
	```

2. Not a LoD violation because it is ok to invoke methods of objects created inside the method itself.
	```java
	void foo(Bar b) {
	    Goo g = new Goo();
	    g.doSomething();
	}
	```

### H. SOLID Principles
Comprises the set of the 5 OO principles (2103 focuses on the first three):
- Single Responsibility Principle
- Open-Closed Principle
- Liskov Substitution Principle
- Interface Segregation Principle
- Dependency Inversion Principle
## 9.6 SDLC Process Models Recap
Refer to [[Week 2/Week 2 - SDLC, Github, Revision History and Automated Testing|SDLC Models]]
## 9.7 SDLC Process Models

### i. Agile Models
Agile approaches grew out of lightweight methods that were already in use.

> [!quote] Agile Manifesto
> The **Agile Manifesto** was created by software practitioners to express the shared values of lightweight development approaches, in response to documentation-heavy processes.
> <br>
> It values:
> - **Individuals and interactions** over processes and tools
> - **Working software** over comprehensive documentation
> - **Customer collaboration** over contract negotiation
> - **Responding to change** over following a plan
> 
> Both sides have value, but agile prioritizes the items on the left. 

> [!note] Agile Processes
> **Agile processes** refer to the ways of developing software and later approaches built on the same values.

> [!example] Features of Agile Processes
> 1. **Requirements prioritized by user need** and clarified with the whole team regularly (sometimes daily) and integrated into development schedule.
><br>
> 2. **Planning & design stay light and continuously evolve**.
>	- do not have detailed design of the full project upfront.
>	- instead, work with a rough plan with a high-level design.
><br>
> 3. **Team shares responsibility of product delivery** and reports progress openly to each other and to the user.

**Scrum** and **Extreme Programming** are two of the several agile processes in use today.

Agile approaches depend on conditions that **may not always be present**.
- ***frequent feedback:*** ability for customer to give feedback continuously 
- ***affordable changes:*** ability for changes to be shipped cheaply

> [!warning] When not to use Agile?
> Agile approaches are **not suitable** when the above conditions are **absent** (i.e. adapting to changes is expensive or difficult).
> - **A fixed-price contract with a signed-off scope:** The customer and developer have agreed on exactly what to build and its price. Changing requirements may require renegotiating the contract, budget, or deadline.
 >   
> - **Software that must be certified before release:** Software such as aircraft control software may need formal checks and approval before deployment. Changes can require additional testing and approval, making frequent releases costly.
### ii. Scrum
> [!note] Scrum
> **Scrum** is a lightweight agile framework rather than a complete process.
> 
> Scrum fixes a small set of roles, events and artifacts, and leaves the team to fill in the rest with practices of their choosing.
#### Accountabilities
- **Product Owner** $\textemdash$ represents stakeholders and decides what the product needs next
- **Scrum Master** $\textemdash$ accountable for enforcing scrum practices in the team
- **Developers** $\textemdash$ cross-functional group who can do analysis, design, implementation and testing

### iii. Extreme Programming (XP)

### iv. Unified Process*

### v. Choosing a Model

### vi. Capability Maturity Model Integration (CMMI)

## 9.8 Writing Developer Documents


