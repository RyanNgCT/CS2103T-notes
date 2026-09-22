Section 7.5 IDE Advanced Features is optional and will be omitted.
## 7.1 Requirements: Use Cases
Use cases is a technique used for specifying requirements.
> [!note] Use Cases
> A **use case** describes an interaction between the user and the system for a *specific functionality* of the system.
> - set of sequences of actions (inclu. variants) to yield an observable result of value to an actor.
> - captures the **functional requirements** of a system; may not be suited for capturing NFRs 
> 	- i.e. performance, security etc. are excluded from use cases.
> - can be expressed at different levels of abstraction.

**Use cases** come in two forms $\textemdash$ diagram and textual forms.
- Use case itself is a ***scenario*** of users interacting with a system.
- Use cases can consist of flows detailing the unique identifier, system, use case, actor and steps involved.
```
System: A Learning Management System (LMS)
Actor: Student
Use Case: Upload file
1. Student requests to upload file.
2. LMS requests for the file location.
3. Student specifies the file location.
4. LMS uploads the file.
```

> [!tip] Use case diagrams
> A subset of **Unified Modeling Language** is use case diagrams that can illustrate the use cases of a system visually.
> - provides a visual "ToC" of the use cases of the system, with use cases shown as ovals and users shown as stick figures.
> - other systems can be actors as well
> - *subject* is the name of the system and the subject boundary contains the use cases contained by the system
>   
>   ![use-case-diagram-eg|250](../assets/use-case-diagram-eg.png)
#### Components of Use Case Diagrams
Use Case Diagrams can be thought of as a graphical table of contents.
![use-case-diagram|450](../assets/use-case-diagrams.png)
### Identifying Use Cases
> [!tip] Use Case
> A **use case** is an interaction between a system and its **actors**.

> [!note] Actor
> An **actor** in a use case is a role played by an external entity, such as a *human user or another system*.

> [!example] Properties of use cases and roles
> - a **single use case** have have **multiple actors** (i.e. guests, students, staff, admins in an LMS).
> - a **single actor** can be involved in **many use cases** (i.e. staff involved in setting up course schedule, emailing the class and uploading course materials.
> - a **single person / system** can **play multiple roles.**
> - **many persons / systems** can play the **same role** (i.e. undergraduates, graduates and exchangers are all students).
> - **use cases** can be specified at **various levels of detail**

Tips for modelling user-system interactions
- start with high-level use cases and progressively work towards lower use cases
- don't mix use cases of different levels

> [!warning] Remarks
> - sometimes the use case description is not sufficient to complete the use case diagram
> <br>
> - creating use case diagram allows one to investigate issues like:
> 	- clarifying **vague use case names** (i.e. determine if `edit bug report` is a separate workflow from other actions like changing the status of the bug report)
> 	- identify the **actors** for each use case (i.e. who is allowed to initiate and participate in it)
> 	- define **ambiguous terms** (i.e. does `assign task` simply mean assigning the bug report, or are there other tasks)
> 	- **don't infer functionality** from **mentioned entities alone**, i.e. mentioning about components does not automatically mean that the system must support creating / managing them.
> 		- CRUD is not "automatic" upon mentioning about entities
> 	- clarify **how use cases occur** (i.e. on demand or created automatically by system)
> 	- consider **permissions and variations** (i.e. different actor roles can have different access levels, which may necessitate separate use cases).
> 	- treat the diagram as an **assumption to be validated**

### Use Case Details
> [!example] Properties of use case steps
> 1. The main body of a use case is the sequence of steps describing the interaction between actors and the system.
> 	   - each step is a simple statement describing who does what
> <br>
> 2. A use case describes only the **externally visible behaviour** of the system (and not the internal details).
> 	- should minimize details that are not part of the interaction between the user and system.
> 	- use case step refers to behaviour that is not externally visible (user not aware about it) $\textemdash$ *LMS saves the file into the cache and indicates success.*
> <br>
> 3. A step gives the **intention of the actor**, and not the mechanics
> 	- UI details are usually omitted so that UI designer can have as much flexibility as possible $\implies$use case specification should be as general as possible about the UI.
> 	  
> 	  ![use-case-specs-ui|370](../assets/use-case-specs-ui.png)
> <br>
> 4. There can be **loops** in a use case description (i.e. notes that say which steps repeat).

#### Main Success Scenario
Steps in which user interacts with the system to achieve successful outcome (achieve what was intended).
- it is the shortest and simplest path to success

> [!note] Main Success Scenario (MSS)
> The **Main Success Scenario** describes the most straightforward interaction for a given use case, assuming that nothing goes wrong.
> - a.k.a. basic course of action / main flow of events
> - MSS should be **self contained**, i.e. provide a complete usage scenario
##### Examples of MSS
MSS assumes all entered details are correct, no timeouts and network outages and does not spell out what happens when user enters incorrect input.
- numbered list of steps
```
System: Online Banking System (OBS)  
Use case: UC23 - Transfer Money  
Actor: User  
MSS:

1. User chooses to transfer money.
2. OBS requests for details of the transfer.
3. User enters the requested details.
4. OBS requests for confirmation.
5. OBS transfers the money and displays the new account balance.
	Use case ends.
```

```
System: Vending Machine
Use case: BD - Buy item from vending machine.
Actor: Customer
MSS:
1. Customer inserts coin
2. Vending machine lights up available choices.
3. Customer makes a choice.
4. Vending machine dispenses the can.
5. Customer collects the can.
	Use Case ends.
```

#### Extensions
> [!note] Extension
> **Extensions** are add-ons to the MSS describing exceptional or alternative flow of events. They describe variations of the scenarios that can happen if things don't go as expected (by the MSS).
> - *should not mention* events like power failures or system crashes that system cannot recover from / function after
> - included behaviour described in extensions are *optional* or *conditional*

In some cases, the extension can end the use case itself, so there is no need to return to the steps in the MSS.

We should not stop once we have come up with one extension, but rather to **list them all**.
##### Example of Extensions with MSS
```
System: Online Banking System (OBS)
Use case: UC23 - Transfer Money
Actor: User
MSS:
  1. User chooses to transfer money.
  2. OBS requests for details of the transfer.
  3. User enters the requested details.
  4. OBS requests for confirmation.
  5. User confirms.
  6. OBS transfers the money and displays the new account balance.
  Use case ends.

Extensions:
  3a. OBS detects an error in the entered data.
      3a1. OBS requests for the correct data.
      3a2. User enters new data.
      Steps 3a1-3a2 are repeated until the data entered are correct. (indicate a loop)
      Use case resumes from step 4.

  3b. User requests to schedule the transfer for a future date.
      3b1. OBS requests for confirmation.
      3b2. User confirms future transfer.
      Use case ends.
      
  4a. Customer chooses not to confirm the transfer.
  
  5a. OBS indicates that the account no longer has sufficient funds for the transfer.

  *a. At any time, User chooses to cancel the transfer.
      *a1. OBS requests to confirm the cancellation.
      *a2. User confirms the cancellation.
      Use case ends.

  *b. At any time, 120 seconds lapse without any input from the User.
      *b1. OBS cancels the transfer.
      *b2. OBS informs the User of the cancellation.
      Use case ends.
```

Either of the extensions `3a.` or `3b.` can occur at just after step `3` of the MSS
- `3a.` and `3b.` are two separate events that can happen, but `3b.` **need not** happen after `3a.`, it just needs to occur after step `3` of the MSS

Extension marked as `*a.` can happen at any step.
##### Sample Use Case Diagram w Extensions
Can use the `<<extend>>` arrows to indicate extensions.
- direction of the arrow is from the extension to the use case that it extends from.
- dashed arrow is used
- not encouraged to use the `<<extend>>` notation in diagrams as it is too low- level (ok to be ignored).

![use-case-extension-example|350](../assets/use-case-extension-example.png)

#### Inclusion
> [!note] Inclusion
> A use case can **include** another use case. ***Underlined text*** is used to show inclusion of another use case.
> - included behaviour is mandatory
##### Example of Inclusion
![use-case-inclusion-example|270](../assets/use-case-inclusion-example.png)

> [!success] Advantages of Inclusion
> Inclusions are useful when:
> - **abstraction:** don't want to clutter use case diagram with too many low level steps.
> - **reuse:** set of steps is repeated for multiple use cases.
##### Sample Use Case Diagram w Inclusions
Can use the `<<include>>` annotation to show use case inclusions.
- direction of arrow is from use case to the use case being included (i.e. direction is reversed from extends)
- dashed arrow is used.

![use-case-inclusion-diagram|350](../assets/use-case-inclusion-diagram.png)

#### Preconditions and Guarantees
> [!note] Preconditions
> **Preconditions** specify the state one expects the system to be in before the use case starts.
> - usually placed *after* the actor and *before* the MSS

> [!note] Guarantees
> **Guarantees** specify what a use case promises to return at the end of its operation.
> - similar to acceptance criteria for user stories $\textemdash$ state the *definitive and observable* result that decides whether the interaction is complete
> - usually placed *after* preconditions and *before* the MSS

##### Layout for Preconditions, Guarantees and MSS in use case
![use-case-preconditions-and-guarantees](../assets/use-case-preconditions-and-guarantees.png)

### Utilizing Use Cases
Can use **actor generalization** in use case diagrams using a symbol similar for inheritance in UML.
- in some sense, similar to inheritance.

![use-case-actor-generalization|350](../assets/use-case-actor-generalization.png)

- actor `Blogger` can do all the other use cases that the actor `Guest` can do as well.

> [!warning] Remark
> Don't overcomplicate use case diagrams by trying to incorporate everything possible as it is a **brief summary**
> - instead, details can be provided in the use case descriptions.
#### System Requirements
Some people use `"System"` as an actor to indicator something done by the system, *without being initiated* by a user or external system.
- but this is not a recommended approach

Only show **use cases providing value** to an **external user/system** in use case diagrams.
- should use this view and limit use cases to model behaviours involving an external actor $\implies$ Do **not** use `"System"` as an actor for internally triggered behaviour.
- i.e. we should show `view daily report` instead of `generate daily report` (internal supporting process by the `"System"`).

	![systemAsActor.jpg|300](../assets/systemAsActor.jpg)

UML is not specific about the text contents of a use case.
- many styles for writing use cases (i.e. as a paragraph).
- however, use cases should be easy to read (no need to contained all the steps or use all elements of the use case).

> [!success] Advantages of documenting system requirements as use cases
> - easy for readers to understand and give feedback (assuming use of simple notation and plain descriptions)
> - decouple user intention from mechanism, allowing system designers more flexibility in optimizing functionality for users
> 	- i.e. use cases should **not** include UI-specific details
> - identifying all possible extensions allows one to consider all situations that the software product can face
> - separating typical scenarios from special cases allows for optimization of the typical scenarios (i.e. MSS)

> [!fail] Disadvantage of documenting system requirements as use cases
> - not food for capturing requirements not involving interactions between user and system $\implies \: \therefore$ should not be sole means to specify requirements.

## 7.2 Requirements: Documents
Requirements are documented in different formats, each suited for a different purpose.
1. Prose $\textemdash$ frames the problem and the product's purpose.
2. Feature List $\textemdash$ supports the scope and delivery discussions.
3. User story $\textemdash$ records one negotiable slice of user value.
4. Use case $\textemdash$ creates a workflow, shows what can go wrong in it and is precise
5. Glossary $\textemdash$ settles what shared terms mean
6. Supplementary requirements $\textemdash$apply across multiple features / use cases.
	- typically cover NFRs, constraints and system-wide rules.

Requirements can be kept in a single document or using multiple requirements formats in different places for storage.
- user stories in a tracker
- glossary in a wiki
- prototypes in a design tool
### Requirements vs Specification
For single requirements document, there are two common variants $\textemdash$ product requirements document or software requirements specification.
> [!note] Product Requirements Document (PRD)
> Product-led teams produce a **product requirements document**, which carries the product's purpose, audience, scope and priorities within it, stories / use cases that matter most and the quality constraints that the product has to meet.
> - a.k.a. **product brief**

> [!note] Software Requirements Specification (SRS)
> A **software requirements specification** is a ***more formal counterpart*** of the PRD, used where requirements have to be *agreed precisely* with the customer, audited or contracted for. It is more structured.
#### Comparison

| Requirements Document                                      | Software Specification                                                                                                                                |
| ---------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| Explain the problem and required outcomes                  | Define system's behaviour precisely for implementation and verification.                                                                              |
| *A member should be able to renew a borrowed library book* | *When a member selects `Renew` for an eligible loan, the system shall extend the due date by the configured loan period and display the new due date* |
Possible to put both requirements and specification into one document or have them seperated.

> [!note] Specification-driven development
> **Specification-driven development** is the approach relying on a detailed specification to direct the implementation and to judge work delivered.
> - detailed specification serves as a single source of truth for what and how to build.
> - relevant when most of dev work is done by AI agents.

## 7.2a Incorporating techniques of Specifying Requirements
- Come up with the use case description.

- Set the vision

- **Scope**: does it have to be specific or general in nature? What will the application do?
	- sometimes it is alright for us as devs to scope, but a better approach may be to check with appropriate stakeholders/target users.

- **Users**: what are the different types of users in the system?
	- i.e. entities can be instructor, student, admin and team (can be another entity altogether)

- **Workflows**
	- can any student leave create/join/leave teams freely
	- or do instructors create the slots for the teams

- Create **user stories** for the specified users for given scenarios.

- Create **use cases** (interactions between users and systems)
	- multiple steps and multiple ways of doing things.
	- don't have to do use case for each user story, only those that will add value.
	- minimal interactions.
	- there can be more than one "shortest path" or MSS.

- we can also come up with glossary and supplementary requirements (i.e. scoping requirements and NFRs) while writing the use cases.

- Create the UI
	- we can be iterative and then modify the use case as required.
	- need to ensure that all use cases are being catered for by the UI.

## 7.3 Design: High-Level View
> [!note] Design
> **Design** is the creative process of transforming the problem into a solution (a.k.a. the design).

Two aspects of software design include product and implementation design.

> [!note] Product Design
>  **Product Design** (*external design*) involves designing the product's external behaviour to meet the users' requirements.
>  - usually done by product designers with input from business analysts, UX designers, user representatives etc.
>  - product designers study how people use softwares

> [!note] Implementation Design
> **Implementation Design** (*internal design*) involves designing how the product will be designed to meet external behaviour.
> - usually done by software architects and SWEs (software engineering team)
> - the focus of this course

When focusing on the internal design, we often talk about the software architecture (high level view of the internal design).
- components have APIs to allow them to talk to each other (`public` methods that others can use).
- if internal design is not done well, we can have mismatches
- start with UI, then determine what kind of methods that other components need to support it (i.e. working backwards).
	- defining APIs systematically to match features.

Use the external behaviour to figure out the internal design.
![determining-apis|450](../assets/determining-apis.png)
### Approach 1: Top-down and bottom-up
Multi-level design can be done in a top-down manner, bottom-up manner or a mix of both.

> [!note] Top-down design
> **Top-down design** involves designing the high-level elements first and then fleshing out the lower levels later.
> - useful when designing ***big*** and ***novel*** systems where the high-level needs to be stable before lower levels can be created (starting with something simpler)

> [!note] Bottom-up design
> **Bottom-up design** involves designing lower-level components first and combining them to create the higher-level system later.
> - thinks about the data structures, algorithms and libraries to be used.

> [!success] Advantage of bottom-up
> - could work when designing a variation of an existing system or when repurposing existing components for a new system.
> 	- good for when there are a *lot of existing components* that we want to use $\implies$ how to collect and assemble things that we already have

> [!fail] Disadvantage of bottom-up
> - not scalable for big systems (difficult to see the macro view with many low-level details) and hard to integrate components
> 	- need to eventually group things

Mixed approach involves using top-down when designing upper levels and switching to bottom-up when designing lower levels.
- it is more common to start with top-down and switch to bottom-up halfway

### Approach 2: Agile Design
> [!note] Agile Design
> **Agile Designs** are emergent but not defined up front. Since system design emerges over time with new and evolving requirements, one just needs to **start with a minimal high-level design** and **evolve it iteratively** as necessary.
> - Agile approach does not produce a full documented set of models before proceeding with coding.
> - Expects the design to evolve over product lifetime, but the architecture should remain relatively stable.
> - have a simple design and a general direction

The opposite of this is having a **full design** upfront.

Can also mix agile with top-down and bottom-up as part of a new iteration.
## 7.4 Design: Fundamentals
Abstraction, Coupling and Cohesion are like the DNA of software design.
### Abstraction
Try to be use as much as possible.
> [!note] Abstraction
> **Abstraction** is the technique for dealing with complexity by establishing a level of complexity that one is interested in and then supresses the more complex details below that level.
> - ignoring certain details

**Guiding Principle:** Only details relevant to the current perspective/task needs to be considered.
- process of hiding complex internal/less relevant details to focus on more important details.
- helps one deal with detail overload
#### Types
1. **Data abstraction** $\textemdash$ abstract away lower level data items, think in terms of bigger entities.
	- deal with the `User` data type, while ignoring attributes like `name` and `dateOfBirth`
	- methods are abstractions over the implementation statements.

2. **Control abstraction** $\textemdash$ abstract away control flow details to focus on tasks at a higher level

#### Other Properties
> [!example] Other properties of abstraction
> 1. Abstraction can be applied repeatedly to obtain progressively higher levels of abstraction.
> 	- data abstraction: `File` data item is on higher level than an array, which is on a higher level than a bit
> 	- control abstraction: `execute(newGame)` is on higher level than `print(char)`, which is at a higher level than assembly `mov` instruction
>   <br>
> 2. Abstraction is not limited to just data or control abstractions
>	- OOP class is an abstraction over related data and behaviours
>	- architecture is a higher level abstraction than the design of software
>	- models are abstractions of some aspect of reality.

### Coupling
Fancy word for dependencies. Should try to minimise coupling.

Components have to work with each other. Remove coupling where not required and have coupling only when necessary (not possible to remove all).
- removal of misplaced dependencies.

> [!note] Coupling
> **Coupling** is measuring the degree of dependence between components, classes and methods etc.
> - ***low coupling***: component is less dependent on other components.
> - ***high coupling*** (a.k.a. tight or strong coupling): discouraged when we have high dependence on other components

Use the metric of **change impact** for coupling: change one component's internal implementation with little to no need to change or retest other components. 

> [!danger] Why high coupling is discouraged
> - **maintenance is higher** as a change in one module can result in changes in other modules (i.e. ripple effect)
> - **integration is harder** because multiple components coupled with each other have to be integrated at the same time
> - **testing and reuse** of modules are **harder** due to dependence (i.e. cannot properly do unit tests)
> 	- isolation is required for unit test of components
>   
> ![coupling-example|460](../assets/coupling-example.png)

> [!note] Standalone components 
> **Standalone components** refer to those which **do not depend on other components** to function.

![coupling-alternative-designs|370](../assets/coupling-alternative-designs.png)

- For $x$, `A` is highly coupled to the test of the components while `B`, `C`, `D` and `E` are standalone components
- For $y$, no single component is as highly coupled as `A` of $x$. Only `D` and `E` are standalone in this case.

#### Strength of dependencies
Some dependencies are stronger (or obvious) and some dependencies are weaker (or hidden).
- intensity of dependency vary.

> [!warning] Remark: dependency links and coupling
> Number of dependency links is **not a definitive measure** of the level of coupling.
> - some dependency links are stronger than others.
#### Relationships w.r.t. coupling
- When systems are highly coupled, the **risk of regressions becomes higher** because all components that a modified component is coupled with risk having unintended behavioural changes.
- Coupling **decreases testability** because if the software under test is coupled to many other components, then it becomes **difficult to test** the SUT in isolation from dependencies.
- As the amount of coupling increases, the **maintainability** of the code **decreases**.
- **Value of automated regression tests increase** as coupling increases because they help to quickly verify existing behaviour across the components. This is better than manual testing which can become slow and error prone as the number of side effects grow.

> [!success] Goal
> Our goal is to reduce the number of dependencies (i.e. to have **low coupling**)
#### Coupling Relationships
> [!tip] Coupling
> $X$ is coupled to $Y$ if $X$ depends on $Y$ s.t. changes to $Y$ **may** require corresponding changes in $X$.
> - "it might" or "yes", then there is a dependency relationship.
##### Example
- `Foo` calls `Bar#read()` $\implies$ `Foo` coupled to `Bar` (changing `read()`'s signature or `Bar`'s constructor can require a change in `foo()` )
- `Foo` does not call `Bar#write()` $\implies$ changing `write()`’s signature does not directly require a code change in `Foo`.
```java
class Foo {
    // ...
    new Bar().read();
    // ...
}

class Bar {
    void read() {
        // ...
    }

    void write() {
        // ...
    }
}
```
##### Criteria
$A$ is coupled to $B$ if:
- $A$ has access to the internal structure of $B$, i.e. $A$ relies on $B$'s implementation details (very high level of coupling)
- $A$ and $B$ depend on the same global variable.
	- if $B$ writes to the global variable that $A$ uses, then there is a dependency relationship $\implies$ try to avoid using global variables (produces a side effect)
- $A$ calls $B$
- $A$ receives an object of $B$ as a parameter or return value
- $A$ inherits from $B$ ($B$ is the superclass and $A$ is the subclass), but not the other way around
	- subclasses are coupled to (*depend on*) the parent class
- $A$ and $B$ are required to follow same communication protocol/data format.

#### Types of Coupling*

| Type                   | Simple meaning                                                         | Example                                                |
| ---------------------- | ---------------------------------------------------------------------- | ------------------------------------------------------ |
| Content coupling       | A module relies on or changes another module’s internal details.       | Accessing another module’s local data.                 |
| Common/global coupling | Modules share global data.                                             | Both read or modify the same global variable.          |
| Control coupling       | One module tells another what action to take.                          | Passing a mode flag such as `isAdmin`.                 |
| Data coupling          | Modules communicate by passing needed data.                            | Passing parameters to a method.                        |
| External coupling      | Modules must follow the same external rule or convention.              | Using the same file format or communication protocol.  |
| Subclass coupling      | A child class depends on its parent class.                             | `Dog` extends `Animal`.                                |
| Temporal coupling      | Actions are grouped only because they must occur around the same time. | Starting a backup and sending a notification together. |
### Cohesion
Components only does one thing (each with a separate responsibility).
- no mix-up of responsibilities

> [!note] Cohesion
> **Cohesion** is the measure of how strongly-related and focused the responsibilities of a component are.

We can ask: `Who is doing xyz?`
- should be a clear yes from exactly one component and no from the other $n-1$ components

> [!tip] High Cohesion
> A **highly cohesive component** keeps related functionality together while keeping out all unrelated things. This is the *preferred* design.
> - we aim to **increase cohesion** as much as possible.

> [!fail] Disadvantages of low cohesion
> - **Lowers understandability of modules**: difficult to express module functionalities at a high level.
> - **Lowers maintainability**: modules can be modified due to unrelated causes (modules contain unrelated pieces of code) or many modules may need to be modified to achieve a small change in behaviour (code related to change is not inside a single module)
> - **Lowers reusability**: modules don't represent logical units of functionality so hard to reuse them
#### Forms of Cohesion
1. Code related to a single concept is kept together
	- `Student` component handles everything related to students.

2. Code that is invoked close together is kept together
	- various components of `init` code are held in the same place

3. Code that manipulates the same data structure is kept together
	- `GameArchive` component handles everything relating to storage and retrieval of game sessions.

Non-cohesive examples
- `EmailMessage` class deals with login functionality (already wrong).

## 7.6 Integration Approaches
### Approach Comparison 1: Late and one-time vs Early and frequent
> [!note] Late and one-time
> In **late and one-time**, we wait until all components are completed and integrate all finished components near the *end of the project*.
> - not recommended because integration at later stages causes many component incompatibilities to surface (due to miscomm and misunderstandings) $\implies$ can lead to delivery delays
> - late integration $\rightarrow$ incompatabilities found $\rightarrow$ major reworks required $\rightarrow$ cannot deliver on time

> [!note] Early and frequent
> In **early and frequent**, we integrate early and evolved each part in parallel, in small steps. We also re-integrate components frequently.
> - write a walking skeleton (incorporates working high level components in minimal form) first. Then all developers can flesh out the skeleton in parallel and add one feature at a time.

### Approach Comparison 2: Big-bang vs Incremental integration
> [!note] Big-bang integration
> **Big-bang integration** occurs when one integrates too many components at the same time.
> - not recommended as it can uncover too many problems at the same time $\implies$ makes debugging and bug-fixing more complex than if problems were uncovered incrementally.

> [!note] Incremental integration
> **Incremental integration** involves integrating a few components at a time, gradually.
> - better than big-bang as it surfaces integration problems in a more managable way.

> [!success] Advantages of big-bang for school project
> - if project is relatively simple, then big-bang can succeed
> - if project duration is short and there is not enough time to integrate in steps
> - if system is non-critical, non-production and the cost of integration issues is relatively small

> [!fail] Disadvantages of big-bang for school project
> - having inexperienced developers
> - too many problems may be discovered too late $\implies$ risk missing fixed submission deadline.
> - if team members have not worked together before, then probability of integration problems $\uparrow$


| Integration approach | Order of integration                                                            | Temporary test code needed                                                     | Main advantage                                          | Main drawback                                          |
| -------------------- | ------------------------------------------------------------------------------- | ------------------------------------------------------------------------------ | ------------------------------------------------------- | ------------------------------------------------------ |
| Top-down             | Integrate higher-level components first, then lower-level components.           | **Stubs** replace lower-level components that are not ready yet.               | Finds high-level design and workflow problems early.    | Stubs may be needed for many lower-level dependencies. |
| Bottom-up            | Integrate lower-level components first, then higher-level components.           | **Drivers** simulate higher-level components or the UI that are not ready yet. | Lower-level components can be tested thoroughly early.  | High-level workflow problems may be found later.       |
| Sandwich             | Integrate from both the top and bottom at the same time, meeting in the middle. | May need both **stubs** and **drivers**.                                       | Can discover both high- and low-level problems earlier. | More coordination and planning is needed.              |

## 7.7 Project Management
### Inserting Buffers
Unexpected technical problems can occur and they take time to resolve.
- if something goes wrong, then one can potentially overwhelm the deadline
- buffers refer to the gap between internal and hard deadlines


Is not the same as padding (using inflated estimates).