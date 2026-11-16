## 11.1 More Design Patterns
### MVC Pattern
#### Context
Most apps support info retrieval, displaying info the the user (often via multiple UIs with different formats) and changing stored information based on external inputs.
#### Problem
High coupling as a result of the interlinked nature of features.
- elements are wired up in a very adhoc manner that makes them hard to understand.
#### Solution
**Decouple** data, presentation and control logic of the app by **separating them** into Model, View and Controller components.
1. **Model** $\textemdash$ stores and maintains data, updates the view if necessary
2. **View** $\textemdash$ displays data, interacts with the user and pulls data from the model if necessary.
3. **Controller** $\textemdash$ detects UI events such as mouse clicks and button pushes and takes follow-up action. Updates the model/view where required.

The connections and direction of components is fixed, based on the type of application (i.e. the platform that it runs on $\textemdash$ mobile, web, desktop etc.).
##### `Ui` Elements
UI Elements are what users interact with the system. They allow us to add, edit, delete and visualize the data belonging to the system.
- UI is typically the **combination** of the *View* and *Controller*. 
- In ***simple UIs***, *View* and *Controller* are combined as a **single class**. 

![mvc-pattern|420](../assets/mvc-pattern.png)

#### Example: Student Management System
Can also apply MVC pattern to a sequence diagram like in this example.
- User clicks button using `Ui`, then the *click()* event is captured and handled by the `Ui` controller.
- `ref` frame indicates that interactions for finding student by `id` have been extracted to a separate sequence diagram
###### Sequence Diagram for `viewStudentData(int id)`
![mvc-pattern-eg|470](../assets/mvc-pattern-eg.png)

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
Polymorphism exists 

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
- keeps building, testing and debugging *simple* while encouraging clear responsibilities.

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
>   
> 	![clientServer|170](../assets/clientServer.svg)

#### Example: Invoices from desktop applications
Local files on each desktop no longer suffice because they are not synced.
- adding a server computer changes **both the logical and deployment views** of the invoice manager.
- `RemoteStorage` depends on the Request Handler (owning the shared data) and the `Model`.
- Client and server are not separately deployed parts of the application, with then exchanging messages over a network.

![client-server-views|480](../assets/client-server-views.png)
#### Portability to Client-server architecture
Adding a server requires:
- **location** of **data storage** to be **changed** (so that clients can share them).
- **splits** the application into a **client-side** component that sends requests and a **server-side** component that receives and handles requests.
- an **agreed request and response format** (i.e. protocol), so that both sides read messages in the same way.
- timeout, failure and version mismatch **handling**, which local-only versions don't have.

A good interface limits the impact of moving to a client-server architecture, but does not avoid it entirely.
- i.e. `Logic` depended on what the  `Storage` API promised $\implies$ it also can depend on` RemoteStorage` which implements the `Storage` API and so `Logic` need not change.

The client and server components form separate **tiers** as *independently deployed parts*, not necessarily separate physical machines.

Adding a network boundary adds the following costs:
- **longer requests** with **lower predictability** $\textemdash$ method calls within a program is orders of magnitude faster than a network request (where the transmission time varies every time).
- **failures can be partial** $\textemdash$ timeouts don't reveal if the server failed before or after doing the work, so retrying can result in the operation being repeated.
- **version compatibility** $\textemdash$ new version of server may receive a request from an old client.
- **security becomes prominent** $\textemdash$ server must decide who can read or modify the write to shared data.
#### Applications
- online gaming
- web application software (with a web server)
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
> - best contrasted with monolith architecture, where there are boundaries between each of the services.
>   
>   ![microservices-or-monolith|450](../assets/microservices-or-monolith.png)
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
> - **Increased network communication costs**
> - Requires **handling and troubleshooting of partial failures**
> - Many backend deployments are harder to run, test and debug.

Sometimes, a better starting point is the modular monolith architecture with well-defined storage, search and reminder components. 
- clear boundaries enable the option of extracting components, without paying costs of a distributed system immediately.
#### Related Deployment Approaches
The deployment approaches below only are involved in the deployment of microservices and they are not architectural styles.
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
> Most common to *deploy just a single function*, which the provider runs in response to an event and one is billed on the execution rather than for s server that is kept running.

<u><b>Serverless Example</b></u>
Lambda function that generates a new thumbnail when user upload a photo.
- User just needs to deploy the function and the provider runs a copy of it on every upload.
- When function is not running, then nothing is built.
- i.e. AWS Lambda, Azure Functions and Google Cloud Functions / Cloud Run are serverless functions.

### Combing and choosing styles
Many applications combine several styles at once, since each style addresses a different aspect.







