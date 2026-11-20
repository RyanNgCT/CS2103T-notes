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
> **Conceptual Class Diagrams** capture the class structures that *exist in the problem domain*. They are a ***much lighter version*** of **class diagrams**.
> - a.k.a. OO domain models (or OODMs)

CCDs are only one of the many types of domain model for modeling OOP problems.
#### Example: CCD of snakes and ladders
- Played by two or more `Player`s using a `Board` and a `Die` 
- The `Board` has a number `Snake`s and `Ladder`s.
- `Board` has 100 `Square`s each marked `1` to `100`.
- Each `Player` owns a `Piece`, which can be moved from one square to another.
- `Player`s take `Turn`s to throw the die (even something conceptual like a `Turn` is modelled as a class).

![ccd-snakes-and-ladders|400](../assets/ccd-snakes-and-ladders.png)

$$
\begin{align}
\\\\\\\\
\end{align}
$$
> [!example] Properties of Conceptual Class Diagrams
> 1. CCDs **==🟡model the problem==** and **do not contain solution-specific classes** (i.e. classes $\in \text{Solution Domain}, \not\in \text{Problem Domain}$).
> 	- i.e. `DatabaseConnection` can appear in a class diagram, but not in a CCD since it is related to the solution but is not an entity in the problem domain.
> 	- *Class Diagrams* are about the *solution domain*.
> <br>
> 2. CCDs **represent the class structure of the problem domain** and *not their behaviour*.
> 	   - similar to class diagrams.
> 	   - to show behaviour, use sequence diagrams.
> <br>
> 3. CCD notation is a **subset of class diagram notation** that ==🟡*omits methods and navigability*.==
> 	- navigability and methods are considered to be part of the solution
> 	- we only concern ourselves with entities, attributes and connections.

Any class within an OODM should be something **within the problem domain.**
- A university's OODM can consist of `Student`, `Grade` and `AcademicMentor`.
- But a `StudentArrayList` is more likely to be found in the solution domain that one may build to solve the problem.

> [!warning] Defining difference btwn Class Diagram and Conceptual Class Diagram
> Main difference is that CCD is about the problem domain while class diagrams describe the solution domain.
> - both are UML diagrams and use class diagram notation.
> - possible for both to have the **same** or **more** classes than the other $\implies$ building the software could require additional classes not representing concepts in problem domain.
> - there is a *tendency* for CCDs to have less detail than class diagrams, but this is **not** the defining difference.
## 9.2 Activity Diagrams
> [!note] Workflows
> **Workflows** involved in software projects define the flow in which a process or set of tasks is executed.
> 
> Understanding workflows is *important* for the success of software projects.

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
Software needs to *account for real-world workflows* (i.e. handling insurance claims for an insurance company).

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
> - the **start node** is a **filled black circle**; the **end node** is a **bullseye** $\textemdash$ a filled circle inside a ring. They mark where the activity begins and ends.
>   
> ![control-flow-linear-path|180](../assets/control-flow-linear-path.png)
##### Example: `bus`
![activity-diagram-linear-path|370](../assets/activity-diagram-linear-path.png)

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
> [!warning] Rules for start/end nodes
> 1. Start and end arrow heads need to be in the *correct order*.
> 2. Action boxes should have **rounded corners**.
> 3. There should not be any double-headed arrows, since the **flow is sequential**.
### Alternative Paths
We can have more than two paths, with each path having a Predicate or Condition.
> [!note] Branch Node; Merge Node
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

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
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

Used when we want to **take details out into another diagram** (sort of like `sd` and `ref` in UML sequence diagrams), which **abstracts away** the raked portion.
##### Example: `Move piece` in "Snakes and Ladders"
To not have the surrounding border for `move piece`
![oodm-rake-notation|550](../assets/oodm-rake-notation.png)

$$
\begin{align}
\\
\end{align}
$$
### Swim Lanes
In a situation where there are multiple entities, this tells us who will be doing which actions.
- organize them into swimlanes.

> [!note] Swimlane Diagrams
> It is possible to partition an activity diagram into **swimlanes** to show who is doing what action.
> 
> ![swimlane-eg|270](../assets/swimlane-eg.png)

$$
\begin{align}
\\\\
\end{align}
$$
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

![conceptualize-design-eg-sequence-diagram-updated|400](../assets/conceptualize-design-eg-sequence-diagram-updated.png)

Interactions between `Player` and `TextUi` can also be shown as below

![minefield-eg-sequence-diagram|170](../assets/minefield-eg-sequence-diagram.png)
### Intermediate Modeling*

![int-design-seq-diagram-eg|600](../assets/int-design-seq-diagram-eg.png)

Additions to *`Logic` methods*:
- `clearCellAt(int x, int y)`
- `markCellAt(int x, int y)`
- `getGameState(): GAME_STATE` (note that `GAME_STATE` is an enum)

Additions to *`Logic` API*:
- `getAppearanceOfCellAt(int,int): CELL_APPEARANCE` (which is also an enum)

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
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
> 1. **Reduce functional overlaps** among code sections, makes changing one specific part **less likely** to **affect other portions**.
> <br>
> 2. Should lead to **higher cohesion** and **lower coupling/dependencies between components**.

### B. Single Responsibility Principle (SRP)
> [!note] Single Responsibility Principle
> The **Single Responsibility Principle** states that a class should have one, and only one, reason to change.

Applies to classes and can more broadly applied to modules and packages.

Class only changes when there are **changes to that specific responsibility**.
- should gather things that change for the same reasons in class
- i.e. `TextUi` classes parsing user commands and interacting with the user is only required to change when the formatting of the UI changes or when the syntax or user commands change.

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

![OCP-eg-1|270](../assets/OCP-eg-1.png)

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
> The **Law of Demeter** states that:
> - an object should have *limited knowledge* of another object.
> - an object should only interact with objects that are *closely related with it*.

A.k.a. *==🟡don't talk to strangers==* or *==🟡principle of least knowledge.==*
- "talking" here refers to invoking methods $\implies$ talk to ourselves or associates, or those "referred" to us.
	- don't reach through a parameter to an unknown object's internal structure.
- prevent access to another object inside an existing object that we already have access to $\implies$ hard to see
	- method is dependent on the type of a parameter passed to a class method.

$$
\begin{align}
\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of LoD
> A method `m` of object `O` should invoke methods of:
> - The object `O` itself
> - Objects passed as parameters of `m`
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

### F. Interface Segregation Principle*
> [!note] Interface Segregation Principle
> The **Interface Segregation Principle** states that no client should be forced to depend on methods it does not use.

If `AdminStaff` implements the `SalariedStaff` interface, then a new `Payroll` class should depend on the **interface** and not the implementation.
- i.e. `Payroll` has a method with a `SalariedStaff` parameter.

	![isp-example|350](../assets/isp-example.png)

### G. Dependency Inversion Principle
> [!note] Dependency Inversion Principle
> Dependency Inversion Principle states that:
> - high-level modules **should not depend** on **low level modules**. Rather, both should depend on abstractions.
> - abstractions should not depend on details. Instead, details should depend on abstractions (i.e. level of abstraction).

Dependency Inversion principle can **complicate the design** by introducing *additional abstractions*, but **has benefits**.
- can potentially *increase number of dependencies* in a design.
#### Example: `Payroll` and `Employee`
If high-level `Payroll` class depends on low-level `Employee` class $\implies$ violation of DIP.
- implement a design such that `Payroll` and `Employee` depend on a `Payee` interface instead $\implies$ flexible because `Payroll` need not change if `Employee` changes.

	![dependency-inversion-example|450](../assets/dependency-inversion-example.png)

### H. SOLID Principles
Comprises the set of the 5 OO principles (2103 focuses on the first three):
- Single Responsibility Principle
- Open-Closed Principle
- Liskov Substitution Principle
- Interface Segregation Principle
- Dependency Inversion Principle

##### Summary on effect of principles on abstraction, coupling and cohesion
| Principle                       | Abstraction                                           | Coupling                                                                  | Cohesion                                        |
| ------------------------------- | ----------------------------------------------------- | ------------------------------------------------------------------------- | ----------------------------------------------- |
| **SRP** — Single Responsibility | No necessary increase                                 | Can reduce coupling by separating responsibilities                        | **Promotes higher cohesion** within each module |
| **OCP** — Open–Closed           | Often increases through extension points              | Can reduce coupling to specific implementations                           | No guaranteed effect                            |
| **LSP** — Liskov Substitution   | No necessary increase; constrains how subtypes behave | No necessary reduction; clients can use subtypes without special handling | No guaranteed effect                            |
| **ISP** — Interface Segregation | Often creates more, smaller interfaces                | **Reduces unnecessary client dependencies**                               | **Promotes cohesive interfaces**                |
| **DIP** — Dependency Inversion  | Often increases                                       | **Reduces coupling to concrete implementations**                          | No guaranteed effect                            |

$$
\begin{align}
\\\\\\
\end{align}
$$
## 9.6 SDLC Process Models Recap
Refer to [[Week 2/Week 2 - SDLC, Github, Revision History and Automated Testing|SDLC Models]]
## 9.7 SDLC Process Models

$$
\begin{align}
\\\\
\end{align}
$$
### i. Agile Models
Agile approaches grew out of **lightweight methods** that were previously in use.

Agile processes are *generally* **iterative** and **depth-first incremental** in nature.
- deliver small end-to-end working feature before adding.
- existing features are revised and improved through feedback.

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!quote] Agile Manifesto
> The **Agile Manifesto** was created by software practitioners to express the shared values of lightweight development approaches, in response to documentation-driven, heavyweight processes.
> 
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
> 1. **Requirements prioritized by user need** and clarified with the whole team *regularly* and integrated into development schedule as they changed.
><br>
> 2. **Planning & design stay light and continuously evolve**.
>	- do not have detailed design of the full project upfront.
>	- instead, work with a rough plan with a high-level design.
><br>
> 3. **Team shares responsibility of product delivery** and reports progress openly to each other and to users.

**Scrum** and **Extreme Programming** are two of the several agile processes in use today.

Agile approaches depend on conditions that **may not always be present**.
- ***frequent feedback:*** ability for customer to give feedback in a continuous manner
- ***affordable changes:*** ability for changes to be shipped cheaply

> [!success] Pros of Agile Processes
> - **increased** focus on **customer satisfaction**.
> - **lower chance** of building the **wrong product** (validation), due to frequent customer feedback.
> - **fewer resources** wasted on bureaucracy, over-documenting and contract negotiations.

$$
\begin{align}
\\\\
\end{align}
$$
> [!fail] Con of Agile Processes
> - **hard to know in advance** what the final product looks like.
>   

> [!warning] Trade-offs of Agile Processes
> - agile processes give **less attention** to **documentation**, as it is kept lightweight or minimal.
> - **lack** of management **control**, as a lot of freedom is given to developers to self-organize and decide on their direction.

### ii. Scrum
> [!note] Scrum
> **Scrum** is a *lightweight agile framework* rather than a complete process.
> 
> **Scrum** fixes a small set of roles, events and artifacts, and leaves the team to fill in the rest with practices of their choosing.
$$
\begin{align}
\\\\\\\\
\end{align}
$$
#### Sprint Accountabilities
- **Product Owner** $\textemdash$ represents stakeholders and decides what the product needs next
- **Scrum Master** $\textemdash$ accountable for enforcing scrum practices in the team
- **Developers** $\textemdash$ cross-functional group who can do analysis, design, implementation and testing

> [!note] Sprint
> A **sprint** is a time-boxed (i.e. restricted to a fixed duration), ***short iteration*** of a *scrum* project, which ==🟠span **one month or less**==.
> - Each sprint in a project has the <u>same length</u>, commonly of 1 - 4 weeks.

> [!note] Product Backlog
> The **product backlog** is a prioritized set of high-level requirements for the product as a whole.

> [!note] Sprint Backlog
> The **sprint backlog** contains all items selected *from the product backlog* for a given sprint, plus the sprint goal for developing those items.
> $$
> \text{selected items in Sprint Backlog} \subseteq \text{Product Backlog}
> $$

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of Sprints
> 1. A sprint contains all the work done in it, together with **all its events**. For each sprint:
>    - *start:* sprint planning, where team selects work and agrees on a **sprint goal**.
>    - *end:*
>      - **sprint review** $\textemdash$ team and stakeholders inspect the increment and decide what's next
>      - **sprint retrospective** $\textemdash$ team reviews how it worked and decides how to improve
>  <br>
>  2. Team creates a potentially deliverable **increment** during each sprint, with work coming from the product backlog.
>  <br>
>  3. Sprint backlogs can be updated if the sprint goal is fixed but the plan for achieving it fails. Teams can renegotiate the scope with the Product Owner as long as the sprint goal survives.
>     - sprint must end on time and work not completed must return to the product backlog.
>       
>       
> 	 ![sprint-process|350](../assets/sprint-process.png)

Scrum enables **self-organizing teams** relying on frequent and direct communication among members and discipline rather than documents.

> [!warning] Remark
> **Scrum** assumes that customers will have ***requirements churn*** (i.e. change their minds about what they want) and unforeseen circumstances that cannot be planned for in advance.
> - instead of defining all upfront, it maximises ability to *adapt to requirements* as they emerge.

> [!note] Daily Scrum
> **Daily Scrum** is a short daily meeting in which developers *synchronize their plans*, surface whatever is blocking them and decide what needs to be taken up separately.
> - not about problem solving.
> - i.e. "updates" on what each member did since the last scrum, what they plan to do next and challenges they face

### iii. Extreme Programming (XP)
> [!note] Extreme Programming
> **Extreme Programming** stresses customer satisfaction, where developers deliver software as the customers need it, rather than some faraway date in the future (at once).
> 
> ![xp-process|480](../assets/xp-process.png)

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
> [!example] Properties of XP
> 1. XP aims to empower developers to confidently **respond to changing customer requirements**, even in later stages of the lifecycle.
> <br>
> 2. XP emphasizes **teamwork**. Various stakeholders like managers, customers and developers are seen as equals in the team, which self-organizes around the problem to solve it as efficiently as possible.
> <br>
> 3. XP aims to improve a software project in **5 essential ways**: *communication, simplicity, feedback, respect and courage.*
> 	- extreme programmers constantly communicate w fellow programmers and customers.
> 	- keep design clean and simple
> 	- gain feedback through testing from day one
> 	- courageously respond to changing requirements and technology
#### Explaining "extreme"
==🟡XP is “extreme”== because it takes good development practices (i.e. core practices) and uses them very frequently:
- **small and frequent releases**, rather than a saved-up milestone
- use of **continuous integration**
- use of **test-driven development**, where tests are written before the SUT/code being tested
- **constant refactoring**, as opposed to a dedicated cleanup phase
- use of **pair programming** $\textemdash$ code review as it is written $\implies$ could be adapted
#### Pair Programming
> [!success] Arguments in favour of Pair Programming
> - could produce **better quality code** (since being reviewed in real-time).
> - good to have $\ge 1$ person know about any piece of code.
> - way for programmers to **learn from each other** and can be a way to **train** new programmers.
> - **better discipline and time mgmt**, since less likely to *drift to unrelated things* while working.
> - **better morale** due to more interactions with co-workers.

> [!fail] Arguments against pair programming
> - **increases** total # **person-hours** required to get jobs done.
> - personality clashes between pair-members.
> - workspaces need to be adapted to suit two devs working at one computer.
> - if pairs are rotated, then one needs to know more parts of the system than in solo programming setup.

#### Scrum vs XP

| Scrum                                                                                                  | Extreme Programming (XP)                                                                                                       |
| ------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------ |
| Provides a framework for **organizing work through sprints**, accountabilities, events, and artifacts. | Provides development practices such as **test-driven development, pair programming, continuous integration, and refactoring**. |
### iv. Choosing a Model
$\not\exists$ a best approach for every project $\implies$ the model depends on project.
#### Metrics for deciding sequential or iterative
Help in guiding choice for deciding which model to follow. Also able to use a hybrid approach (both sequential and iterative at various stages).
1. **Problem clarity** to devs $\textemdash$ if there is less certainty on what to build from the start, then one should deliver things early and learn from the feedback.
2. **Stability of requirements** $\textemdash$ expensive to consolidate requirements that are constantly changing.
3. **Cost of late changes** $\textemdash$ when changing software embedded in shipped hardware is *not cheap* (i.e. flight control software).
4. **Availability of user feedback** $\textemdash$ frequent feedback will make short iterations worth their overhead.
5. **External requirements** $\textemdash$ are there contractual, regulatory or safety requirements required?
6. **Team size & experience level** $\textemdash$ coordinating many people or ones who don't know each other needs more effort than a small experienced team.
#### Examples
Car braking system software $\implies$ ==🟡**sequential approach**== is preferred (known, non-evolving requirements, known effort levels)
- requirements prescribed using safety regulations (rule-based approach)
- changes after release very expensive
- evidence for each stage needs to be produced

> [!warning] Remark
> Regulated projects **can also run iteratively**. They need not only take on sequential approaches.

New feature for social media app $\implies$ **iterative approach** is preferred.
- no one knows what users want yet, so short iterations with user feedback works.
- shipping a change costs relatively low

## 9.8 Writing Developer Documents
### Types of Developer Docs
The course's approach is to split it into two categories.
#### 1. Documentation for *developer-as-user*
Software written by developers that are **reused by other developers**. Examples include:
- **API documentation** $\textemdash$ exposing small, independent, easy-to-use functionality, which can be documented systematically.
	- meant for both devs who use API and maintain the API.
	- can be generated using tools by leveraging code comments.
	- API docs can contain code examples.

- tutorial-style **instructional documentation** $\textemdash$ explaining functionalities independently $+$ having some high-level explanations of how to use the APIs.
	- typically contains more information and separate sections with an introduction.
#### 2. Documentation for *developer-as-maintainer*
Documenting how a system or component is designed, implemented or tested to allow for maintenance and extension (i.e. [AB3 developer guide](https://se-edu.github.io/addressbook-level3/DeveloperGuide.html#design)).
- usually harder, because need to explain complex internal details.
- code and code comments are typically accessible by maintainers, so only some information needs to be included within the documentation itself.

### Alternative Classification of Docs
Four baskets $\textemdash$ tutorials, how-to guides, explanation and reference guides.

|                | Tutorials                                                                        | How-to Guide                                                                                                                               | Explanation                                                                    | Reference Guide                                                                           |
| -------------- | -------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------- |
| **Properties** | - learning-oriented<br><br>- allows newcomer to get started<br><br>- is a lesson | - goal-oriented (specific to what doc user wants to get done)<br><br>- shows how to solve a specific problem<br><br>- is a series of steps | - understanding-oriented<br><br>- explains by providing background and context | - information-oriented<br><br>- describes the machinery<br><br>- is accurate and complete |
| **Analogy**    | teaching a small child how to cook                                               | cookbook recipe                                                                                                                            | article on culinary history                                                    | reference encyclopedia article                                                            |
### Format
Software documentation, both user and developer facing is:
- best kept in text format for versioning.
- writer-friendly source format is desirable (i.e. markdown, with static site generators like Jekyll and diagramming tools like PlantUML and Mermaid).

### Guidelines
#### G1: Aim for Comprehensibility
Documentation needs to be comprehensible, in addition to being accurate and comprehensive.
- use plenty of **diagrams** $\textemdash$ visual illustrations complement explanations
- use plenty of **examples** $\textemdash$ show running examples to illustrate each step of an algorithm alongside the written explanation
- use **simple and direct explanations** $\textemdash$ avoid long sentences, fancy words and convoluted explanations
- **rid statements that don't add value**
- Organize documentation by **topic or feature**, rather than artifact type (i.e. having separate sections for sequence and activity diagrams). 
- Include diagrams only when they help *explain something* and put extra diagrams in an **appendix** for reference.

$$
\begin{align}
\\\\\\
\end{align}
$$
#### G2: Describe top-down
Use a top-down breadth approach for explanations to improve its intuitiveness.
- top-down document is shaped like an inverted tree with root at the top, so readers can just zoom in on the component they want to study in-depth.
- users don't need to read the whole document.

```mermaid
flowchart TD
    subgraph L0["1 · External view — black box"]
        S["<b>SystemFoo</b><br/>What it is, with no internal details"]
    end

    subgraph L1["2 · High-level architecture — parts + how they collaborate"]
        FE["<b>FrontEnd</b><br/>FrontEnd's job is to ..."]
        BE["<b>BackEnd</b><br/>BackEnd's job is to ..."]
    end

    subgraph L3["3 · FrontEnd details — parts + how they collaborate"]
        A["<b>A</b><br/>A's job is to ..."]
        B["<b>B</b><br/>B's job is to ..."]
        C["<b>C</b><br/>C's job is to ..."]
    end

    BED["<b>3a · BackEnd details</b>"]

    subgraph L4["4 · Internal workings"]
        AI["In-depth description of A"]
        BI["In-depth description of B"]
        CI["In-depth description of C"]
        BC["Backend's components?"]
    end

    S --> FE
    S --> BE
    FE --> A
    FE --> B
    FE --> C
    A --> AI
    B --> BI
    C --> CI
    BE -. "details omitted" .-> BED
    BED -.-> BC
    style BC stroke-dasharray: 5 5
```

$$
\begin{align}
\\\\\\
\end{align}
$$
#### G3: Minimal but sufficient
Aim for **"just enough" documentation**.
- attempt to minimize the overhead from writing and maintaining docs.
- documentation should complement the code and provide **just enough guidance to get started**.

Anything obvious in the code **should not be mentioned** again $\implies$ focus on *providing higher-level info* that is not readily visible.

Explain similar details once using a section on similarities and highlight differences in other places so as to avoid duplicating text and adhering to DRY principle.
