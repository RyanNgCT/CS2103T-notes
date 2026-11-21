## 5.1 Introduction to Requirements
> [!note] Software Requirement
> A **software requirement** specifies a need to be fulfilled by the software product. These requirement(s) come from stakeholders, who are individuals or organizations involved or potentially affected by the software project.
> 

> [!tip] Software Project Types
> A software project can be:
> - a **brownfield project** to replace or update an existing software product.
> 	- i.e. adding online payment option to an existing university course registration system.
> 
> - a **greenfield project** to develop a new system from scratch.
> 	- i.e. building a new app for swapping tutorials, where *no such system exists yet*.

Identification of requirements is often ***not easy*** as stakeholders may not be:
- aware of their precise needs
- able to communicate requirements correctly
- willing to spend effort to identify requirements.
In more situations, we get it wrong rather than right.

Stakeholders can include users (of the application), sponsors, developers, interest groups and government agencies etc.

Two aspects we need to address $\textemdash$ establishing and specifying requirements.

> [!example] Requirement Types
> 1. **Functional requirements** specify *what the system should do*.
> 	- often about constraints (about what **how** the system should perform)
> 	- i.e. system should allow for user to search a book via its title.
>    <br>
> 2. **Non-functional requirements** specify constraints under which the system is developed and operated.
> 	- consists of ***data requirements*** (i.e. size, data volatility, persistence), ***environmental requirements*** (i.e. technical env which system would operate in or need to be compatible with), ***performance, security, usability, interoperability, maintainability, compliance with regulations*** etc.
> 	- often cross-cutting across the system (i.e. apply across the system and is not just one functionality)
> 	- i.e. search should return results within *two seconds*.
> 	![requirements-and-nfrs|250](../assets/requirements-and-nfrs.png)

It is always **better to clarify requirements** than assume.
### Non-Functional Requirements (NFRs)
##### Examples
1. Business or domain rules $\textemdash$ size of the minefield cannot be $\lt 5$
2. Constraints on functionality / constraints on how project is done $\textemdash$ application testers only available during last month of project
3. Performance requirements $\textemdash$  system should respond within two seconds
4. Quality requirements $\textemdash$ system should be usable by a novice who have never perform such an action before /carried out an online purchase.
5. Process requirements $\textemdash$  project expected to adhere to schedule that delivers a feature set every month.

> [!warning] Remark: Extra effort in identifying NFRs
> **Extra effort** needs to be spent identifying NFRs because:
> - they are ***easy to miss*** (stakeholders may prioritize functional requirements).
> - they may be ***critical to the success of the software*** (i.e. application with good functionality but is too laggy is unlikely to succeed).
### Prioritizing Requirements
Requirements can be prioritized based of **urgency and importance.**
- need to keep in mind constraints in schedule (time), budget (money), staff (human) and quality goals.

We can organize requirements into priority categories, with scales to define the meeting of each category or level.
- Essential/Typical/Novel or Must-have/Nice-to-have/Unlikely-to-have
- High/Medium/Low
- Level 0, Level 1, Level 2

Out-of-scope requirements can be discarded.
- scope refers to the extent in which features should go.
### Quality of Requirements
##### Individual
For a *well-defined individual requirement*, it needs to be
- **unambiguous** $+$ **testable** (or verifiable) to state an observable result
	- testable involves some form of measurability
	- unambiguous means not being subjective and debatable

> **Example**
> The system should be usable by a novice who has never carried out an online purchase.
> - ambiguous since "usable" is debatable.
> - no metric of measurement.

- clear, correct, understandable, feasible, independent, atomic, necessary and implementation-free (i.e. use of abstraction).
##### Collection / Set
For a set of well-defined *requirements*, they should **together** be:
- consistent
- non-redundant
- complete
### Changing Requirements
Requirements are bound to keep changing while the product is being built because:
- stakeholders work out what they want by **seeing something concrete** (i.e. describe what they like and don't want in a feature).
	- often cannot tell one of a solution to the problem.
- the **world that the product lives in changes** (i.e. new regulation affects the implementation, competitor ships a new feature that users expect from the app).
- team learns what things actually cost (i.e. learn that some features not worth the effort).

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
> [!warning] Remarks
> - specification that is outdated does not become harmless, it becomes misleading (do extra work that is not required)
> - every change is a decision about what will not be built (need to visit the priorities that are competing)

## 5.2 Requirements Gathering
In surveys, interviews and focus groups, we ask stakeholders what they would like to see in the product.
- stakeholders are anyone with a stake in the product.

In product studies, observations and brainstorming sessions, we invent what we want to see.
### Brainstorming
> [!note] Brainstorming
> **Brainstorming** is a group activity designed to generate a large number of diverse and creative ideas for the solution of a problem.
> - generally, $\not\exists$ bad ideas $\textemdash$ encourage thinking outside the box without fear of rejection.
> - aim is to generate ideas, not validate them
### Product Surveys
Studying existing products to reveal shortcomings that a new product can potentially address.
- can be done using product manuals and other forms of documentation on existing products.
- i.e. looking at PC games for insight into designing features and interactions for mobile games.
### Observation
Observing users in natural work environment or collecting usage data from existing systems.
- usable data to reveal situations where users make mistakes or struggling to use the system etc.
- how we can help users do something better with what we are going to do.
### User Surveys
Use of surveys to solicit opinions from a large number of stakeholders regarding a current or new product.
### Interviews
Interviewing stakeholders and domain experts (which product is connected to) to product useful information about project requirements.
- how much requirements interviews produce is dependent on how it is run.
- claims made during interviews should be checked against, rather than being direct requirements.

> [!tip] Requirements Interview tips
> 1. Find out what the person is responsible for before meeting.
> 2. Open with something concrete (i.e. asking for walkthrough of current system and opinions).
> 3. Ask what does wrong and what they would do instead.
> 4. Play the answer back into one's own words before moving on.
> 5. Confirm written notes with the interviewee afterward to avoid errors.
### Focus Groups
> [!note] Focus Groups
> **Focus Groups** are a kind of informal interview within an interaction group setting, where a group of people (i.e. users and beta testers) are asked about their understanding of a specific issue, process or product.
- examples: users of a competing product
### Prototyping
> [!note] Prototype
> A prototype is a mock-up, scaled down version or a partial system constructed to elicit user feedback, validate a technical concept (i.e. PoC), provide a preview of what is to come, compare between alternatives on a small scale or for early field-testing under controlled conditions.

Prototyping can uncover requirements, especially those relating to how users interact wit the system.
- UI prototypes (a.k.a. mock-ups/wireframes) are often used in brainstorming sessions to get quick feedback.
- can be used for both **discovering** and **specifying** requirements.

### Validating Requirements
Validating requirements means ensuring that what others have said that one has written down is what they meant to say.
- is about whether one has written down the right thing
- verifying software: whether what was built matches what was written down.

> [!tip] Steps for verification
> 1. Walk the requirement in words the stakeholders would use and wait for correction.
> 2. Put something in front of the user (i.e. rough sketch or mock-up) rather than describing it.
> 3. State the observable result that would settle the requirement (can it be measured?).

Requirements that cannot be stated in an *observable state* are just not ready.
- there are still inputs, that can be quantified later on.

## 5.3 Specifying Requirements

### Prose
> [!note] Prose
> A **prose** is a textual description that can be used to describe requirements. It is especially useful when describing *abstract ideas* such as the vision of a product.
- useful for detailing things like the **target user** and **value proposition** of the application.
- avoid using lengthy prose to describe requirements, which make them hard to follow.

> **Example**
> *TEAMMATES* aims to become **the biggest student project in the world** (_biggest_ here refers to "many contributors, many users, large codebase, evolving over a long period"). Furthermore, it aims to serve as a training tool for Software Engineering students who want to learn SE skills in the context of **a non-trivial real software product**.

### User Stories
> [!note] User Stories
> **User stories** are short, simple descriptions of a feature told from the *perspective of the person* who ***desires*** the new capability (i.e. a user or customer of the system).
> - Common format
> 	```
> 	As a {user role}, I can / want to {function} so that {benefit}.
> 	
> 	As a {product owner}, I want to {add a picture to my profile} so that {others can see my beautiful face}.
> 	```

Is a **lightweight way** to convey and record requirements, only during the **early stages of requirements gathering**.
- Has a role, a goal or function and a benefit.
- useful to collect things that users will want to do with the product.

User stories are short and written in natural language, NOT formal language.
- used for estimation and scheduling.
- don't contain verbose details to form a complete specification.

User stories can **capture non-functional requirements (NFRs)** because they must benefit some stakeholder.

User stories can be written using a *physical medium* or using a *digital tool*.
- index cards or sticky notes
- GitHub Project Boards, Trello, Google Docs

	![user-story-map|500](../assets/user-story-map.png)

#### User Story Details
1. The `{benefit}` can be omitted if it is obvious, but it is recommended to confirm that there is a concrete benefit even if omitted.
<br>
2. Can **add more characteristics** to the `{user role}` (i.e. **adjectives**) to *provide more context* to the user story.
	- helps to categorize various user groups.
	- As a ==forgetful== user, I can view a password hint, so that I can recall my password.
	- As an ==expert== user, I can tweak the underlying formatting tags of the document, so that I can format the document exactly as I need.
<br>
3. Stories can be written at **different levels**.
	- **Epics** (or ***themes***) are **high-level user stories** that cover bigger functionality that can be broken down into multiple user stories of a normal size.

	```
	As a lecturer, I can monitor student participation levels
	
	- As a lecturer, I can view the forum post count of each student  
	    so that I can identify the activity level of students in the forum
	- As a lecturer, I can view webcast view records of each student  
	    so that I can identify the students who did not view webcasts
	```
<br>
4. Able to add conditions of satisfaction (or **acceptance criteria**) to a user story to specify requirements for its implementation to be accepted as "done".
	- criteria states an observable result.

	```
	As a lecturer, I can view the forum post count of each student so that I can identify the activity level of students in the forum.
	
	Conditions:
	- Separate post count for each forum should be shown  
	- Total post count of a student should be shown  
	- The list should be sortable by student name and post count
	```

$$
\begin{align}
\\\\
\end{align}
$$
> [!warning] Other useful info for user stories
> - **Priority**: how important the user story is.
> - **Size**: estimated effort to implement the user story.
> - **Urgency** of features (scheduling).

#### Using User Stories
1. User stories capture user requirements in a way convenient for **scoping** (i.e. features to include in product), **estimation** (of effort per feature) and **scheduling** (of when to deliver features).
	- need to discuss about the text written to create value
<br>
2. User stories differ from traditional requirement specifications in the **level of detail**.
	- provide enough details for making a low-risk estimate of how long implementation of said user story takes
	- responsibility falls on devs to meet the customer face-to-face to work out detailed requirements.
<br>
3. Leaving out details on purpose and relying on implementer to ask
	- some understated details may not actually be implemented as a result of implementers not asking.
<br>
4. The less involved an implementer is from the requirements gathering, the more that the user story needs to ***capture the essence of what is required*** and the ***acceptance criteria***.

#### Guide for brainstorming user stories
1. **Remove preconceived product ideas** (since we are figuring out the problem and not the solution).

2. Define the **target user as a persona**
	- require a clear understanding of the target user
	- *i.e.* Jean is a university student in a non-computing field. She interacts with lots of people dur to her involvement in university clubs...

3. Define the **problem scope**
	- decide the exact problem being solved from the target user
	- also state related problems that the solution would not solve to clarify the scope.
	- *i.e.* `ProductX` helps Jean to track her school contacts. It does not cover communicating with other contacts.

4. List **scenarios** to form a narrative.
	- think of various scenarios where target user is likely to go through while using the app (chronologically, where possible).
	- creating scenarios of 1st, 2nd, $\ldots$ , 10th, $\ldots$ , 100th use etc. (from being a complete novice to a frequent or expert user).

5. List the user stories to support the scenarios.
	- i.e. as a potential user exploring the app, I... vs as a expert user, I can...

> [!warning] Don'ts while brainstorming user stories
> - don't **evaluate value** of user stories (keep judgement out).
> - don't be **hasty to discard** *unusual user stories* as they may become a USP
> - don't go into too much **details** (which can be worked out later)
> - don't discuss **implementation details** or if it is **feasible** to implement
### Feature Lists
> [!note] Feature Lists
> Feature lists are a list of features of a product *grouped according to some criteria* such as aspect, priority and order of delivery.
> - can have main and sub-features.

Use the above two to create lists of features
$$
\begin{align}
\text{Prose } + \text{ User Stories} \implies \text{Feature Lists} \\\\
\end{align}
$$
**Example of Feature List (truncated)**
> - Basic play – Single player play.
> - Difficulty levels
   >  - Medium levels
   >  - Advanced levels
> - Versus play – Two players can play against each other.
> - Timer – Additional fixed time restriction on the player.

### Glossary
> [!note] Glossary
> A **Glossary** serves to ensure that all stakeholders have a common understanding of noteworthy terms, abbreviations and acronyms etc.

Glossary can be useful to
- clarify domain-specific or technical terms may not be known to all stakeholders
- clarify which specific meaning a term carries
- indicate which terms is being used when multiple terms are used for the same concept.
### Supplementary Requirements
Used to capture requires that don't fit in the rest of the gathering types.
- most non-functional requirements (NFRs) fall under here.
## 5.4 Code Quality

> [!tip] Readability 
> **Readability** is one of the most important dimensions of code quality, aside from others like run-time efficiency, security and robustness. It is crucial because any non-trivial software needs to be read, understood and modified by other future developers later on.
> 
> Readability is subjective and opinion-based.
### Basic Rules

#### 1. Keep methods short
- Aim for method bodies of **30 Lines of Code (LOC) or fewer**.
- Long methods often handle too many responsibilities, making them harder to read and maintain.
- Extract helper methods for distinct tasks.

#### 2. Avoid deep nesting
- Avoid deeply nested conditional logic and the “arrowhead” style.
- Use guard clauses, early returns, and `else if` statements where they make the flow clearer.

![arrowhead-style-code|300](../assets/arrowhead-style-code.png)

$$
\begin{align}
\\\\\\
\end{align}
$$
#### 3. Simplify complicated expressions
- Avoid expressions with many negations or nested parentheses.
- Break complex conditions into intermediate variables with meaningful names.

```java
// Less clear
return ((length < MAX_LENGTH) || (previousSize != length));
```

```java
// Clearer to break them up
boolean isWithinSizeLimit = length < MAX_LENGTH;
boolean hasSizeChanged = previousSize != length;

return isWithinSizeLimit || hasSizeChanged;
```

#### 4. Replace meaningful literals with named constants
- Avoid magic numbers and literals whose purpose is unclear.
- Use named constants for values with a specific meaning or values used in multiple places.
- Do not replace every literal unnecessarily; simple values such as `0` and `1` may be clear in context.

```java
private static final double PI = 3.14236;
private static final int MAX_SIZE = 10;
```

#### 5. Make intent explicit
- Prefer obvious code over implicit code.
- Use explicit type conversions when clarity benefits.
- Add parentheses to show intended grouping where useful.
- Use enums for a small, fixed set of possible values instead of integers such as `0`, `1`, and `2`.

### Intermediate Rules
#### 1. Structure code like a story
- Group related statements, methods, and classes logically.
- Use spacing and ordering to show the stages of a task.
- Put high-level flow first and delegate details to helper methods.

#### 2. Do not trip up the reader
Avoid unnecessary confusion such as:
- Unused parameters
- Similar concepts represented inconsistently
- Multiple statements on one line
- Assigning a value and changing it before using it

#### 3. Keep it simple, stupid
- Choose the simplest solution that meets the requirements.
- Avoid clever code that is difficult to understand or debug.
- Do not add complexity without a clear benefit.

> _Kiang tio ho, mai gei kiang_
#### 4. Avoid premature optimisation
Premature optimization has several drawbacks:
1. **may not know** which parts are the **actual performance bottlenecks**, because the code can undergo transformations before it becomes an executable $\implies$ should ideally use profiler tools to identify bottlenecks
2. optimizing can **overcomplicate** code, affecting readability and correctness.
3. **hand-optimized code can be harder to optimize:** easier for simpler code to be optimized by compiler
$$
\begin{align}
\\
\end{align}
$$

Use this development order:
1. Make it work.
2. Make it right.
3. Make it fast.

Optimise only after identifying an actual bottleneck (should be done last). Early optimisation can reduce readability, introduce bugs, and interfere with compiler optimisations.

#### 5. Single Level of Abstraction (SLAP) hard
- Use readable method names that describe high-level actions and hide lower-level implementation details in helper methods.
- Keep each code block at one level of abstraction.
- Avoid mixing workflow-level steps with implementation details.

```java
public void processOrder(Order order) {
    validateOrder(order);
    calculateTotal(order);
    saveOrder(order);
}
```

- Possible to sometimes pack two levels of abstraction in code without affecting readability substantially.
	- assumes each high-level step is clearly marked with comments and separated with newlines.

#### 6. Make the happy path prominent
- Make the normal successful flow easy to identify $\textemdash$ may involve restructuring code to be less-nested as much as possible.
	- Unusual cases (i.e. catching edge cases) should be nested.
	- Enables the logic to be more readable and reader to not be distracted by alternative paths.

##### Use of guard clauses
- dealing with unusual conditions as soon as they are detected.
- keeps the main path unindented.
```java
if (isUnusualCase) { // Guard Clause
    handleUnusualCase();
    return;
}

if (isErrorCase) { // Guard Clause
    handleError();
    return;
}

start();
process();
cleanup();
exit();
```
##### Reduce nesting inside loop using `continue`
```java
for (condition1)
    if (not condition2)
        continue
    statement A
    statement B
    statement C
    statement D
statement E
```
$$
\begin{align}
\\\\\\
\end{align}
$$
### Unsafe Practices
Safer to use language constructs in the way they are intended to be used.
- shortcuts are a common source of bugs.
#### Use the `default` branch
`default` branch is meant for the intended default action, not executing the last option.
- if there is no default action, can be used to detect errors, same thing applies to final `else` statement.
- final `else` should not mean everything else (i.e. use it to catch errors instead).
#### Don't recycle variables or parameters
- Use **one variable for one purpose** only and don't use the variable other than for its intended purposes.
- **Don't reuse formal parameters as local variable** inside the method (things we pass in).

	```java
	/**
	  * ❌Negative Example.
	  */
	double computeRectangleArea(double length, double width) {
	    length = length * width;  // parameter reused as a variable
	    return length;
	}
	```

Assigning area to the rectangle's `length` can be confusing to readers.
#### Avoid empty catch blocks
Way to ignore errors silently, which is not a good thing. 
- In cases where necessary, at least provide comments to explain why the `catch` is empty.
#### Delete dead code
Rid unused code the moment that it becomes redundant.
- if we feel heart-pain for code that we have painstakingly written, we can always just recover it from the revision control tool that we are using.
- deleting code written previously is a sign that one is improving.
#### Minimize variable scopes
Global variables can be conveniently used to pass information around, but create implicit links between code segments.
- global variables typically refer to class-level fields with `static` keyword (more risky because all instances and methods share it).
- **avoid** as much as possible.

Define variables in the least scope.
- if variable is only used inside the `if` block, then it should only be defined within `if`.
- minimize scope by *declaring local variable when it is first used*.
#### Minimize code duplication
Code duplication often indicates a poor quality implementation.
- always think twice before duplicating code $\implies$ find a better alternative (follow the Don't Repeat Yourself Principle)
### Code Comments
Comments should be kept as a minimum and we should avoid using them to explain bad code. 
- improving code such that comment is no longer needed.
#### 1. Don't repeat the obvious
- for trivial things like `x++`, don't have a comment saying increment `x`
- don't add value if we just restate what the code does.
#### 2. Write to the reader
Write comments targeting other programmers reading the code, not as if it was a private code
- use header comments for classes or operations to explain its purpose.
```java
/** Trims the input of leading and trailing spaces */
void trimInput() {
    ....
}
```

#### 3. Explain the `What` and `Why`, but NOT the `How`
Should explain:
- **what the code is supposed to do** $\textemdash$ so that user can verify correctness of implementation $\implies$ helps readers to detect bugs
- **why: rationale for the current implementation** $\textemdash$ must add value. Without comment, reader will not otherwise know reason for calling methods etc.

The how ***should be apparent* from the code** if it is self-explanatory.
- example: breaking up the code and naming them to make it more apparent
	```java
	boolean isSameSize = (input.size() == size);
	return (isLeftEndCorrect && isRightEndCorrect) || isSameSize;
	```

## 5.5 Refactoring
> [!note] Refactoring
> **Refactoring** programs involves restructuring a program's internal structure in small steps without modifying its external behaviour.

Needed because the first version of code written may not be of production quality.
- even though refactoring can break our existing code.

> [!warning] Remark: what Refactoring is not
> - *refactoring is **not rewriting**:* does not refer to discarding poorly written code entirely and rewriting from scratch (needs to be done in small steps)
> - *refactoring is **not bug fixing or adding features**:* bug fixing requires modifications that modifies external behaviour of the component(s)

> [!success] Secondary Advantages of Refactoring
> - hidden bugs become easier to spot
> - possible performance improvements (i.e. simpler code runs faster than complex code as it is easier for compiler optimization).

Some examples are listed below. [Full List](https://refactoring.com/catalog/)
#### Consolidate duplicate conditional fragments
If there are same code fragments used in all branches, it might be better to consolidate them *outside of the expression*.

![consolidate-code-fragments|330](../assets/consolidate-code-fragments.png)
$$
\begin{align}
\\\\\\
\end{align}
$$
#### Extract Method
Turn code fragments that can be grouped together into a method, whose name explains its purpose.

**Original**
```java
void printOwing() {
    printBanner();

    // print details
    System.out.println("name:    " + name);
    System.out.println("amount    " + getOutstanding());
}
```


**Refactored Version**
```java
void printOwing() {
    printBanner();
    printDetails(getOutstanding());
}

void printDetails(double outstanding) {
    System.out.println("name:    " + name);
    System.out.println("amount    " + outstanding);
}
```
### IDEs and Refactoring
Some IDEs have built-in support for basic refactoring, i.e. automatically renaming all instances of a variable.

Refactoring, even with IDEs can lead to regressions, which should be fixed. Refactoring steps should be followed by regression testing.
- must to regression testing no matter how minor the fix is.

#### Other basic refactoring types
1. [Consolidate Conditional Expression](https://refactoring.com/catalog/consolidateConditionalExpression.html): Combine multiple conditions that lead to the same result into one clear condition, ideally named by a helper method.
2. [Decompose Conditional](https://refactoring.com/catalog/decomposeConditional.html): Extract a complicated condition and each branch’s calculation into well-named methods.
3. [Inline Method](https://refactoring.com/catalog/inlineMethod.html): Replace a method call with its body when the method adds no useful abstraction or clarity.
4. [Remove Double Negative](https://refactoring.com/catalog/removeDoubleNegative.html): Rewrite `!isNot...` conditions as positive conditions such as `is...` to make them easier to read.
5. [Replace Magic Literal](https://refactoring.com/catalog/replaceMagicLiteral.html): Replace an unexplained literal such as `9.81` with a descriptive *named constant* such as `STANDARD_GRAVITY`.
6. [Replace Nested Conditional with Guard Clauses](https://refactoring.com/catalog/replaceNestedConditionalWithGuardClauses.html): Handle exceptional or early-exit cases first with `return`, leaving the normal “happy path” unindented and prominent.
7. [Replace Parameter with Explicit Methods](https://refactoring.com/catalog/replaceParameterWithExplicitMethods.html): Replace a parameter that selects different behaviour with separate, clearly named methods for each behaviour.
8. [Reverse Conditional](https://refactoring.com/catalog/reverseConditional.html): Negate a hard-to-read condition and swap its `if` and `else` branches so the positive case comes first.
9. [Split Loop](https://refactoring.com/catalog/splitLoop.html): Use separate loops when one loop performs unrelated tasks, so each loop has one clear purpose.
10. [Split Temporary Variable](https://refactoring.com/catalog/splitVariable.html): Replace a temporary variable reused for different meanings with separate, purpose-named variables.

#### Code Smells
Code smells are a way to identify refactoring opportunities.

> [!note] Code smell
> A **code smell** is a surface level indication that usually corresponds to deeper system issues. 
> - a smell is quick to spot
> - smells don't always indicate problems
$$
\begin{align}
\\\\\\\\
\end{align}
$$
#### Examples
- [Long Method](https://refactoring.guru/smells/long-method): A method does too many things, so extract coherent parts into small methods with names that explain their purpose.
- [Large Class](https://refactoring.guru/smells/large-class): A class has accumulated too many responsibilities, so split related data and behaviour into focused classes.
- [Primitive Obsession](https://refactoring.guru/smells/primitive-obsession): Primitives or strings represent meaningful domain concepts, so introduce suitable value objects, enums, or classes.
- [Temporary Field](https://refactoring.guru/smells/temporary-field): A field is meaningful only for certain operations, so move it and the related algorithm into a narrower-scope method or helper class.
- [Shotgun Surgery](https://refactoring.guru/smells/shotgun-surgery): One feature change requires many small edits across many classes, so bring the scattered responsibility together.
- [Data Class](https://refactoring.guru/smells/data-class): A class merely exposes data through fields/getters/setters while other classes implement its behaviour, so move relevant behaviour into the class that owns the data.

> [!tip] Periodic refactoring
> **Periodic refactoring** is a good way to pay off technical debt that a codebase has accumulated.
> - technical debt is a metaphor referring to cruft or deficiencies that make it harder to modify and extend the system further.
> - too much refactoring occurs when the benefits don't justify the cost.

Some forms of refactoring are the opposite of each other (i.e. extract method vs inline method).

## 5.6 Assertions
> [!note] Assertions
> **Assertions** are used to define assumptions about program state so that the runtime can verify them.
> - sort of like a sanity check

> [!tip] Assertion failures
> *Assertion failures* indicates possible bugs in the code because the code results in a program state violating an assumption on how the code should behave.
> 
> Upon detecting an assertion failure, the runtime typically takes drastic actions like terminating execution with an error message.
> - safer to stop the execution than continue.
> - runtime can detect **wrong assumptions about expected** code behaviour.
### `assert`
Can use the `assert` keyword when definining assertions.

**Example:** fails when variable `x` does not have value of `0`
```java
x = getX();
assert x == 0 : "x should be 0";
...
```
#### Switching assertions on/off
Enable with:
```bash
java -enableassertions <Class-to-run>

# or

java -ea <Class-to-run>
```
- can check that it is working by inserting a temporary `assert false` statement.


$$
\begin{align}
\\\\
\end{align}
$$
Disable with (**==default behaviour==**):
```bash
java -disableassertions <Class-to-run>
```

> [!warning] JUnit assertions vs Java `assert`
> JUnit assertions are more powerful and customized for testing.
> - JUnit assertions are not disabled by default.
> - use *JUnit assertions in testing*; Java `assert` in *functional code (production code)*.
### Usage of Assertions
**Can be used liberally** in code as performance impact is low and provide additional safety, to confirm that programmer's assumptions are correct.

Not to be used to **do the actual work** because they **can be disabled** $\implies$ can result in program not working correctly, i.e. call to `writeFile()` will not be invoked
- can be turned off for supposed performance gains.
- no necessary code in asserts that can break the program if removed.
```java
assert writeFile() : "File writing is supposed to return true";
```

Suitable for verifying assumptions about **internal invariants, control-flow invariants, preconditions, postconditions** and **class invariants**.
#### Assertions vs Exceptions
Both should be used in code.

| Assertions                                                                            | Exceptions                                                                             |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------- |
| Assertion failures indicate coding mistakes                                           | Raising an exception indicates unusual condition creating by a user or the environment |
| i.e. `null` value returned from method which is not supposed to return `null` at all. | i.e. user inputs wrong input or file needed for program is missing.                    |

## 5.7 Java Streams
Java 8 introduced **lambdas** and **streams**.
- A **lambda** is a concise implementation of a *functional interface* (one abstract method). i.e. `(x) -> x + 1`.
- A **stream** is a sequence of elements supporting aggregate operations. It is **not** a collection and stores no data.
- A pipeline is **source → intermediate ops → terminal op**:
	- *intermediate* (`filter`, `map`, `sorted`, `distinct`) are **lazy** and return a new stream;
	- *terminal* (`collect`, `forEach`, `count`, `reduce`) triggers the work and consumes the stream.
- Streams use **internal iteration**, leave the source unchanged, and can be consumed only once.

#### Example of a stream
```java
List<String> passed = students.stream()
    .filter(s -> s.getScore() >= 50)
    .map(s -> s.getName())
    .collect(Collectors.toList());