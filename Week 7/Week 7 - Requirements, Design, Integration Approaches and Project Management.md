## 7.1 Requirements: Use Cases
> [!note] Use Cases
> A **use case** describes an interaction between the user and the system for a *specific functionality* of the system.
> - set of sequences of actions (inclu. variants) to yield an observable result of value to an actor.
> - captures the **functional requirements** of a system; may not be suited for capturing NFRs.
> - can be expressed at different levels of abstraction.

Use cases can consist of flows detailing the system, use case, actor and steps involved.

```
- System: A Learning Management System (LMS)
- Actor: Student
- Use Case: Upload file
    1. Student requests to upload file.
    2. LMS requests for the file location.
    3. Student specifies the file location.
    4. LMS uploads the file.
```

> [!tip] Use case diagrams
> A subset of **Unified Modeling Language** is use case diagrams that can illustrate the use cases of a system visually.
> - provides a visual "ToC" of the use cases of the system, with use cases shown as ovals and users shown as stick figures.
>   
>   ![use-case-diagram-eg|250](../assets/use-case-diagram-eg.png)

### Identifying Use Cases
> [!tip] Use Case
> A **use case** is an interaction between a system and its **actors**.

> [!note] Actor
> An **actor** in a use case is a role played by an external entity, such as a human user or another system.

> [!example] Properties of use cases and roles
> - a **single use case** have have **multiple actors** (i.e. guests, students, staff, admins in an LMS).
> - a **single actor** can be involved in **many use cases** (i.e. staff involved in setting up course schedule, emailing the class and uploading course materials.
> - a **single person / system** can **play multiple roles.**
> - **many persons / systems** can play the **same role** (i.e. undergraduates, graduates and exchangers are all students).
> - **use cases** can be specified at **various levels of detail**

Tips for modelling user-system interactions
- start with high-level use cases and progressively work towards lower use cases
- don't mix use cases of different levels

### Use Case Details
The main body of a use case is the sequence of steps describing the interaction between actors and the system.
- each step is a simple statement describing who does what

> [!example] Properties of use case steps
> 1. A use case describes only the **externally visible behaviour** of the system (and not the internal details).
> 	- should minimize details that are not part of the interaction between the user and system.
> 	- use case step refers to behaviour that is not externally visible (user not aware about it) $\textemdash$ *LMS saves the file into the cache and indicates success.*
> <br>
> 2. A step gives the intention of the actor, and not the mechanics
> 	- UI details are usually omitted so that UI designer can have as much flexibility as possible $\implies$use case specification should be as general as possible about the UI.
> 	  
> 	  ![use-case-specs-ui|370](../assets/use-case-specs-ui.png)
> <br>
> 1. There can be loops in a use case description (i.e. notes that say which steps repeat).

#### Main Success Scenario
> [!note] Main Success Scenario (MSS)
> The **Main Success Scenario** describes the most straightforward interaction for a given use case, assuming that nothing goes wrong.
> - a.k.a. basic course of action / main flow of events
> - MSS should be **self contained**, i.e. provide a complete usage scenario

##### Examples of MSS
MSS assumes all entered details are correct, no timeouts and network outages and does not spell out what happens when user enters incorrect input.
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

#### Extensions
> [!note] Extension
> **Extensions** are add-ons to the MSS describing exceptional or alternative flow of events. They describe variations of the scenarios that can happen if things don't go as expected (by the MSS).
> - *should not mention* events like power failures or system crashes that system cannot recover from / function after
> - included behaviour described in extensions are *optional* or *conditional*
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
      Steps 3a1-3a2 are repeated until the data entered are correct.
      Use case resumes from step 4.

  3b. User requests to schedule the transfer for a future date.
      3b1. OBS requests for confirmation.
      3b2. User confirms future transfer.
      Use case ends.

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

Extension marked as `*a.` can happen at any step.

##### Sample Use Case Diagram w Extensions
Can use the `<<extend>>` arrows to indicate extensions.
- direction of the arrow is from the extension to the use case that it extends from.
- dashed arrow is used

![use-case-extension-example|350](../assets/use-case-extension-example.png)

#### Inclusion
> [!note] Inclusion
> A use case can **include** another use case. Underlined text is used to show inclusion of another use case.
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
