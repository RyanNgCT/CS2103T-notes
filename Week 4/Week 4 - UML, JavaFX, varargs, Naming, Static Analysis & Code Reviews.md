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

##### (c) Blueprints
Models can be used as **instructions** for building software.
- senior dev draws class diagram to propose OOP design for software and passes it to junior dev for implementation
- software tool allows users to draw UML diagram and generates the necessary code based on the model.

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!note] Model-Driven Development (MDD)
> **Model-driven development (MDD)** is an approach to SWE that strives to exploit models as blueprints (i.e. option c). 
> 
> MDD uses models as the primary engineering artifacts when developing software. The system is first created in models, then converted to code using code-generation techniques.
> 
> MDD requires the use of a very expressive modelling notation, which is often *specific to a given problem domain* and necessitates sophisticated tools to generate code and maintain links between models and code.

Diagrams show the shape of design **faster** than some prose or code can $\textemdash$ allows one to get a quick grasp of what the code is doing.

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
![class-diagram-format.png|450](../assets/class-diagram-format.png)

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
$$
\begin{align}
\\
\end{align}
$$
##### Correct use of Notations
![correct-notations-associations|300](../assets/correct-notations-associations.png)

#### Association Decorations
Association Decorations include the following which will be described below.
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

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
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

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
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
> There is **no default multiplicity** in UML. If the multiplicity of an association is absent, it is **not specified.**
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
$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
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
$$
\begin{align}
\\\\\\\\
\end{align}
$$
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

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
## 4.3 Intermediate Class Diagrams
### Notes and Modelling Structure

> [!note] UML Notes
> **UML Notes** can augment UML diagrams with additional information and can be shown either connected to a particular element or not connected at all.
> 
> ![UML-note-eg|420](../assets/UML-note-eg.png)

> [!note] Constraint*
> A **constraint** can be provide *inside a note within curly braces*. We can use natural language or formal notation to specify constraints.
> 
> ![constraint-example|350](../assets/constraint-example.png)
#### Modelling
Class diagrams can show different types of relationships between classes $\textemdash$ including **inheritance, compositions, aggregations and dependencies** (as discussed below).
### 1. Inheritance
> [!tip] Inheritance
> Inheritance allows us to define new classes based on an existing class.
> - i.e. use the attributes and functionality already provided by `Report` to define an `EvaluationReport` class, so that there is no duplication of attributes and behaviours $\implies$ `EvaluationReport` inherits from its parent `Report`.

A superclass (i.e. parent) is said to be **more general** than its subclass (i.e. child). 
- Conversely, the subclass is said to be **more specialized** than its superclass.

Applying inheritance to a group of similar classes can result in **commonalities extracted** into *more general classes.*
- `Man` and `Woman` behave similarly, but we cannot **replace** them with a more general `Person` class $\implies$ need to still differentiate between the two for other aspects.
- Solution is to create `Person` as a superclass to contain code that both `Man` and `Woman` will inherit from.

Inheritance often means that the *derived class* is a **type of** the *base class*, producing an **==🟡"is-a" relationship==**. The derived class is called a **subtype**, and the base class a **supertype**.
- not always true, but we can assume that $\boxed{\text{inheritance} \implies \text{sub-type relationship}}$
- `Man` is-a `Human` and `Woman` is-a `Human`.

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
> [!note] Inheritance trees/hierarchies
> Inheritance relationships through a chain of classes can result in **inheritance hierarchies** (a.k.a. *inheritance trees*).
> - triangle points towards the parent/superclass
> 
> ![inheritance-trees|420](../assets/inheritance-trees.png)

> [!note] Multiple inheritance
> **Multiple inheritance** is when a class directly inherits from multiple classes. Multiple inheritance is *allowed in some languages* like Python and C++ but **not** in Java and C#.
> 
> ![multiple-asset-inheritance|370](../assets/multiple-asset-inheritance.png)

A change in a superclass *may* result in changes in its subclasses because the latter inherits the former's behaviour.
#### Modeling inheritance
Use a **triangle with a solid line** (⚠️ **not** an arrow) to indicate class inheritance.
- does not matter if triangle is filled or hollowed (though hollowed is more common).

![inheritance-notation|120](../assets/inheritance-notation.png)

Inheritance is also **possible** with **generics**.
- use the `<<bind>>` keyword to indicate the dependency results from binding `Foo<String>` to `Foo<T>` or using the annotation `Foo<T -> String>` to clarify such a dependency.

	![inheritance-generics-eg|400](../assets/inheritance-generics-eg.png)

	```java
	Foo<string> newGoo = new Goo();
	```
### 2. Composition
> [!note] Composition
> A **composition** is an association that represents a **whole-part relationship**.
> - i.e. a chess board *consists of* squares.
$$
\begin{align}
\\\\\\\\
\end{align}
$$
#### Basic Properties of Composition
**Composition** *implies* that:
1. when the whole is destroyed, then the parts are destroyed as well $\implies$ part cannot exist without the while
2. there **cannot** be *cyclical links*
#### Example
<u>Class diagram</u>
```plantuml
@startuml
hide empty members
scale 1.5
class Folder

Folder "1" *--> "0..*" Folder : sub-folder
@enduml
```
<u>Object diagram</u>
- `F` owns `subF`; the reverse link cannot exist.
- if `F` is deleted, then `subF` will also be deleted accordingly.

```plantuml
@startuml
left to right direction

object "<u>F : Folder</u>" as F
object "<u>subF : Folder</u>" as subF

F *--> subF : sub-folder
subF *-[#red,dashed]--> F : <color:red>cannot exist</color>
@enduml
```
#### Other Properties of Composition
Composition relationships are **context-dependent**.
- `EmailSubject` cannot exist without `Email` when the application in question sends emails.
- However, `EmailSubject` may exist without `Email` when gathering analytics about email subjects.

**Cascading deletion** alone does not prove composition.
- Objects that are deleted together $\centernot\implies$ composition
- i.e. `Person` object gets deleted when `Task` objects are deleted $\centernot\implies$ that $\exists$ a composition between `Person` and `Task`.
- for a composition to exist, `Person` must be an ***integral part* of `Task`** in the context of the **association** at the conceptual level.

> [!success] Benefits of tracking composition r/s
> - **maintain data integrity** in the system $\implies$ need to have extra care in implementation that parts are deleted when the whole is removed.
#### Implementing Composition in code
**Composition** is implemented using a ==🟡**normal attribute variable**==. Rules are that:
- **part objects** are **deleted** when the whole object is deleted
- ideally, part objects should **not be visible** to the *clients of the whole object*

```java
class Email {
	private Subject subject;
}
```
- `Email` is the whole and `Subject` is the part, so when `Email` is nuked, its `Subject` follows as well.
#### Composition Notation
*Notation*: Use a **solid diamond** with an association line to denote composition.

![composition-notation|230](../assets/composition-notation.png)

>[!warning] Differences between Composition and Aggregation
>Distinction is blurred, so we should **omit** the aggregation symbol altogether because it brings more confusion than clarity.
### 3. Aggregation
> [!note] Aggregation
> **Aggregation** represents a container-containee relationship, which is weaker than *composition*.
>- i.e. `SportsClub` is a container for `Person`s who are members of the club. But `Person`s ***can survive*** w/o the `SportsClub`. 

Aggregation is similar to composition, but the *containee object* **can exist** after its *container* is **deleted**.

#### Example: `Team` and `Person`
```java
class Team {
    Person leader;
    // ...
    void setLeader(Person p) {
        leader = p;
    }
}
```
- `Team` contains a `Person` who is the team leader, but the `Person` won't be deleted once the team is disbanded
#### Aggregation Notation
*Notation*: use a **hollow diamond** with an association line to denote aggregation.

![aggregation-notation|300](../assets/aggregation-notation.png)

### 4. Dependencies
> [!note] Dependency
> A **dependency** is the need for one class to depend on another w/o having a direct association in the same direction.
> - looking for non-obvious dependencies.
> - dependencies are *weaker* than associations.
#### Causes of dependencies
1. A class *accessing* a **class level member** (i.e. constant) of another. (`Course → Registrar`)
	```java
	class Registrar {
	    public static final int MAX_COURSE_CAPACITY = 100;
	}
	
	class Course {
	    private String courseCode;
	
	    public int getMaxCapacity() {
	        return Registrar.MAX_COURSE_CAPACITY; // accesses Registrar variable
	    }
	}
	```
<br>
2. Interactions between objects don't have a **long-term** link between them. (`Foo → Bar`)
	- transient interactions between objects; no long-term relationship (i.e. `Foo` temporarily uses a `Bar` object within `calculate`, without storing a reference to it).
	- using the class type as a parameter type.

	```java
	class Foo {
		int calculate(Bar bar) {
			return bar.getValue();
		}
	}
	
	class Bar {
		int value;
		
		int getValue() {
			return value;
		}
	}
	```
<br>
3.  Creating an object without retaining it in a field. (`Foo → Bar`)
	```java
	class Foo {
		void createBar() {
			// newBar is a local variable -> no reference once method is done.
			Bar newBar = new Bar();
		}
	}
	
	class Bar {
		// stuff
	}
	```
<br>
3. Using another class as its **return type**. (`Foo → Bar`)
	```java
	class Foo {
		Bar getResult() {
			return new Bar("Hello");
		}
	}
	
	class Bar {
		String str;
		Bar(String str) {
			this.str = str;
		}
	}
	```
<br>
4. Declaring, throwing or catching **exception** types. (`Foo → CustomException`)
	```java
	class Foo {
		void validate(int value) throws CustomException {
			if (value < 0) {
				throw new CustomException();
			}
		}
		
		void run() {
			try {
				validate(-1);
			} catch (CustomException e) {
				// handle the exception
			}
		}
	}
	
	class CustomException extends Exception {
		// stuff
	}
	```
<br>
5. Checking or **casting** to another class type. (`Foo → Bar`)
	```java
	class Foo {
		int castObject(Object obj) {
			Bar bar = (Bar) obj; // casts the reference to Bar
			return bar.getValue();
		}
	}
	
	class Bar {
		int value;
		int getValue() {
			return value;
		}
	}
	```

#### Dependency Notation
*Notation*: Use **dashed arrow** to show dependencies.
![dependency-notation|300](../assets/dependency-notation.png)

<u>Examples</u>
![dependency-example|470](../assets/dependency-example.png)
#### Dependencies vs other relationships
**Association** is a relationship resulting from one object keeping a reference to another (i.e. storing another object's instance variable).
- this r/s also *==🟡creates a dependency==*, but we don't show it if the association is already indicated in the diagram $\implies$ does not value-add to diagram.

**Inheritance** results in a *==🟡dependency==* from child to parent class, but we don't show this, since we already have the inheritance notation.

> [!warning] Remark: use of dependency arrow
> We use the **dependency arrow** only if it has not already been captured by the diagram in some other way.
> 
> | Redundant dependency arrow                                                                                                                                                                    | Redundant dependency arrow                                                                                                                                                                    | Dependency arrow adds useful information                                                                                                                                                                                          |
| --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ![](https://nus-cs2103-ay2627-s1.github.io/website/book/uml/classDiagrams/dependencies/what/images/incorrectDependencyWithAssociation.png)  <br>The association *already implies* dependency. | ![](https://nus-cs2103-ay2627-s1.github.io/website/book/uml/classDiagrams/dependencies/what/images/incorrectDependencyWithInheritance.png)  <br>The inheritance *already implies* dependency. | ![](https://nus-cs2103-ay2627-s1.github.io/website/book/uml/classDiagrams/dependencies/what/images/correctDependencyWithAssociation.png)  <br>The dependency arrow shows a dependency **not already implied** by the association. |
### Modeling class-like entities
#### i. Enumeration
> [!note] Enumeration
> An **enumeration** is a fixed set of values that can be considered as a data type. It is useful when otherwise using a regular data type like `int` or `String` would allow **invalid values** to be assigned to a variable.
##### Motivation
Using an `int` for priority allows invalid values like `9`, outside the allowable range of {`0`, `1`, `2`}.

An enum `Priority { HIGH, MEDIUM, LOW }` restricts it to the three valid levels, with the compiler rejecting other values.

##### Enumeration Notation
*Notation*: Use the `<<enumeration>>` built-in classifier to denote the enumeration.

![enum-notation|150](../assets/enum-notation.png)

$$
\begin{align}
\\
\end{align}
$$
##### Example
- can just use the enumerations directly in the class diagram to show associations, then display them on the side.

	![enum-example|550](../assets/enum-example.png)

##### Enumeration Exercise
Show (in UML notation) an enumeration called `WeekDay` where the value can only be `Monday` ... `Friday`.

![enum-exercise|150](../assets/enum-exercise.png)
#### ii. Abstract Class
> [!note] Abstract Class
> An **abstract class** cannot be **instantiated**, but it can be subclassed. We use this when a class is merely a representation of commonalities amongst its subclasses, but it doesn't make sense for it to be instantiated.
> - i.e. `Animal` class can be abstract because it has subclasses `Cat`, `Dog` and `Horse`that implement it.

> [!note] Abstract method
> An **abstract method** is a method signature without the method implementation.
> - i.e. `move()` for `Animal` is abstract because it's better to let the subclasses implement how to they move based on the actual subtype.

> [!tip] Making of an abstract class
> A class that **has an abstract method** becomes an **abstract class** because its definition is incomplete and it is not possible to create objects using the imcomplete class definition.
##### Notation for Abstract Classes
*Notation*: Use italics of `{abstract}` keyword to denote abstract class and methods.
- the `{abstract}` keyword is **preferred**.

	![abstract-class-notation|420](../assets/abstract-class-notation.png)

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
#### iii. Interfaces
> [!note] Interface
> **Interface** are behavioural specifications, which are a collection of method specifications.
> 
> A class that implements the interface is able to support behaviours specified by said interface.
> - a contract of a service, without the need to know the underlying implementation of the service provided.

```java
// interface -> the contract
interface SalariedStaff {
	void setSalary(double newSalary);
	double getSalary();
}
```

```java
class AcademicStaff implements SalariedStaff {
	private String name;
	private double salary;

	@Override
	void setSalary(double newSalary) {
		salary = newSalary;
	}
	
	@Override
	double getSalary(){
		return salary;
	} 
}
```

A class implementing inheritance results in a **"is-a" relationship.**, similar to inheritance.
- i.e. `AcademicStaff` is a `SalariedStaff`

```java
SalariedStaff ss = new AcademicStaff();  // works
```

##### Interface Notation
*Notation*: Similar to a class, with the `<<interface>>` built-in classifier. Use of a dashed lined with a triangle to denote interface.

![interface-notation|300](../assets/interface-notation.png)

#### iv. Association Class
> [!note] Association Class
> An **association class** represents *additional information* about an **association** relationship. It is a normal class that plays a special role.

*Example:* A `Marriage` association class stores information about the relationship between `Man` and `Woman`, such as the marriage date. Such an attribute is own by the association, rather than specifically by either object.

1. An **association class** can be implemented as a normal class, with **variables** to represent the endpoints of the association.

> ##### Example: `Transaction` class for two `Persons` $\textemdash$ buyer and seller
> ```java
> class Transaction {
> 	Person buyer;
> 	Person seller;
> 	Date date;
> 	String receiptNumber;
> 	
> 	Transaction(Person buyer, Person seller, Date date, String receiptNumber) {
> 		// init fields
> 	}
> }
> ```

2. Suitability for an association class **depends on the context**.
	![association-class-suitability|400](../assets/association-class-suitability.png)
	- (c) is not suitable in this case since `Mileage` is a property of just the `Car` and is not specific to the association btwn `Driver` and `Car`.
	- can be an association class if rephrased to: `Total distance the car has been driven by a driver`

##### Association Class Notation
*Notation*: use a dashed lines as an association link. This *should touch* the association line.

![association-class-notation|250](../assets/association-class-notation.png)

#### v. Stereotypes
> [!note] Stereotypes
> **Stereotypes** are a lightweight extension mechanism for adding domain-specific meaning to existing UML elements ==🟡without changing the core UML language==.
> 
> They label elements like classes, objects, relationships with roles or semantics *beyond the default interpretation*, i.e. `<<create>>`, `<<entity>>` and `<<facade>>`, to help readers understand the intent, architectural responsibilities or usage patterns by **enriching them with contextual meaning**.

`<< >>` notation is also used to denote ==🟣built-in classifier kinds like `<<interface>>` and `<<enumeration>>`==, which are closer to *keywords*.
- removing this keywords, changes the type of the element into a *regular class*.

Stereotypes on the other hand are ***optional information*** that <u>don't change the underlying UML element</u>.

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
## 4.4 JavaFX
> [!note] JavaFX
> **JavaFX** is a Java library for building desktop **graphical user interfaces (GUIs)**.

- **Structure:** a `Stage` (window) displays a `Scene`, which contains a *tree* of `Node`s (UI components, e.g. buttons and labels). See [Part 1](https://se-education.org/guides/tutorials/javaFxPart1.html).
- **Event-driven:** event handlers respond to user actions, e.g. button clicks. See [Part 3](https://se-education.org/guides/tutorials/javaFxPart3.html).
- **FXML:** defines the UI layout in XML, separating it from Java controller code; **Scene Builder** edits the layout visually. See [Part 4](https://se-education.org/guides/tutorials/javaFxPart4.html).
- **CSS:** customizes appearance of the GUI using colours, fonts and borders. See [Part 5](https://se-education.org/guides/tutorials/javaFxPart5.html).

## 4.5 Varargs
> [!note] Variable Arguments
> **Variable Arguments** (varargs) let a method accept **zero or more arguments**.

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

$$
\begin{align}
\\
\end{align}
$$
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
$$
\begin{align}
\\\\
\end{align}
$$
## 4.8 Code Reviews
> [!note] Code Review
> **Code review** is the *systematic examination* of code with the intention of finding where it can be improved.
### Forms of Code Review
1. ==🟡**Pull Request (PR) reviews**== $\textemdash$ use project mgmt platforms like GitHub and BitBucket to allow new code to be proposed and provide mechanisms to review the code.
<br>
2. ==🟡**Pair Programming**== $\textemdash$ involves two programmers working on the same code at the same time $\implies$ implicit review of code by other member.
<br>
3. ==🟡**Formal Inspections**== $\textemdash$ involves a group of people systematically examining project artifacts to discover defects (i.e. PE). Inspection team's members play various roles:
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
