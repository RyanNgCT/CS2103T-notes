## 11.1 More Design Patterns
### MVC Pattern
#### Context
Most apps support info retrieval, displaying info to the user (often via multiple UIs with different formats) and changing stored information based on external inputs.
#### Problem
High coupling as a result of the interlinked nature of features.
- elements are wired up in a very adhoc manner that makes them hard to understand.
#### Solution
**Decouple** data, presentation and control logic of the app by **separating them** into Model, View and Controller components.
1. **Model** $\textemdash$ stores and maintains data, may notify observers when states change
2. **View** $\textemdash$ displays data, interacts with the user and pulls data from the model if necessary.
3. **Controller** $\textemdash$ detects UI events such as mouse clicks and button pushes and takes follow-up action. Updates the model/view where required.

The connections and direction of components is fixed, based on the type of application (i.e. the platform that it runs on $\textemdash$ mobile, web, desktop etc.).
##### `Ui` Elements
UI Elements are what users interact with the system. They allow us to add, edit, delete and visualize the data belonging to the system.
- UI is typically the **combination** of the *View* and *Controller*. 
- In ***simple UIs***, *View* and *Controller* are combined as a **single class**. 

![mvc-pattern|420](../assets/mvc-pattern.png)

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Example: Student Management System
Can also apply MVC pattern to a sequence diagram like in this example.
- User clicks button using `Ui`, then the *click()* event is captured and handled by the `Ui` controller.
- `ref` frame indicates that interactions for finding student by `id` have been extracted to a separate sequence diagram
###### Sequence Diagram for `viewStudentData(int id)`
![mvc-pattern-eg|470](../assets/mvc-pattern-eg.png)

There are **many variations** of the MVC model used in different domains.
- the arrangement used in a desktop GUI can differ from the one used in a web application $\implies$ the sequence diagram above shows one of many valid arrangements.
### Observer Pattern
#### Context
One or more objects wants to be notified when another target object changes.
- requires some mechanism of observing the target object.
##### Example: Student Management System's `addStudent(Student s)`
Result of the below is returned to `NewStudentUi`
![observer-pattern-eg|470](../assets/observer-pattern-eg.png)

Then we create two additional views used in parallel by different users:
- `StudentListUi`: access list of students
- `StudentStatsUi`: generate statistics of current students

When student is added to `NewStudentUi`, one would *expect* that `StudentListUi` and `StudentStatsUi` also get **updated automatically**.
- A student is added **through `NewStudentUi` to `StudentList`**, rather than added to the UI element itself.
- `StudentList` should have **no knowledge of the concrete UI classes**.

	![observer-pattern-eg-2|370](../assets/observer-pattern-eg-2.png)

#### Problem
The "observed" object doesn't want to be coupled to objects that are observing it.
- data **should not be coupled** to the UI elements 
#### Solution
Force communication through an interface known to both parties.
- data can know about the observer objects, which it keeps a list of.
- when we create an interface, an dependency is create towards the interface itself.
##### Generic Description
![observable-interface-gendesc|450](../assets/observable-interface-gendesc.png)
- `<<Observer>>` is an ***interface***, with any class able to observe said `<<Observerable>>`.
	- any number of `<<Observer>>` objects can listen to/watch changes of `<<Observerable>>`, hence the multiplicity `*`.
	- `<<Observer>>`'s `update()` can have parameters as well.

- `<<Observerable>>`s maintain a list of `<<Observer>>` objects.
	- `addObserver(Observer)` adds new Observers to said list.

- when there is a change in the `<<Observerable>>`, the `notifyObservers()` method invokes `update()` all observers in the list.
##### Polymorphism in `Observer` pattern
Polymorphism **exists** in the general form above because `notifyObservers()` treats all `ConcreteObserver`s as the general `Observer` type and calls `update()` on each of them.
- each `ConcreteObserver`'s **`update()`** can potentially have **different behaviour** depending on the actual type of the object $\implies$ displays polymorphic behaviour.
- i.e. doing `update()` of either `StudentListUi` or `StudentStatsUi`

	![observer-polymorphic-eg|450](../assets/observer-polymorphic-eg.png)
##### Example: `StudentUi`, `StudentStatsUi` and `StudentList`
Steps for creating the observer pattern:

1. Create the relevant objects
	```java
	StudentList studentList = new StudentList();
	StudentListUi listUi = new StudentListUi();
	StudentStatsUi statsUi = new StudentStatsUi();
	```

2. Make the `Ui`s indicate to `StudentList` that they are interested in receiving updates on its mutation (i.e. subscribing for updates).
	```java
	studentList.addUi(listUi);
	studentList.addUi(statsUi);
	```

$$
\begin{align}
\\\\
\end{align}
$$
3. Add the `Ui` elements to another `List` attribute within `StudentList`
	```java
	class StudentList {
		private List<Observer> observerList = new ArrayList<>();
	
		public void addUi(Observer o) {
		    observerList.add(o);
		}
		// ...
	}
	```

4. When there are changes, update interested observers with `notifyUIs`
```java
	class StudentList {
		private List<Observer> observerList;
		// ...
		
		private void notifyUIs() {
			for (Observer o : observerList) {
				o.update();
			}
		}
	}
```

5. Then, `Ui`s can pull data from student list using `update()` is called.
	- `StudentList` is unaware of exact nature of the `Ui`s, but it can still communicate and update them through the intermediary interface.
	```java
	interface Observer {
		public void update();
	}
	
	class StudentStatsUi implements Observer {
		// ...
		
		public void update() {
			// update own state
		} 
	}
	
	class StudentListUi implements Observer {
		// ...
		
		public void update() {
			// update own state
		} 
	}
	```

## 11.2 Architectural Styles
> [!note] Architectural Style
> An **architectural style** is a reusable way of organizing major parts of a system, just as building architectures follow recognized styles.
> - a.k.a. *architectural pattern*

Different architectural styles describe different aspects of a system and so **one system** can use **several styles at once**.

Naming a style lets developers ***refer to familiar arrangements*** without explaining them from scratch (e.g. “layered” or “client-server” architecture).
$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
### Layered Architecture
> [!note] Layered Style
> Software is divided into layers whose dependencies all point downward in a **layered style**.
> - *aspect:* how code inside a program is organized
> - can be either ***strict*** (a.k.a. closed layering) or ***relaxed*** (see below)
>   
>  ![layered-style.svg|370](../assets/layered-style.svg)

> [!example] Properties of layered style
> - **can differ in how strictly they enforce separation of layers**
> 	- strict form restricts said layer to using only layer directly below it.
> 	- more common to have a relaxed form, where a later can use any lower layer and *skip* intermediate ones
> 
> 	  ![layered-style-strictness-eg|350](../assets/layered-style-strictness-eg.svg)
>  - **dependencies never point upwards towards upper layers** in both *strict* and *relaxed* forms $\implies$ lower layers depend on nothing above it (lower layer details).
> 	 - allows one to understand, test and replace it without being concerned about upper layers.
> 	 - for systems that depend on upper and lower layers $\implies$ more coupling and dependencies when changing something on a given layer.
>    <br>
>  - **layers are not tiers** $\textemdash$ *layers* are ***logical divisions*** inside software, while *tiers* are parts that are deployed separately (i.e. frontend, backend server, DB server).
> 	 - often confused because *n-tier* is frequently used to mean layered.
> 	 - layering does not require distribution and does not imply it.
> 	 - i.e. desktop invoice manager has several layers but runs a single tier $\textemdash$ one program on a single computer
### Monolithic Architecture
> [!note] Monolith
> A **monolith system** is deployed as a single unit, by building one artifact and the releasing it as a while.
> - *aspect:* how the system is packaged and deployed.
> - i.e. a typical desktop application or most commercial software.

One deployable unit $\neq$ one running process.
- monolith can be *launched as several processes* or run *multiple copies* of the same software behind a load balancer.

> [!note] Modular Monolith
> A **modular monolith** is a ***single deployable unit*** organized internally into *well-defined components*. 
> - one artifact, but its parts have clear roles, clear interfaces, and disciplined dependencies.
> - example of modular monolith is ==🟡**AB3**==.

**Monolith** is **not synonymous** with *badly structured*, since it describes how the system is deployed and **not its organization**.
- monoliths can have a **tangled internal structure** (mixed responsibilities and multi-directional dependencies) or a **disciplined modular structure** (each component has only one job and dependencies are unidirectional)
- each arrow in the architectural diagram represents a **dependency**.

	![monolith-types|430](../assets/monolith-types.png)

Modular monolith is usually the sensible starting point for **one team** building **one product**.

> [!success] Advantages of Modular Monolith
>- keeps building, testing and debugging ***simple***.
>- **clear internal components** with **one-way dependencies**.
### Event-driven Architecture
> [!note]  Event
> An **event** is a notable occurrence, such as a button being clicked, a timer expiring or a download completing.

> [!note] Event-driven Style
> In **event-driven style**, work is *triggered by events*, rather than by direct calls. 
> 
> The component raising the event is the **emitter**, while the components reacting to it are **consumers**. 
> 
> An **event dispatcher** mechanism routes each event to its matching consumers.
> 
>  - *aspect:* focuses on what triggers event emission and notification flow.
>    
> ![event-driven|470](../assets/event-driven.svg)

*Dashed arrows* in the diagram above are the **paths** along which events travel. Each oval is a single event.
$$
\text{Emitter} \to \text{Dispatcher} \to \text{Consumer}
$$
#### Example: GUI
An example of event-driven code is a **button click** on a Graphical User Interface or printer events.
- button **doesn't contain logic** that runs after a click. `Ui` delivers click event to whichever handler is registered for it.
- button click event can be **transmitted** to components interested in reacting to it.
- printer event can be **transmitted** to printer-related components.

	![event-driven-examples-btn|470](../assets/event-driven-examples-btn.svg)

> [!tip] Property of events
> The same event can be send to **multiple consumers**.

> [!example] Dimensions of event delivery
> Event delivery has two independent dimensions:
> 1. **Local vs distributed** $\textemdash$ events may be delivered inside one program, or across a network between separate programs.
> <br>
> 2. **Synchronous vs asynchronous** $\textemdash$ emitter may wait for consumers to finish, or carry on emitting more events that will be sent to consumers in due course.
>    - i.e. When GUI button click is local $\centernot\implies$ synchronous, as the button click is usually placed on local event queue and handled by interface thread.

Distributed event-driven systems often use the **publish-subscribe** (pub-sub) pattern for event dispatching.
- ***emitter*** publishes an event to a ***message broker*** (emitter does not need to know about consumers existing)
- ***message broker*** delivers message to ==🟡***subscriber*** component(s)==.

> [!success] Advantage of event-driven architecture
> - **reduces coupling** as the emitter does not need to know about its consumers.
> 	- new consumers can subscribe to the emitter without changing it.
> 	- consumers just need to know about the event's type and data format, but not the emitter's implementation.

> [!error] Disadvantage of event-driven architecture
> - **reduced traceability** as the list of consumers exist in the framework or broker-level, but it is no longer visible where the events is raised.
> 	- i.e. there can be several handlers for a single event (more troublesome to figure out what they each do).
### Client-Server Architecture
> [!note] Client-Server Style
> In **client-server style**, a server provides a capability or data, and $\ge 1$ clients use it. Sharing data or processing amongst several installations is a common use of the client-server style.
> 
> - *aspect*: focuses on which parts request capabilities and which parts provide them
> - a.k.a. ***distributed* architecture**
>     
> ![clientServer|170](../assets/clientServer.svg)

$$
\begin{align}
\\\\\\
\end{align}
$$
#### Example: Invoices from desktop applications
Local files on each desktop no longer suffice because they are not synced.
- adding a server computer changes **both the logical and deployment views** of the invoice manager.
- `RemoteStorage` depends on the Request Handler (owning the shared data) and the `Model`.
- Client and server are ***separately deployed parts*** of the application, with them exchanging messages over a network.

![client-server-views|480](../assets/client-server-views.png)
#### Portability to Client-server architecture
==🟡Adding a *server*== requires:
- **location** of **data storage** to be **changed** (so that clients can share them).
- **splits** the application into a **client-side** component that sends requests and a **server-side** component that receives and handles requests.
- an **agreed request and response format** (i.e. protocol), so that both sides read messages in the same way.
- timeout, failure and version mismatch **handling**, which local-only versions don't have.

A good interface limits the impact of moving to a client-server architecture, but does not avoid it entirely.
- i.e. `Logic` depended on what the  `Storage` API promised $\implies$ it also can depend on` RemoteStorage` which implements the `Storage` API and so `Logic` need not change.

The client and server components form separate **tiers** as *independently deployed parts*, not necessarily separate physical machines.

==🟡Adding a *network boundary*== adds the following costs:
- **longer requests** with **lower predictability** $\textemdash$ method calls within a program is orders of magnitude faster than a network request (where the transmission time varies every time).
- **failures can be partial** $\textemdash$ timeouts don't reveal if the server failed before or after doing the work, so retrying can result in the operation being repeated.
- **version compatibility** $\textemdash$ new version of server may receive a request from an old client.
- **security becomes prominent** $\textemdash$ server must decide who can read or modify the write to shared data.
#### Applications of CS architecture
- online gaming
- web application software (with a web server)
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### Services and Microservices
Architectural idea is for there to be published, network-accessible and platform agnostic interfaces.

> [!note] Service
> A **service** exposes a published interface that other software can use *over a network.*
> 
> Callers depend on the agreement provided and not on the service's internal implementation or programming language.
> 
> - *aspect:* focus on exposing and composing capabilities through published network APIs.

> [!note] Service-Oriented Architecture (SOA)
> The **service-oriented architecture** style organizes a system around network-accessible services, often connecting capabilities owned by different applications or organizations.
> - initial versions associated with XML web services and SOAP standard
> - modern SOA use JSON over HTTP to exchange message
#### Example
One company provides browsing and merchandise purchase service. Another company, a bank provides a service for charging its credit cards.
- Third party builds an online bookshop as a platform to **combine the functionality**, even though all three systems are build on **different platforms**.
- each arrow is a network call through a published interface, based on its dependence on the service provided and not what it implements.

	![service-oriented-archi-eg|270](../assets/service-oriented-archi-eg.png)

> [!note] Microservice
> **Microservice** style builds one product as a collection of ***independently deployable*** service, each focused on a capability and usually owning the data behind its interface.
> - best contrasted with monolith architecture: both have distinct components, but only microservice architecture has network boundaries
>   
>   ![microservices-or-monolith|450](../assets/microservices-or-monolith.png)

<u>Legend</u>
- dashed arrow $\textemdash$ direct call within a single program
- solid arrow $\textemdash$ request that crosses a network

> [!warning] Remark on the *micro* terminology
> ***Micro*** does not necessarily mean small, but rather, it is about **independent deployability around a focused responsibility**.
#### Differences between Modular Monolith & Microservice Architectures
| Concern                   | Modular monolith                             | Microservices                                                                            |
| ------------------------- | -------------------------------------------- | ---------------------------------------------------------------------------------------- |
| **Deployment**            | One unit, released together                  | Many units, each released on its own                                                     |
| **Communication**         | Mostly calls within one process              | Requests or messages *across a network*                                                  |
| **Data ownership**        | Enforced by discipline, often over one store | Enforced by separation; each service owns its data, reachable only through its interface |
| **When a part fails**     | Usually affects the whole unit               | Others can keep running, but only if built to tolerate the failure                       |
| **Testing and debugging** | Build and inspect one thing                  | Start and coordinate many                                                                |
| **Best fit**              | One team releasing one product               | Several teams needing independent releases                                               |
> [!success] Advantages of microservice architecture
>- **Team independence:** Each team can own and develop its service independently.
>- **Independent deployment:** Services can be released *without redeploying others.*
>- **Independent scaling:** Each service can scale according to its needs.

> [!fail] Disadvantages of microservices architecture
> - **Operational simplicity** is gone
> - **Increased network communication costs** $\implies$ need to be able to justify latency with concrete requirements
> - Requires **handling and troubleshooting of partial failures**
> - Many backend deployments are harder to run, test and debug.

Sometimes, a better starting point is the modular monolith architecture with well-defined storage, search and reminder components. 
- clear boundaries enable the option of extracting components, without paying costs of a distributed system immediately.
#### Related Deployment Approaches
The deployment approaches below are involved in the *deployment of microservices* and they are **not architectural styles**.
- deployment approaches are not required for microservices.
##### 1) Container
> [!note] Container
> A **container** packages a program with its runtime, libraries and the configurations required.
> - environment "travels" the program from a laptop to a server

<b><u>Container Example</u></b>
Payment service (application) requires a given Python version with a set of libraries.
- container image carries all that the **app requirements** *but without the container runtime*.
- behaves exactly on laptop as on a deployment server.
- i.e. using *Docker* for building and running containers or using *Kubernetes* to run a cluster of machines.
##### 2) Serverless Computing
> [!note] Serverless Computing
> **Serverless Computing** enables the deployment of code without provisioning or managing servers to run said code.
> 
> Most common to *deploy just a single function*, which the provider runs in response to an event and one is billed on the execution rather than for a server that is kept running.

<u><b>Serverless Example</b></u>
Lambda function that generates a new thumbnail when user upload a photo.
- User just needs to deploy the function and the provider **runs a copy of it** on **every upload**.
- When function is not running, then nothing is billed.
- i.e. AWS Lambda, Azure Functions and Google Cloud Functions / Cloud Run are serverless functions.
### Combining and choosing styles
Many applications **combine several styles at once**, since each style addresses a different aspect.
- i.e. Invoice Manager 
	- uses a *modular monolith*, is *layered internally* with an *event-driven interface*.
	- Invoices are shared through a server in a client-server style

Every style **trades benefits for costs**
- layered architecture limits how far a change would spread
- layered architecture adds levels of indirection

> [!warning] Remark: Modular Monolith 
> Try to use **modular monolith as a default** style if working on one product.
> - enables us to have one deployable program with clear internal components and one-way dependencies.
> - network boundaries should be used only when concrete requirements justify latency, failure modes, security and operational cost.
>   
>   ![architectural-progression|200](../assets/architectural-progression.png)

#### Example: Minesweeper
How each of the styles can help the design of the minesweeper game.
1. **==🟡Layered==** $\textemdash$ separate (a) each client's UI from the server communication code; and (b) game rules and logic from data storage.
	- ensure that dependencies point one way only.
<br>
2. **==🟡Event-driven==** $\textemdash$ mouse clicks are local GUI events within clients.
	- server broadcasts to all clients that "cell `X` was cleared by player `Y`" $\implies$ clients don't have to poll for updates
<br>
3. **==🟡Client-server==** $\textemdash$ clients are the game UI on each player's computer and server holds one authoritative minefield and scoring rules (i.e. `Logic`).
	- All players share one minefield; clients are not trusted to maintain authoritative game state.
	- The server must resolve simultaneous claims to the same cell, awarding it only once. It must define “first”, since network delays mean request arrival order may differ from click order.
		- *first* can either be the first valid request or the first request that has been processed.

	![minefield-archi-styles|330](../assets/minefield-architectural-styles.png)

## 11.3 Test Case Design: Combining multiple inputs
### Combining test inputs
#### Motivation
A software under test can have **multiple inputs**. Can select values for each input using Equivalence Partitioning, Boundary Value Analysis or other techniques.
##### Example: `calculateGrade()`
SUT is `calculateGrade(participation, projectGrade, isAbsent, examScore)`.
- testing all possible combinations is **effective**, but **not efficient**! requires $6 \times 5 \times 2 \times 6 = 360$ combinations in the case below
	- higher chance of discovering bugs, but # test case will be **very high** as well.

| Input           | Valid values to test | Invalid values to test |
| --------------- | -------------------- | ---------------------- |
| `participation` | 0, 1, 19, 20         | 21, 22                 |
| `projectGrade`  | A, B, C, D, F        | -                      |
| `isAbsent`      | true, false          | -                      |
| `examScore`     | 0, 1, 69, 70,        | 71, 72                 |

> [!note] Positive test case
> A **positive test case** is designed to produce a *valid or expected behaviour*.
> - all inputs and their combinations are valid.

> [!note] Negative test case
> A **negative test case** is designed to produce a behaviour indicating an *invalid or unexpected situation*, such as an error message.
> - at least one, or a combination of inputs are **invalid**.
#### Case Study #1 (for Strategies 1 to 4)
SUT is: `foo(char p1, int p2, boolean p3)`

It has the following values to test:

|Input|Values|
|---|---|
|p1|a, b, c|
|p2|1, 2, 3|
|p3|T, F|
#### ==🟠Strategy 1: All combinations==
Generate test cases for **each unique combination** of test inputs.
- creates $3 \times 3 \times 2 = \boxed{18}$ test cases.

|Test Case|p1|p2|p3|
|---|---|---|---|
|1|a|1|T|
|2|a|1|F|
|3|a|2|T|
|...|...|...|...|
|18|c|3|F|
#### ==🟠Strategy 2: At least once==
Include each test input at least once. Set of values $= \{a,b,c,1,2,3,T,F\}$ (i.e. 8 elements).
- requires all input values to appear in some test case, even in a negative test.

| Test Case | p1  | p2  | p3                         |
| --------- | --- | --- | -------------------------- |
| 1         | a   | 1   | T                          |
| 2         | b   | 2   | F                          |
| 3         | c   | 3   | Any valid or invalid value |
#### ==🟠Strategy 3: All pairs / Pairwise testing==
Test cases are generated s.t. for any given pair of inputs, **all combinations** between them are tested.
- based on observation that bugs are rarely the result of $\gt 2$ interacting factors.
- resulting # test cases is:
	- **less than** *all combinations* strategy
	- **more than** *at least once* strategy

##### Steps to generate test cases
Testing all inputs that will have an effect on each other (i.e. pairwise testing).
1. Start with a single pair of inputs of *two inputs* to the SUT, i.e. `p1` and `p2`.
	- values can generate $3 \times 3 = \boxed{9}$ combinations and test cases should cover all of them.

| Input | Values  |
| ----- | ------- |
| p1    | a, b, c |
| p2    | 1, 2, 3 |
2. Consider the **next pair** of inputs to the SUT, i.e. `p1` and `p3`.
	- values can generate $3 \times 2 = \boxed{6}$ combinations and test cases should cover all of them.

| Input | Values  |
| ----- | ------- |
| p1    | a, b, c |
| p3    | T, F    |
3. Consider the next pair of inputs to the SUT, i.e. `p2` and `p3`.
	- values can generate $3 \times 2 = \boxed{6}$ combinations and test cases should cover all of them.

| Input | Values  |
| ----- | ------- |
| p2    | 1, 2, 3 |
| p3    | T, F    |
4. The 9 test cases below cover the $9 + 6 + 6 = 21$ possible combinations, with the **general formula for pairwise total** for inputs $a,b,c$ is $ab + ac + bc$

|Test Case|p1|p2|p3|
|---|---|---|---|
|1|a|1|T|
|2|a|2|T|
|3|a|3|F|
|4|b|1|F|
|5|b|2|T|
|6|b|3|F|
|7|c|1|T|
|8|c|2|F|
|9|c|3|T|

##### Illustration
Ensure that each row has $\ge 1$ `T` and $\ge 1$ `F` value.
- Each **row** ensures that its `p1` value is tested with both T and F.
- Each **column** ensures that its `p2` value is tested with both T and F.
###### Permutation 1

| `p1` \ `p2` | 1   | 2   | 3   |
| ----------- | --- | --- | --- |
| a           | T   | F   | T   |
| b           | F   | T   | F   |
| c           | T   | F   | T   |
###### Permutation 2

| `p1` \ `p2` | 1   | 2   | 3   |
| ----------- | --- | --- | --- |
| a           | F   | T   | T   |
| b           | T   | F   | T   |
| c           | T   | T   | F   |
###### Variant
Testing all pairs between `p1` and `p3` only while ensuring all `p2` values are tested at least once:
- `p1` and `p3` gives $3 \times 2 = \boxed{6}$

| Test Case | p1  | p2    | p3  |
| --------- | --- | ----- | --- |
| 1         | a   | 1     | T   |
| 2         | a   | 2     | F   |
| 3         | b   | 3     | T   |
| 4         | b   | VV/IV | F   |
| 5         | c   | VV/IV | T   |
| 6         | c   | VV/IV | F   |

> [!warning] Remark
> Pairwise testing is a heuristic, **not** a proof of minimality. 
$$
\begin{align}
\\
\end{align}
$$
#### ==🟠Strategy 4: Random==
Generate test cases using *one of the other strategies* 1 - 3 and then **picks a subset randomly**.
- useful when the original set of use cases is too big.
#### Case Study #2
Software under test: `printLabel(String fruitName, int unitPrice)`.
- invalid values are underlined (two params combined into a single table).

| Values for `fruitName` | Explanation            | Values of `unitPrice` | Explanation                                |
| ---------------------- | ---------------------- | --------------------- | ------------------------------------------ |
| Apple                  | Label format is round  | 1                     | One digit                                  |
| Banana                 | Label format is oval   | 20                    | Two digits                                 |
| Cherry                 | Label format is square | <u>0</u>              | Invalid as zero is not a valid price       |
| <u>Dog</u>             | Not a valid fruit      | <u>-1</u>             | Invalid as negative prices are not allowed |
With the possible values, we can generate the following test cases below with the *at least once strategy*.
- **cannot determine** from test case 3 that the label is square (per Cherry) as Cherry the only label which can produce a square label is in a **negative test case** that produces an error message instead of a label.
- test cases will **not** flag any bugs if it prints the square label

| Case | fruitName  | unitPrice | Expected                      |
| ---- | ---------- | --------- | ----------------------------- |
| 1    | Apple      | 1         | Print round label             |
| 2    | Banana     | 20        | Print oval label              |
| 3    | Cherry     | <u>0</u>  | Error message “invalid price” |
| 4    | <u>Dog</u> | <u>-1</u> | Error message “invalid fruit” |
#### Heuristic 1 : Each valid input at least once in a positive test case
`Cherry` is a valid test input which must appear $\ge 1$ time in a **positive test case**.
- need to insert additional test to account for this.

| Case    | fruitName       | unitPrice       | Expected                      |
| ------- | --------------- | --------------- | ----------------------------- |
| 1       | Apple           | 1               | Print round label             |
| 2       | Banana          | 20              | Print oval label              |
| ==2.1== | ==Cherry==      | Any valid value | ==🟡Print square label==      |
| 3       | Any valid value | <u>0</u>        | Error message “invalid price” |
| 4       | <u>Dog</u>      | <u>-1</u>       | Error message “invalid fruit” |

> [!warning] Remark: any valid value
> *Any valid value* refers to valid values that are **defined by the specification**.
#### Heuristic 2: Test invalid inputs individually before combining them
Testing invalid inputs individually without combining them beforehand (with other invalid inputs) ensures that the SUT is handling said invalid input correctly.
- for test case 4, we cannot tell which parameter causes the emitting of the error message `Invalid fruit`, as it could have been incorrectly triggered by the `unitPrice` parameter instead, if $\exists$ a bug in the code.
- it is ***better not to introduce*** the invalid `unitPrice` parameter `-1` if it needs to be tested $\implies$ better to be in another test case.

| Case | fruitName  | unitPrice | Expected                      |
| ---- | ---------- | --------- | ----------------------------- |
| 4    | <u>Dog</u> | <u>-1</u> | Error message “invalid fruit” |
Instead, we can do the following:

| Case      | fruitName        | unitPrice       | Expected                      |
| --------- | ---------------- | --------------- | ----------------------------- |
| 1         | Apple            | 1               | Print round label             |
| 2         | Banana           | 20              | Print oval label              |
| 2.1       | Cherry           | Any valid value | Print square label            |
| 3         | Any valid value  | <u>0</u>        | Error message “invalid price” |
| ==🟡4==   | Any valid value  | ==🟡<u>-1</u>== | Error message “invalid price” |
| ==🟡4.1== | ==🟡<u>Dog</u>== | Any valid value | Error message “invalid fruit” |
Does **not** mean that we should never test $\gt 1$ invalid input in a test case.
- there are times that SUT **works** when **exactly one invalid input** is supplied; SUT **does not work** with a certain **combination of multiple invalid inputs** $\implies$ useful to have test cases with multiple test cases with $\gt 1$ invalid input
	- need to first confirm that SUT works with exactly one invalid input.

> [!tip] Key idea
> A test case with multiple invalid inputs by itself **doesn't confirm** that SUT works for its **individual inputs.** 
> 
> Better off testing SUT with one invalid input at a time and then if can afford more test cases, can test combinations of invalid inputs.

> [!warning] Determining exact number of test cases for given SUT
> Not possible to use heuristics, since they are *speculative in nature* (esp. black box testing) and cannot provide a precise number of test cases for a given SUT.
#### Heuristic 3: Mix method
Using a combination of strategies and heuristics.

SUT is `calculateGrade(participation, projectGrade, isAbsent, examScore)`.

| Input           | Valid values to test | Invalid values to test |
| --------------- | -------------------- | ---------------------- |
| `participation` | 0, 1, 19, 20         | <u>21, 22</u>          |
| `projectGrade`  | A, B, C, D, F        | -                      |
| `isAbsent`      | true, false          | -                      |
| `examScore`     | 0, 1, 69, 70,        | <u>71, 72</u>          |
1. Apply the **at least once strategy**, where we can enter any valid or invalid values for the cells with VV/IV.
	- `projectGrade` is "missing" one value in a *positive* test case: `F` appears only in negative TC 5.

| Case No. | participation | projectGrade | isAbsent | examScore | Expected |
| -------- | ------------- | ------------ | -------- | --------- | -------- |
| 1        | 0             | A            | true     | 0         | ...      |
| 2        | 1             | B            | false    | 1         | ...      |
| 3        | 19            | C            | VV/IV    | 69        | ...      |
| 4        | 20            | D            | VV/IV    | 70        | ...      |
| 5        | <u>21</u>     | F            | VV/IV    | <u>71</u> | Err Msg  |
| 6        | <u>22</u>     | VV/IV        | VV/IV    | <u>72<u>  | Err Msg  |
2. Apply the **each valid input at least once in a positive test case** heuristic.
	- TC 5 has a valid value for `projectGrade`$=$ `F` that doesn't appear in any other ***positive*** test case $\implies$ give `F` its own positive test case.
	- `C` and `D` are already covered by positive TCs 3 and 4, so only `F` needs the new positive case (5.1).

| Case No.  | participation | projectGrade | isAbsent | examScore | Expected |
| --------- | ------------- | ------------ | -------- | --------- | -------- |
| 1         | 0             | A            | true     | 0         | ...      |
| 2         | 1             | B            | false    | 1         | ...      |
| 3         | 19            | C            | VV       | 69        | ...      |
| 4         | 20            | D            | VV       | 70        | ...      |
| ==🟡5.1== | ==🟡VV==      | F            | ==🟡VV== | ==🟡VV==  | ...      |
| ==🟡5.2== | <u>21</u>     | VV/IV        | VV/IV    | <u>71</u> | Err Msg  |
| 6         | <u>22</u>     | VV/IV        | VV/IV    | <u>72<u>  | Err Msg  |

3. Apply the **no more than one invalid input in a test case** heuristic.
	- TCs 5.2 and 6 from Step 2 don't follow this pattern $\implies$ split them up into two
	- original TC 5.2 needs to have the rest of the values to be valid values, so as to not violate the heuristic mentioned.

| Case No. | participation | projectGrade | isAbsent | examScore | Expected |
| -------- | ------------- | ------------ | -------- | --------- | -------- |
| 1        | 0             | A            | true     | 0         | ...      |
| 2        | 1             | B            | false    | 1         | ...      |
| 3        | 19            | C            | VV       | 69        | ...      |
| 4        | 20            | D            | VV       | 70        | ...      |
| 5.1      | VV            | F            | VV       | VV        | ...      |
| 5.2      | <u>21</u>     | ==VV==       | ==VV==   | ==VV==    | Err Msg  |
| ==5.3==  | <u>22</u>     | VV           | VV       | VV        | Err Msg  |
| ==6.1==  | VV            | VV           | VV       | <u>71</u> | Err Msg  |
| ==6.2==  | VV            | VV           | VV       | <u>72<u>  | Err Msg  |
4. Assume that $\exists$ dependency between `examScore` and `isAbsent` s.t. absent students can only have `examScore` $=0$.
	- need to add a new test case where `isAbsent` is `true` and `examScore` is non-zero.

| Case No. | participation | projectGrade | isAbsent  | examScore | Expected    |
| -------- | ------------- | ------------ | --------- | --------- | ----------- |
| 1        | 0             | A            | true      | 0         | ...         |
| 2        | 1             | B            | false     | 1         | ...         |
| 3        | 19            | C            | ==false== | 69        | ...         |
| 4        | 20            | D            | ==false== | 70        | ...         |
| 5.1      | VV            | F            | ==false== | VV        | ...         |
| 5.2      | 21            | VV           | ==false== | VV        | Err Msg     |
| 5.3      | 22            | VV           | ==false== | VV        | Err Msg     |
| 6.1      | VV            | VV           | ==false== | 71        | Err Msg     |
| 6.2      | VV            | VV           | ==false== | 72        | Err Msg     |
| ==7==    | ==VV==        | ==VV==       | ==true==  | ==!=0==   | ==Err Msg== |
## 11.4 Other QA Technique

> [!note] Software QA
> **Software Quality Assurance** is the process of ensuring that the software being built has the required levels of quality.

Various components of QA include **testing**, *static analysis*, *code reviews* and *formal verification*.
### Components of QA
Quality Assurance $=$ Validation $+$ Verification.
1. **Validation** $\textemdash$ building the right system with the correct requirements?
2. **Verification** $\textemdash$ building the system right with requirements implemented correctly?

Important to ensure **both validation and verification are done**, instead of limiting QA to verification only.
- requirements can be incorrect as well
- pay adequate attention to both aspects
- QA testing is more about verification (ensure system follows specifications) and Acceptance Testing is more about validation (solve user's problem)
- system crash more likely due to bug in the code and not the requirements $\implies$ about verification failure
### Formal Verification
> [!note] Formal Verification
> **Formal Verification** uses mathematical technique to prove the correctness of programs.

> [!success] Pros of Formal Verification
> - used to **prove the absence of errors**. As opposed to testing which prove the presence of errors (testing cannot prove absence of errors).

> [!fail] Cons of Formal Verification
> - proves only **compliance with the specification**, w/o the actual utility of the software $\implies$ acceptance testing still required
> - requires highly specialized notations and knowledge $\implies$ **expensive** to administer
> 	- more common in safety-critical software like flight control systems

## 11.5 Secure Software Engineering
Defects in software can have more than just an inconvenience to a user as it can allow unintended information exposure, unauthorized actions or make important services unavailable.

> [!note] Secure by Design
> The **secure by design** approach is about embedding security within software engineering activities.
> - SWEs need enough security knowledge to recognize common risks and make safer design and implementation decisions.

> [!note] Software Security
> **Software Security** is the protection of systems and stakeholders from harm and misuse, whether deliberate or accidental.

Security analysis assumes the deliberate case where attackers search for and exploit weaknesses.
- able to select the inputs, actions, timings and sequences.
- attackers exercise a feature far harder than an accidental action.

Accidental causes still require their own attention.
- examples include misconfigurations, operator mistakes or corrupted records.
#### Case Study: Uni event registration system
System stores names, email addresses, registrations and organizer privileges.
- Students can view events and register themselves for these events.
- Organizers can create events and view attendee lists.

<u>Normal Workflows</u>
- Normal user registering for event

$$
\begin{align}
\\\\
\end{align}
$$
<u>Edge cases</u>
1. One student can view another's registration (IDOR)
2. Non-organizer can obtain attendee list for an event (insufficient access control)
3. Attacker can submit many requests to make registration unavailable (DoS)
### Security Mindset
> [!note] Security Mindset
> The **Security Mindset** is about *questioning assumptions* and considering how a feature could be *deliberately misused*.
> 
> When implementing features, ask:
> - does intended workflow work?
> - what are we trusting? (chain of trust)
> - what can someone do to misplace trust?

Security Mindset does not assume all users are malicious. It recognizes that software must remain safe when inputs are mistaken, unusual or deliberately hostile.

#### Example: Uni event registration system (cont.)
Following data is sent when user requests attendee list.
- `eventId` identifies registered events
- `isOrganizer` is a **claim** made by the software under user's control. Merely hiding a button does not stop users from manually constructing and sending requests $\implies$ should be treated as untrusted input.

```
eventId = 42
isOrganizer = true
```

### Three basic security goals
Security is broader than secrecy (i.e. confidentiality). Security properties together are called the CIA triad.
- **Confidentiality** $\textemdash$ information has been disclosed to only those who permitted to see it. (i.e. attendee email shouldn't be disclosed to another student w/o valid reason)
- **Integrity** $\textemdash$ information and behaviour remain correct, complete and free from destruction. (i.e. changing of or cancelling of other student's registration, granting admin privileges)
- **Availability** $\textemdash$ whether authorized users can obtain the service when they need it (i.e. usability of the registration service)

A single incident can affect $\ge 1$ of the three security goals. Checks to determine who someone is and if they are allowed to take actions supports the CIA.
### Terminology
Describe different parts of one situation.

> [!note] Asset
> An **asset** is something worth protecting.
> - i.e. data, account privs, service availability, reputation

> [!note] Stakeholder
> A **stakeholder** is a person or group that can benefit or suffer from the system's security decisions.
> - i.e. students, organizers, system operators

$$
\begin{align}
\\\\
\end{align}
$$
> [!note] Threat
> A **threat** is a possible way an asset could be harmed.
> - i.e. student reading another student's registration

> [!note] Vulnerability
> A **vulnerability** is a weakness that allows a threat to be realized.
> - access control failure to check if student owns registration

> [!note] Attack
> An **attack** is an attempt to exploit a vulnerability.

> [!note] Control or Mitigation
> A **control** or **mitigation** is something that reduces the likelihood or impact of a threat.

> [!note] Authentication
> **Authentication** is the process of establishing which identity (or who) is making a request.
> - signing in as a particular student

> [!note] Authorization
> **Authorization** is the process of deciding whether an identity may perform a specific action on a specific resource.
> 
> **Authorization** decides whether that identity may perform this particular action on this particular resource. A user can be correctly authenticated and still be unauthorized. In most systems, authorization must be checked for every protected action, not just when the user first signs in.
> - i.e. checking that the current student owns the registration they request for.

> [!note] Risk
> **Risk** is the likelihood of a threat combined with the seriousness of its impact.
> $$
> \text{Risk} = \text{Likelihood} \times \text{Impact}
> $$

### Security & Privacy
Privacy is related to but distinct from security.
> [!note] Security
> **Security** asks whether information and capabilities are protected from unauthorized use.

> [!note] Privacy
> **Privacy** asks whether collecting, using, retaining and sharing personal information is appropriate in the first place.

*Data Minimization Principle:* Data not collected cannot later be leaked by the system.

$$
\begin{align}
\\
\end{align}
$$
### Security and Risk Management
Secure engineering is about risk management.
- useful security claim must: (a) say what is being protected, (b) from whom, (c) under what assumptions and (d) to what degree.
- i.e. encrypting DB backups + keys held separately can reduce the harm for someone stealing a backup $\implies$ cannot protect from legitimate access by a legitimate user misusing it.
- i.e. rate limit can make automated DoS attack more expensive, but a sufficiently large attack can still overwhelm the system.

> [!warning] Costs of Security
> Security comes with **costs** as implementing controls can consume development time, reduce performance and make a system harder to use or create more failure modes.
> 
> Goal is to identify the important risks and choose controls whose benefits justify the costs.

### Vulnerability Terminology
1. **Broken access control** allows someone to perform an action or access data that they are not authorized to do.
2. **Injection** occurs when systems interpret untrusted data as code.
	- **Cross-Site Scripting (XSS)** occurs when web applications cause untrusted content to execute as a script in the client's browser
	- other forms include SQLi and OS command injection

3. Vulnerable or outdated components expose systems to known weaknesses in reused software.

Use of OWASP Top 10 as an awareness list for web application risks.

## 11.6 Reuse
### Intro to Code Reuse
Reusable components can come in many forms, including pieces of code, subsystems or entire software systems.

> [!success] Advantages of Code Reuse
> Reusing tried and tested components allows us to:
> - **enhance the robustness** of software systems (i.e. potential to create a much better product through reuse).
> - **reduce** the **manpower** and **time** required.

There are also corresponding costs associated with reuse and it may not be worthwhile in some cases.

> [!fail] Disadvantages of Code Reuse
> - Reused code may be **overkill**
> - Reused software may **not be mature or stable** enough to be used in an important product $\implies$ drastic changes can break one's own software.
> 	- immature software has the risk of dying off quickly, so we have a dependency that is no longer maintained.
> - License of reused software (or its dependencies) can restrict how one can use or develop own software on top of it.
> - Reused software can have bugs, missing features or security vulns that are important to one, but not the maintainers of said reused software $\implies$ flaws are not fixed quickly.
> - Supply chain risk: malicious code can sneak into one's product via compromised dependencies.

Other issues of frameworks include:
- steep learning curve
- instability if it was recently released (ties into maturity)
- customization of components might be limited to some extent
- performance penalties
- might interfere with course learning CS2103T learning objectives.
$$
\begin{align}
\\
\end{align}
$$
### APIs
> [!note] API
> An **Application Programming Interface** specifies the interface through which other programs can interact with a software component. It is a **contract** between the component and its clients.
> - i.e. API of the Java `String` class, `Model` API in AB3, which is a collection of `public` methods that one can invoke to make use of the class
> - i.e. GitHub API which is a collection of web requests formats that GitHub server accepts and corresponding sample responses.

Developing APIs early for large applications can be advantageous because the dev team can do component development in parallel, since the behaviour is **more predictable**.
- Defining the APIs allows us to establishing clear contracts that make interactions predictable.

`private` methods **cannot** be part of the API.

#### Designing APIs*
API should cater to needs of its users and be well-documented.
- each component should have its own API.
- can use UML sequence diagrams to analyze required interactions between components to discover the required API.

*Approaches:* 
- let the API emerge and evolve over time as we code.
- **define upfront**, which allows for parallel component development to be done.

Usually refers to the method calls going towards the Object.
![minesweeper-api|300](../assets/minesweeper-api.png)
##### `MSLogic` API
- `new()` / constructor
- `getWidth:int`
- `getHeight():int`
- `getRemainingMineCount():int`

Also can provide more details to increase the precision of method definitions, including:
- **operation**: the method name itself
- **description**: thing that the method does
- **preconditions** and **postconditions**: state before and after the method
- **parameters**
### Libraries
> [!note] Library
> A **library** is a collection of modular code that is general and can be used by other programs (i.e. provides some form of functionality).
> - i.e. Java JDK classes like `String`, `ArrayList`, `HashMap` are ***library classes***.
> - i.e. *Natty*, which is a natural language date parser written in Java.
#### Steps for reusing a library
1. Read the docs to confirm that functionality matches needs.
2. Check the *license* to confirm that reuse is allowed in the way we want to reuse it (i.e. non-commercial licenses).
3. Download the library and make it accessible to the project. Or configure dependency manager to download it.
4. Call library API from code when one needs to use library functionality.
### Frameworks
Makes use of the fact that there are instances where **overall structure** and **execution flow** of software systems classifications are largely similar $\implies$ large scale reuse.
- i.e. IDEs for different programming languages for editing code, organizing project files, debugging etc.

> [!note] Framework
> A **software framework** is a *reusable implementation* of software (or part thereof) providing generic functionality that can be selectively customized to produce a specific application.
> - i.e. Eclipse IDE framework

> [!example] Properties of frameworks
> Some frameworks provide a **complete implementation** of a default behaviour $\implies$ can be immediately usable without customization, out of the box.
> - i.e. Eclipse is a fully functional Java IDE.
> 
> Some frameworks cover only a **specific component** or aspect.
> - i.e. JavaFX as a Java GUI framework; Tkinter as a Python GUI framework.
> - i.e. JUnit as a Java testing framework and unittest as a Python testing framework.
> - i.e. Drupal/Laravel as a PHP web framework, Django as a Python web framework.

A framework facilitates the **adaptation and customization** of *some* desired functionality.
- i.e. Eclipse plugin system used to create *IDEs for different programming languages* while existing IDE features.

### Framework vs Libraries

| Framework                                                                                                                                                                                                                                  | Library                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------- |
| Meant to be customized or extended based on user's needs (i.e. writing Eclipse plugins so it can be used for C++, adding test cases to JUnit)                                                                                              | Meant to be used "as is"                                                                 |
| **Framework code calls one's code** $\implies$ Use the ==🟡***inversion of control*** technique== where we write code that is called by the framework's code (a.k.a. **Hollywood principle** $\textemdash$ don't call us, we'll call you). | **One's code calls the library code** to execute the services or functionality provided. |
| Don't necessarily have to be bigger than libraries all the time.                                                                                                                                                                           |                                                                                          |
| i.e. JUnit, Eclipse, Drupal, Ruby on Rails                                                                                                                                                                                                 | i.e. Windows API (collection of libraries), Natty                                        |
$$
\begin{align}
\\
\end{align}
$$
### Platforms
> [!note] Platform
> A **platform** provides a runtime environment for applications. Platforms are often bundled with various libraries, tools, frameworks and technologies together with the runtime env.
> - i.e. Operating Systems like Windows or iOS

#### Examples
**Java Enterprise Edition** (JavaEE) and **.NET** (using Common Language Runtime) are platforms above the OS layer used to develop enterprise applications.
- have features such as connection pooling, load balancing, remote code execution, transaction mgmt, authentication, security, messaging etc.
- both platforms provide application services in a customizable way w/o developers having to reimplement them from scratch.
- both are platforms and frameworks at the same time.





