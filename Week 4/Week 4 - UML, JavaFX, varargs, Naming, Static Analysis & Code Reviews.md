## 4.1 Design Models
> [!note] Model
> A **model** is a representation of something else.
> - i.e. a class diagram is a model representing software design (with the UML modelling notation).
>   
> **Models** provide a simpler view of a complex entity as it only captures a selected aspect.
> - omission of certain aspects implies that models are abstractions
> - i.e. class diagram captures software design structure without the behaviours
>   

 Hence multiple models of the same entity may be needed to capture it fully
 - additional diagrams are needed to capture *various aspects of software* aside from one or many class diagrams
### Usefulness of Models
##### (a) Analysing complex entities
We can *analyse complex entities* such as the **problem domain** (operational environment) that the software is expected to operate in.
- models of the problem domain can be constructed to aid understanding of the problem to be solved.
- models are created to figure out how the solution is to be built (i.e. an *architecture diagram*).

>[!tip] Architecture Diagram
>An **architecture diagram** depicts the high-level design of a software.
>
>![highlevelArchitecture|470](../assets/highlevelArchitecture.png)
##### (b) Information Communication
Models are used as a visual aid to communicate or relay information among stakeholders, typically used in discussions and documentation.
- architecture diagrams for explaining the high-level design of the software to developers.
- business analysis can utilize use case diagrams to explain the functionality of the system to customers.
- class diagrams (reversed engineered from code) used by new developers to explain the design of components

#### (c) Blueprints
Models can be used as **instructions** for building software.
- senior dev draws class diagram to propose OOP design for software and passes it to junior dev for implementation
- software tool allows users to draw UML diagram and generates the necessary code based on the model.

> [!note] Model-Driven Development (MDD)
> **Model-driven development (MDD)** is an approach to SWE that strives to exploit models as blueprints (i.e. option c). 
> 
> MDD uses models as the primary engineering artifacts when developing software. The system is first created in models, then converted to code using code-generation techniques.
> 
> MDD requires the use of a very expressive modelling notation, which is often *specific to a given problem domain* and necessitates sophisticated tools to generate code and maintain links between models and code.

### UML Models
> [!note] Unified Modeling Language (UML)
> **Unified Modeling Language (UML)** is a graphical notation to describe various aspects of a software system.
> - brainchild of Rumbaugh, Booch and Jacobson (a.k.a. the Three Amigos).
> 
> <br>
>UML is currently the most commonly used modeling notation in the software industry.

**UML Subtypes**
![UML-subtypes|550](../assets/UML-subtypes.png)


## 4.2 Basics of Class and Object Diagrams
Useful to model how objects are "networked" together inside an Object Oriented solution.

Object structures within the same software *can change over time*, based on rules set out by the designer of the software and **not at random**.

> [!note] Class Structure
> A **class structure** is one that exists among relevant classes.
> 
> The rules that object structures need to follow can be illustrated as a class structure.
### Ad-hoc object and class structures
![ad-hoc-class-object-structures|550](../assets/ad-hoc-class-object-structures.png)
- Object structure illustrates *objects* and *how they are connected* together.
- Class structure ***does not allow a direct connection*** between `Genre` and `Author` objects.
- Above two uses ad-hoc notation (not really used in practice)

### Intro to Class and Object Diagrams
> [!tip] Object and Class Diagrams
> UML **Object diagrams** model object structures, while UML **Class diagrams** model class structures.

> [!note] Class Diagram
> **UML Class Diagrams** describe the **structure** and *not the behaviour* of an OOP solution.
> - most often used diagrams in industry for OO modeling.

![object-class-diagrams|550](../assets/object-class-diagrams.png)
### Class Diagrams
Below is the template for classes and an example of a class diagram
![class-diagram-format.png|500](../assets/class-diagram-format.png)

**Code for the example**
```java
class Table {
	Integer number;
	Chair[] chairs = null;
	
	Integer getNumber() {
		// implementation
	}
	
	void setNumber(Integer n) {
		/ implementation
	}
}
```
#### Elements of a class
- `ClassName` $\textemdash$ compulsory
- **attributes** and **methods** (a.k.a. ***operations***) $\textemdash$ these sections are optional and can be omitted if details are not important
	- certain attributes can be omitted if not relevant to to the purpose of the diagram.
	- all methods must be in a single compartment, rather than having multiple.
	- the collection of attributes and methods are known as *members*.

> [!warning] Remark: Order of sections
> The Attributes compartment will always be **above** the Operations/Methods compartment.
> 
> ![classes-compartment-order-placement|600](../assets/classes-compartment-order-placement.png)
#### Visibility and Access Modifiers
> [!note] Visibility
> The **visibility** of attributes and operations are used to ***indicate the level of access*** allowed for each attribute or operation. 
> - visibility depends on the programming language used.
##### UML Visibility Notation (Java)
- `+` $\textemdash$ public
- `-` $\textemdash$ private
- `#` $\textemdash$ protected
- `~` $\textemdash$ package-private (default visibility if *no access modifier specified*)

> [!warning] Remark: UML and visibility
> There is **no default visibility** in UML. If a class diagram *lacks the visibility symbol* for a member, then its **visibility is unspecified**.
> - i.e. ==no notation $\centernot\implies$ package-private==
> - could be undecided or visibility not being important in the diagram
###### Sample Exercise
```java
class Car {
    Engine engine; // defaults to package-private
    private List<Wheel> wheels = null;
    public String model;

    public void drive(int speed) {
        move(speed);
    }

    private void move(int speed) {
        ...
    }
}
```

![car-class-diagram|200](../assets/car-class-diagram.png)
#### Generic Classes
Use the dotted box to show generic classes.
![generic-class-notation|500](../assets/generic-class-notation.png)
#### Static/class-level members
In UML notation, underline denote `static` / class level methods and attributes.
![class-diagram-static-members-eg|150](../assets/class-diagram-static-members-eg.png)
### Associations
> [!note] Associations
> **Associations** are connections between objects in an Object-Oriented solution that interact with each other in a network.
> - i.e. associations form between `Course` object and multiple `Student` objects in a LMS system.

An association requires an object to **keep a reference** to another object, typically in an instance field. Simply receiving an object as a method parameter and using it temporarily creates a dependency too.
**Example**
- `Bot helper;` as an instance field $\implies$ **association**
- Using a `Bot` parameter without storing it $\implies$ **dependency**
- Accessing `Bot.MAX` or calling `Bot.someStaticMethod()` $\implies$ **dependency**

> [!example] Properties of Associations
> 1. Associations in an object structure can **change over time**.
> 	- i.e. there can be new or less `Student` objects for a given `Course` as more of them take or drop it.
> <br>
> 2. Associations among objects can be **generalized** as associations **between corresponding classes** as well.
> 	- i.e. associations between `Course` and `Student` objects $\implies \exists$ association between `Course` and `Student` *classes*.
> <br>
> 3. *Implementation:* We use **instance-level variables** to **implement associations** (i.e. non-static)
> 	- i.e. A `Course` object can have a `students` field of type `List<Student>` containing references to the students enrolled in that course.
#### Showing Associations: Notation
(1) Use a **solid line** to show associations between two classes.
![class-association|450](../assets/class-association.png)
(2) Alternatively, an association can be shown as an attribute instead of a line.
- the format is `name: type [multiplicity] = default value`

> [!warning] Important Remark for Association Notation
> Use either the line or the attribute, but **not both**.
> - lines are preferred as they are easier to spot.
##### Example
- `isOn:Square = null`
- `squares:Square[100]`

![association-square-multiplicity-eg|550](../assets/association-square-multiplicity-eg.png)
##### Correct use of Notations
![correct-notations-associations|300](../assets/correct-notations-associations.png)

#### Association Decorations
Association Decorations include:
- association labels
- association roles
- navigability
- multiplicity
##### 1. Association Labels
> [!note] Association Labels
> **Association Labels** describe the meaning of the association. The ***arrow head*** indicates the **direction** in which the label is to be read.
> 
> ![association-label|400](../assets/association-label.png)

Optional to put this for both Class Diagrams and CCDs.
###### Example: Admin and Student
Association labels describing the same relationship.
![association-label-eg|500](../assets/association-label-eg.png)
- `Admin` object uses a `Student` object $\implies$ `Admin` class is associated with `Student` class (based on *Property 2*).
- `Student` object is used by an `Admin` object $\implies$ `Admin` class is associated with `Student` class.
##### 2. Association Roles
> [!note] Association Role
> An **association role** indicates the role played by the classes in the association relationship.
> 
> - Association roles are ***optional to be shown***. They are used for differentiating multiple associations between the two classes.
> 
> ![association-role|400](../assets/association-role.png)

###### Example: Husband and Wife
![association-role-husband-wife|270](../assets/association-role-husband-wife.png)
- *Man* is the husband of the *Woman* and *Woman* is the *wife* of the `Man`
	```java
	class Man {
		Woman wife;
	}
	
	class Woman {
		Man husband;
	}
	```

###### Example of 3 associations: Flight and Airport
![association-role-flightAirport|270](../assets/association-role-flightAirport.png)
- `Flight` from `Airport`, `Flight` to `Airport` and `Flight` transits `Airport`.
	```java
	class Flight {
		Airport from;
		Airport to;
		Airport transit;
	}
	```

##### 3. Navigability
When classes are associated, it does not mean that both objects of the classes take part in an instance of the association that reference each other.

> [!note] Navigability
> **Navigability** indicates whether an object at one end of an association can access the associated object(s) at the other end.
> - how do we navigate from one object to another in a given direction by following the reference (if any).

> [!tip] Direction of Navigability
> Navigability can be ***unidirectional or bidirectional***.
> - **unidirectional**: `Box b` has a reference to `Rope r`, but `r` does not have a reference to `b`. One can navigate from `b` $\to$ `r` but not the other way round.
> - **bidirectional**: `b` has a reference to `r` and `r` has a reference to `b`. Navigation is possible in both directions of the association, `b` $\leftrightarrow$ `r`.

> [!warning] Remark
> Two separate *unidirectional associations* in *opposite* directions **do not add up to** a single **bidirectional association**.
> 
> ![two-unidirectional-vs-bidirectional-navigability|600](../assets/two-unidirectional-vs-bidirectional-navigability.png)

###### Showing Navigability
We can use **arrowheads** to show the navigability of an association.

> [!warning] Remark
> The arrowhead itself and **not the entire arrow** denotes navigability. The line itself denotes association.
> 
> Thus, navigability is an *extra annotation* added to an association line.

Navigability can be shown in both class and object diagrams.

**Example:** Navigability in Object Diagrams
- `Logic` is associated and is aware/knows of the two `Minefield` objects

![navigability-eg-logicMinefieldObjects|250](../assets/navigability-eg-logicMinefieldObjects.png)
##### 4. Multiplicity
> [!note] Multiplicity
> **Multiplicity** is an aspect of an OOP solution dictating how many objects take part in a given association.
> 
> ![multiplicity|350](../assets/multiplicity.png)
###### Implementing Multiplicity
**i. Optional Associations** $\textemdash$ use of a instance-level variable for a `0..1` multiplicity.
- variables hold a reference to a single object or `null` (i.e. `0`) $\implies$ `Logic` contains `0` or `1` minefield objects.
	```java
	class Logic {
		Minefield minefield;
		// ...
	}
	
	class Minefield {
		// ...
	}
	```

**ii. Compulsory Associations** $\textemdash$ use of a variable to implement a `1` multiplicity.
- variables must hold a reference to exactly one object $\implies$ `Logic` contains exactly a single `ConfigGenerator` object (provided not set to `null`).
	```java
	class Logic {
		ConfigGenerator cfg = new ConfigGenerator();
	}
	```

iii. **Other multiplicities** $\textemdash$ use a suitable data structure (i.e. Arrays, ArrayLists, HashMaps, Sets etc.)
- recall that square brackets represent a collection of objects.
```java
class MineField {
	Cell[][] cell; 
}
```

###### Commonly-used Multiplicities
- **Optional**: `0..1`
- **Compulsory**: `1`
- **0 or more objects:** `*`
- **Number of linked objects within `n` to `m` inclusive:** `n..m`
###### Example
![multiplicity-practice|500](../assets/multiplicity-practice.png)

- A `Professor` is a supervisor for 0 to 5 students.
- Each `Student` must be supervised by exactly 1 professor.
- Each `Admin` can manage any number of of `Professor`s (as staff) and `Student`s, including none.
- Each `Professor` or `Student` can be managed by any number of `Admin`s, including none.

> [!warning] Remark
> There is no default multiplicity is UML. If the multiplicity of an association is absent, it is **not specified.**
#### Exercise for Association Annotations
*Diagram*
![association-annotations-exercise|600](../assets/association-annotations-exercise.png)
Navigability is from `Box` to `Item`.
- arrowhead is added on top of the line.
- `parts` is an array of size `10`, so we can put up to `10` objects. We can also add the association role (usually the variable name).
- unless stated specifically (to be exactly `1`), the multiplicity of `spareItem` is `0..1`

```java
class Box {
    private Item[] parts = new Item[10];
    private Item spareItem;
    private Lid lid; // lid of this box
    private Box outerBox;

    public void open() {
        // ...
    }
}
```

```java
class Item {
    public static int totalItems;
}
```

```java
class Lid {
    Box box; // the box for which this is the lid
}
```
### Object Diagrams
> [!note] Object Diagram
> An **Object diagram** shows *object structure* at a *given point in time*. It shows a concrete snapshot of the class structure at a given moment by depicting instances (i.e. objects) and how they are linked.
> 
> Object diagrams are the **instantiations** of class diagrams.
#### Old Example
![object-class-diagrams|550](../assets/object-class-diagrams.png)
#### Object Diagram Properties
Object Diagrams share a notation similar to that of class diagrams.

![object-diagram-notation|150](../assets/object-diagram-notation.png)

> [!example] Properties of Object Diagrams
> 1. The **class and instance names** are **underlined** (i.e. <u>`car1:Car`</u>).
> 	- <u>`objectName:ClassName`</u> : an instance of `ClassName`, which is identified as `objectName`.
> <br>
> 2. Objects can show the value of attributes using the `attribute:value` syntax.
> 	- visibility and attribute types are **omitted** $\implies$ can be implied from class diagram
> 	- class-level attributes / static properties are **omitted**, since they below to the class and not the object
> 	- *attributes compartment* **can be omitted** if not relevant to the purpose of the diagram.
> <br>
> 3. *Operations compartment* is **fully omitted**, since we don't care about behaviour or available operations.
##### Exercise: Book

![object-diagram-book-eg|150](../assets/object-diagram-book-eg.png)

```java
class Book {

    private double price;
    private int pageCount;

    Book(double price, int pageCount) {
        // ...
    }
}

// somewhere else in the code
Book myBook = new Book(13.5, 200);
```
#### Associations
**Similarities with CDs**
Similar to in Class Diagrams, associations are shown using solid lines.

![object-diagram-association|300](../assets/object-diagram-association.png)

**Differences from CDs**
Unlike Class Diagrams, object diagrams don't show:
- *inheritance relationships* $\textemdash$ hierarchies defined in classes, so not necessary to show
- *multiplicity constraints*  $\textemdash$ dealing with a bunch of objects, not classes
- *abstract classes and interfaces* $\textemdash$ cannot be instantiated
- *dependencies* $\textemdash$ exist between classes and not objects.

Association roles and labels are typically omitted. Include them when needed to distinguish **different associations** between **objects** of the **same classes**.
#### Notation Differences
- Object Diagrams **show objects** instead of classes
	- instance name may or may not be shown
	- format is <u>objectName:ClassName</u>, with the colon delimiting the object and class names, with them being underlined

- **Methods** are **omitted** in Object Diagrams

- **Multiplicies** are **omitted** in Object Diagrams (because association line represents a connection from exactly one object to exactly one object)

- Multiple object diagrams can correspond to a single diagram

- When a class diagram has an inheritance relationship, the object diagram should show either the object of the parent class or the object of the child class, but not both.

	![object-diagram-inheritance|500](../assets/object-diagram-inheritance.png)

- Association labels or roles are **omitted** unless they add value.
	- must provide more info that is not already present in the diagram.

#### Exercise for Association Annotations
Following the earlier exercise of the Class Diagram relating `Box`, `Lid` and `Item`.

![obj-diagram|350](../assets/obj-diagram.png)

## 4.3 Intermediate Class Diagrams

Class diagrams can show different types of relationships between classes $\textemdash$ including inheritance, compositions, aggregations and dependencies.
### Notes

> [!note] UML Notes
> **UML Notes** can augment UML diagrams with additional information and can be shown either connected to a particular element or not connected at all.
> 
> ![UML-note-eg|400](../assets/UML-note-eg.png)

> [!note] Constraint**
> A **constraint** can be provide inside a note within curly braces. We can use natural language or formal notation to specify constraints.
### Modelling Inheritance Relationships
A superclass is said to be more general than its subclass. Conversely, the subclass is said to be more specialized than its superclass.

## 4.5 Varargs
> [!note] Variable Arguments
> **Variable Arguments** (varargs) let a method accept **zero or more arguments** of a specified type, using `Type... name`.

#### Example
`search()` method can be called with no or any number of arguments.
- `search()`
- `search("book", "paper")`
```java
public static void search(String... keywords) {
   // method body
}
```

- **its just an array:** Java *packs the arguments* into an array. Inside `search()`, `keywords` is of type `String[]`. With no arguments, it is empty.
	- **An existing array also works:** `search(new String[]{"book", "paper"});`.
- **Only one varargs parameter, placed last:** ordinary parameters can come before it. For example, `printScores(String player, int... scores)` requires a player name, followed by zero or more scores:

	```java
	public static void printScores(String player, int... scores) {
		System.out.println(player + ": " + java.util.Arrays.toString(scores));
	}
	
  printScores("Alice");         // player = "Alice", scores = []
  printScores("Alice", 10, 20); // player = "Alice", scores = [10, 20]
	```

- **Avoid overloading varargs methods:** calls can become confusing or ambiguous.

## 4.6 Code Quality: Naming
Why we should name things properly:
- **improves** the **readability** of the code
- **reduces bugs** caused by **ambiguities** regarding the *intent of variables/methods*.

### <u>Basic</u>: Nouns for things; Verbs for actions
> [!quote] Clean Code
> Every system is built from a domain-specific language designed by the programmers to describe that system. *Functions* (or methods) are the *verbs* of that language, and *classes* are the *nouns*.
> 
> *~ Robert C. Martin, Clean Code: a handbook of agile software craftsmanship*

1. Use **nouns** for **classes and variables** and **verbs** for **methods and functions**.
	- class names should be a *noun* or a *noun phrase*.
#### Example
| Name for a | **Bad** ❌                                                                      | **Good** ✅     |
| ---------- | ------------------------------------------------------------------------------ | -------------- |
| Class      | `CheckLimit`, as it sounds like an *action* (which should be left to a method) | `LimitChecker` |
| Method     | `result()`, as every method will return a result anyways                       | `calculate()`  |

2. Distinguish between single and multi-valued variables (using singular or plural).
	```java
	Person student;
	ArrayList<Person> students;
	```
### <u>Basic</u>: Use standard words
Use **correct American spelling** in names.
- *Avoid* texting-style spelling (i.e. "I don't know" is preferred over "idk").
- *Avoid* using foreign words, slang or names only **meaningful in specific contexts** $\implies$ readers cannot understand.
### <u>Intermediate</u>: Use names to explain
1. Names should explain the named entity to the reader accurately and at a sufficient level of detail. They're not only used for differentiation purposes.
	- should be descriptive enough to be understood.
#### Example

| **Bad** ❌                          | **Good** ✅                    |
| ---------------------------------- | ----------------------------- |
| `processInput()` (what 'process'?) | `removeWhiteSpaceFromInput()` |
| `flag`                             | `isValidInput`                |
| `temp`                             |                               |

2. If a name has multiple words, then they should be in a sensible order
	- i.e. `orderBySize()` instead of `bySizeOrder()` for a method's name

3. Don't use numbers or casing to distinguish names.

| Bad** ❌            | **Bad** ❌        | **Good** ✅                    |
| ------------------ | ---------------- | ----------------------------- |
| `value1`, `value2` | `value`, `Value` | `originalValue`, `finalValue` |

### <u>Intermediate</u>: Name lengths
Names should **not** be too lengthy or too short.
- short names are usually even worse because they *don't explain stuff*.
- if abbreviations or acronyms are to be used, use them **consistently** and explain their full meaning at an obvious location (i.e. glossary).
##### Guidelines
- Short names work when their meaning is clear: `i` for a loop counter, `x` for a coordinate.
- Descriptive names help when the purpose is less obvious: `remainingAttempts` is clearer than `ra`.
- Long names become unhelpful when they add redundant words: `customerName` is usually sufficient instead of `theNameOfTheCustomer`.

### <u>Intermediate</u>: Avoid Misleading Names
1. ==🟡**Related things** should be **named *similarly***,== while **unrelated things** should be named *differently*.
#### Example
Consider these variables:
- `colorBlack`: hex value for color black ❌ (should be `hexForBlack`)
- `colorWhite`: hex value for color white ❌ (should be `hexForWhite`)
- `colorBlue`: number of times blue is used ❌ (should be `blueColorCount`)
- `hexForRed`: hex value for color red

<u>Misleading ones:</u>
- `colorBlue` is named similarly to `colorBlack` and `colorWhite`, but it represents something of a different purpose.
- `hexForRed` is named very differently from `colorBlack` and `colorWhite`, even though it has a *very similar purpose* to the two.

2. ==🟡**Avoid misleading and ambiguous names**== (ones with multiple meanings, hard to pronounce).

| **Bad**                  | **Good**                                              | Reason                                                                                                    |
| ------------------------ | ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `phase0`                 | `phaseZero`                                           | Is that zero or letter O?                                                                                 |
| `rwrLgtDirn`             | `rowerLegitDirection`                                 | Hard to pronounce (and maybe known only to author)                                                        |
| `right`, `left`, `wrong` | `rightDirection` ,`leftDirection` ,`wrongResponse`    | does `right` mean 'correct' or is it 'opposite of 'left'?                                                 |
| `redBooks`, `readBooks`  | `redColorBooks`, `booksRead` (very clearly an action) | `red` and `read` (past tense) sound the same                                                              |
| `FiletMignon`, `鸡蛋`      | `egg`                                                 | If the requirement is just a name of a food, `egg` is a much easier choice to type/say than `FiletMignon` |
## 4.7 Static Analysis
> [!note] Static Analysis
> **Static analysis** is the analysis of code without actually executing it, which can find useful information like unused variables, unhandled exceptions, style errors (i.e. `checkStyle`) and statistics.
> - i.e. highlighting of unused variables in IDE

Static refers to the fact that code is **analyzed without execution**. 

Dynamic analysis on the other hand requires code to be run to gather additional information such as performance characteristics (i.e. `valgrind`, which is a memcheck tool).

> [!tip] Static Analyzers
> High-end static analysis tools (i.e. static analyzers) can perform more complex analysis such as locating potential bugs, memory leaks and inefficient code structures.
> - i.e. `checkStyle`, PMD, FindBugs

> [!note] Linters
> **Linters** are a ***subset of static analyzers*** that specifically aim to locate areas of code that can be made cleaner.
#### Impact of AI on static analyzers
1. **Lower learning curve** $\textemdash$ agent can handle setting up `checkStyle`, writing a custom rule or clearing violations. AI-written code also rarely violates style rules to begin with, so there will also be less use for linters.
2. An analyzer **reliably checks** specific rules, such as whether a variable is unused. An AI reviewer may spot a problem in one review and *miss it in another*. This makes analyzers **more dependable** for deciding whether code changes can be merged in PRs.
3. Analyzers **can help AI tools** as well. Agent can run analyzer on its code to fix what it flags. Also, static analyzers can detect violations via rules, rather than a written instruction given to an agent (i.e. `AGENTS.md`).
4. Deciding which **rules to implement** is still **up to the programmer** (human-in-the-loop) $\textemdash$ People must choose which analyzer rules matter. Too many warnings can cause developers to ignore even the useful ones.
## 4.8 Code Reviews
> [!note] Code Review
> **Code review** is the *systematic examination* of code with the intention of finding where it can be improved.
### Forms of Code Review
1. **Pull Request (PR) reviews** $\textemdash$ use project mgmt platforms like GitHub and BitBucket to allow new code to be proposed and provide mechanisms to review the code.
<br>
2. **Pair Programming** $\textemdash$ involves two programmers working on the same code at the same time $\implies$ implicit review of code by other member.
<br>
3. **Formal Inspections** $\textemdash$ involves a group of people systematically examining project artifacts to discover defects (i.e. PE). Inspection team's members play various roles:
	- author $\textemdash$ creator of the artifact
	- moderator $\textemdash$ planner and executor of the inspection meeting
	- secretary $\textemdash$ recorder of inspection findings
	- inspector or reviewer $\textemdash$  inspects or reviews artifact

> [!success] Advantages of Code Review over testing
> - can detect **functionality defects** and **other problems** such as coding standard violations.
> - can verify **non-code artifacts** and **incomplete code**.
> - **doesn't require** *test drivers* (code that calls SUT with params) or *stubs*.

> [!fail] Disadvantage of Code Review
> - manual process, which is **error-prone**
#### Impact of AI on Code Reviews
- **reading every line of code is no longer realistic** $\textemdash$ need to decide what to read and what too skim. Spend attention on where a mistake is expensive or hard to undo $\implies$ code that touches data or user accounts.
- tools do **half of the tedious reviewing process** $\textemdash$ check every PR line w/o running out of time. Style slips, unused variables and null problems can be fixed by them.
- **more focus on some things and less on others** $\textemdash$ focus would be on AI solving a slightly different problem than the ones that one asks about.
