## Object-Oriented Programming: Classes and Objects
### 1.1a Introduction
> [!note] Object-Oriented Programming
> **OOP** is a programming paradigm, which guides programmers to analyze programming problems and structure solutions in a specific way.
> - modelled after how objects are in the real world

Division of programming languages into two parts as follows:

| Data                                                                                      | Operations / Procedures on Functions                                  |
| ----------------------------------------------------------------------------------------- | --------------------------------------------------------------------- |
| - static and immutable, stateful<br><br>- collections of data stored in *data structures* | no lasting state stored, only useful in ability to *affect* the data. |

> [!warning] Remarks
> Functions and data structures are the *basic elements* of software design.
> 
> OOP (re)structures operations and data into modular `Objects` at a higher level (i.e. abstraction)

Programming languages can *support more than one paradigm*, such as (a combination of) procedural, functional, object-oriented and logical programming paradigms.
- OOP is higher level than procedural as it works with objects, which are an abstraction over data related functions. Classes contain simple data structures (like a `struct`)
- Java is statically typed, so checking of types is done at compile time.
### 1.1b,c Objects
> [!note] Object
> An **object** in OOP has state and behaviour, similar to objects in the real world. It models real systems and fulfils their assigned roles.
> - state comes in the form of data
> - behaviour (i.e. *the ability to do things*) comes in the form of operations on said data

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of Objects
>1. OOP views the world as a network of interacting objects.
><br>
>2. OOP solutions create a "virtual simulation" of real-world scenarios programmatically. It does not need to be an exact replica of the real-world object (i.e. no need to follow exactly).
> 	  - i.e. `Highlighter` object can be replaced by functionality `canHighlight()` or `highlights()`
> <br>
> 3. Each object has state and behaviour.
> <br>
> 4. Every object has **an interface** where other objects can interact with it and **an implementation** that supports the interface but may not be accessible by the other objects.
> 	- i.e. web interface for displaying request and responses. backend processing (implementation) to derive responses.
> 	- interface specifies how other objects interact with said object.
> 	- implementation is the internal facilitating interactions that are not exposed.
> <br>
> 5. Objects interact by **sending messages** to each other.
> 	- result is `SenderObject` receives a response and/or `ReceiverObject`'s state changes
> 	- message can be somewhat thought of as an instruction to execute

Objects in OOP are an abstraction mechanism as it abstracts away lower-level details and works with things at *larger units*.
- i.e. don't need to know the implementation when interacting with the services provided by interfaces.
### 1.1d Encapsulation of Objects
> [!note] Object Encapsulation
> An **object** is an *encapsulation* of some data and related behaviour in two aspects:
> 1. **packaging** $\textemdash$ objects package data and related behaviour in one self-contained unit $\implies$ packaging is an aspect of encapsulation
> 2. **information hiding** $\textemdash$ data is usually hidden and only accessible via object's interface.

Encapsulation has the connotation of **containing something**, *does not* have to do with abstraction (high versus low level).
### 1.1e Classes
> [!note] Class
> A **class** contains the instructions for creating a specific kind of object.
> - Objects are instances of classes. We can use same instructions to instantiate the same kind of objects.
##### Example
|Class|Objects|
|---|---|
|`Person`|objects representing Adam, Beth, Charlie, Daisy|
|`AgeList`|an object to represent the age list|
|`Calculator`|an object to do the calculations|
|`Main`|an object to represent you (i.e., the one who manages the whole operation)|
`Person` class with objects `Alice`, `Beth`, `Charlie` and `Daisy`.
- have the same properties (i.e. `name`, `dateOfBirth`) and behaviour (i.e. `getAge(date)`,`getName()`).
$$
\begin{align}
\\\\
\end{align}
$$
### 1.1f Defining Classes
> [!example] Properties of Classes
> 1. Defining a class introduces a *new object type*
> <br>
> 2. Every object has some object type $\iff$ every object is an instance of some class.
> <br>
> 3. A **class definition** is like a *template for an object* that specifies the attributes and methods that the object has.
> <br>
> 4. The `new` operator creates new instances of a class.
> <br>
> 5. (Instance) methods operating on a given object type are defined in the class for the respective object.
> 	- exceptions are inherited (from the parent class) and `static` methods (take in `Person` object as a param and operate on it while being outside `Person` class).
> 	

> [!warning] Remarks
> - Classes can be named meaningfully as required. The Java convention is to use `PascalCase` for class names.
> 
> - The code for a class is usually placed in the file whose name matches the class (i.e. `Person` class in `Person.java`).
>   
> - When a class is defined with `public`, it can be used in other classes. But attributes being `private` can only be accessed within the class containing them.
#### Constructors
> [!example] Properties of Constructors
> 1. Name of Constructor $=$ Name of Class.
> <br>
> 2. The keyword `static` is **omitted**, unlike other methods.
> <br>
> 3. A constructor does not `return` a value; the `new` expression evaluates to a reference to the created object.
> <br>
> 4. When the `new` keyword is used, Java creates an object, calls the constructor to initialize instance variables, and then the `new` expression returns a reference to the new object.
>```java
>public Time() {
>	hour = 0;
>	minute = 0;
>	second = 0;
>}
>
>Time t = new Time(); // Step 4
>```
##### Overloaded Constructors
We can add another constructor to the same class with the same name, as long as the parameter lists differ.
```java
public Time(int h, int m, int s) {
	hour = h;
	minute = m;
	second = s;
}

Time justBeforeMidnight = new Time(11, 59, 59);
```
$$
\begin{align}
\\\\\\
\end{align}
$$
#### `this` keyword
> [!note] `this`
> `this` is a **reference variable** in Java referring to the *current object*. `this` can be used the same way that we use the name of an object (i.e. passed as an argument to other methods).
> - cannot assign anything to `this`.
> - cannot declare `this`.
> - can read + write to the instance variables of `this`.
> - can be used to reference attributes or instance methods of the current object.

**Example use case 1**
Use of the `this` keyword to tell apart the names of parameters and instance variables.
```java
public Time(int hour, int minute, int second) {
	this.hour = hour;
	this.minute = minute;
	this.second = second;
}
```

**Example use case 2: Constructor**
```java
public Time() {
	this(0, 0, 0); // call overloaded constructor
}

public Time(int hour, int minute, int second) {
	this.hour = hour;
	this.minute = minute;
	this.second = second;
}
```
#### Instance methods
> [!note] Instance methods
> Instance methods are methods that can be called on objects of a given class that **do not have** the `static` keyword in their method signature. Instance methods can directly access attributes of the current object through `this`.
##### Example
```java
public int secondsSinceMidnight() {
    return (hour * 3600) + (minute * 60) + second;
}
```
Usage:
```java
Time t = new Time(0, 2, 5);
System.out.println(t.secondsSinceMidnight() + " seconds since midnight!");
```
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
##### Exercise: Defining the `Circle` Class
```java
public class Circle {
	private int x;
	private int y;
	private double radius;

	Circle() {
		this(0, 0, 0.0);
	}

	Circle(int x, int y, double radius) {
		this.x = x;
		this.y = y;
		this.radius = radius;
	}

	public int getArea() {
		return (int)(Math.PI * Math.pow(this.radius, 2));
	}
}
```

### 1.1g Accessors $\textemdash$ Getters & setters
We can only access attributes of a class within the class itself. We can provide methods to access attributes outside of the class.

#### Getters
- convention is to use `get<attribName>` for getters
```java
public int getHour() {
    return hour;
}

public int getMinute() {
    return minute;
}

public int getSecond() {
    return second;
}
```

#### Setters
- convention is to use `set<attribName>` for setters
- setters don't return anything (i.e. `void`)
```java
public void setHour(int hour) {
	this.hour = hour;
}

public void setMinute(int minute) {
	this.minute = minute;
}

public void setSecond(int second) {
    this.second = second;
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
##### Exercise: accessors for `Circle`
- attributes cannot be `final` because they need to be able to set their values
```java
public class Circle {
	private int x;
	private int y;
	private double radius;

	Circle() {
		this(0, 0, 0.0);
	}

	Circle(int x, int y, double radius) {
		setX(x);
		setY(y);
		setRadius(radius);
	}

	public int getArea() {
		return (int)(Math.PI * Math.pow(this.radius, 2));
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public double getRadius() {
		return radius;
	}

	public void setX(int x) {
		this.x = x;
	}

	public void setY(int y) {
		this.y = y;
	}

	public void setRadius(double radius) {
		this.radius = Math.max(radius, 0);
	}
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### 1.1h,i Class-level Members
All objects of a class have the same attribute (types), but each object has its own value for the attributes.
- i.e. each `Person`'s `name` attribute of type `String`, but the actual value differs.

> [!note] Class-level attributes
> Some attributes should be maintained centrally rather than by individual objects. These attributes are shared by all objects of the class, like **global variables specific to that class**, and are called **class-level attributes**.
> - i.e. `totalPersons` (`int`) attribute is shared by all `Person` objects.
> - should be used only when the value should be ***shared across all instances***.

When a normal method is called, a message is sent to the receiving object and the result depends on the receiving object.
- i.e. `Adam.getName()` $\rightarrow$ `Adam`; `Bob.getName()` $\rightarrow$ `Bob`

> [!note] Class-level methods
> Some methods belong to the class as a whole rather than to individual objects. These methods are called using the **class instead of a specific object** and are known as **class-level methods**.
> - i.e. `getTotalPersons(): int` method in the `Person` class. A specific `Person` object `Peter` should not have to know about the total number of `Person` objects.
>   ```java
> 	class Person {
> 		private String name;
> 		private int age;
> 		private static int totalPersons = 0;
> 		Person(String name, int age) {
> 			this.name = name;
> 			this.age = age;
> 			totalPersons++;
> 		}
> 		static int getTotalPersons() {
> 			return totalPersons;
> 		}
> 	}
> 	// ...
> 	Person adam = new Person("Adam", 20);
> 	adam.getTotalPersons(); // ❌
> 	Person.getTotalPersons(); // ✅
>   ```

> [!warning] Remark on Class-level members / `static` members
> Class-level attributes and members are collectively called **class-level members**. They are to be accessed using the **class name** *rather than an instance* of a class.

Variables common to all objects are implemented by using the `static` modifier. These fields that have the `static` modifier are known as *static fields* or *class variables* and are to be associated with the **class**.
- each instance (object) shares the same class variable, which exists in one fixed memory location.
- Class variables can be changed by objects of the class or directly through the class without creating an object.

`static` + `final` modifiers are used to define constants.
- `static`: no need to instantiate class
- `final`: value/reference cannot be reassigned

$$
\begin{align}
\\\\\\\\
\end{align}
$$
> [!example] Example: `System.out.println()`
> - `out` is a class-level public attribute of the `System` class.
> - `println` is an instance level method of the `out` object.
##### Exercise: add `getMaxRadius` to `Circle`
```java
public class Circle {
	private int x;
	private int y;
	private double radius;

	private static double maxRadius = 0;

	Circle() {
		this(0, 0, 0.0);
	}

	Circle(int x, int y, double radius) {
		setX(x);
		setY(y);
		setRadius(radius);
	}

	// other accessors ...

	public void setRadius(double radius) {
		this.radius = Math.max(radius, 0);
		
		// update value if larger
		if (this.radius > maxRadius) {
			maxRadius = this.radius;
		}
	}

	public static double getMaxRadius() {
		return maxRadius;
	}
}
```

### 1.1j,k Enumerations
> [!note] Enumeration
> An **enumeration** is a fixed set of values that can be considered as a *data type*
> - useful when using a regular data types, i.e. `int` or `String` would allow for *invalid values* to be *assigned* to the variable.
> - can have fields, constructors and methods

We want to limit the values of the `priority` variable to only: `high`, `medium` and `low`. Then we can define `priority` as type `int` and make respective values `2`, `1` and `0` respectively, but this is subject to other "valid" integers which we don't want
- Need to define enumeration type `PRIORITY` which only has three values of `HIGH`, `MEDIUM` and `LOW`.
- Enum will not be assigned any other invalid value.

> [!warning] Remarks
> - can define an enumeration type by the `enum` keyword.
> - enums are constants (names are all uppercase).
>   ```
>   public enum Day {
>         SUNDAY, MONDAY, TUESDAY, WEDNESDAY,
>         THURSDAY, FRIDAY, SATURDAY
>    }
> 	```
#### Exercise: show priority colour
```java
public class Main {
    public enum Priority { HIGH, MEDIUM, LOW}
    
    public static void describe(String text, Priority p){
        switch(p){
        	case HIGH:
        		System.out.println(text + " indicates high priority");
        		break;
        	case MEDIUM:
        		System.out.println(text + " indicates medium priority");
       			break;
      		default:
      			System.out.println(text + " indicates low priority");
    			break;
        }
    }

    public static void main(String[] args) {
        describe("Red", Priority.HIGH);
        describe("Orange", Priority.MEDIUM);
        describe("Blue", Priority.MEDIUM);
        describe("Green", Priority.LOW);
    }
}
```

## Object-Oriented Programming: Inheritance
### 1.2a Intro to Inheritance
> [!note] Inheritance
> **Inheritance** allows us to define a new class based on an existing class.
> - We can define an `EvaluationReport` that inherits from the superclass `Report` so that it does not have to duplicate the data and behaviours already implemented.

- Other names for Base class: _Parent_ class, _Superclass_
- Other names for Derived class: _Child_ class, _Subclass_, _Extended_ class

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of inheritance
> 1. Superclasses are *more general* than subclasses $\iff$ subclasses are more specialized than superclasses. 
>   <br>
> 2. Common or similar parts of classes can be extracted into a more general class when applying inheritance.
> 	- `Man` and `Woman` have similar behaviours, but the two classes cannot be outright replaced with a more general `Person` class (need to distinguish some attributes and behaviours).
> 	- instead, we can add `Person` as a superclass in $\exists$ some common code which `Man` and `Woman` inherit from.
> <br>
> 3. Inheritance implies that the derived class can be considered a subtype of the base class, resulting in a **is-a** relationship.
> 	- for now, can assume inheritance $\implies$ subtype relationship
> 	- `Woman` is a `Person`, `Man` is a `Person`
> <br>
> 4. Inheritance relationships through a chain of classes can result in inheritance hierarchies / trees.
> 	- `Parrot` is a `Bird`, `Parrot` is an `Animal`.
> 	![inheritance-is-a-rs|480](../assets/inheritance-is-a-rs.png)
> <br>
> 5. **Multiple Inheritance** occurs when a class inherits directly from more than one class. It is allowed in some languages, but not in Java and C#.
> 	- a class **can only extend one** other class
> 6. Every instance of a subclass is also an instance of its superclass (i.e. a child object is also an instance of its parent).
### 1.2b Overloading
> [!note] Method Overloading
> **Method Overloading** is when there are multiple methods with the same name but different type signatures. Overloading is used to indicate the use of different parameters in similar operations.

> [!note] Type Signature
> The **type signature** of an operation is the type sequence of the parameters. The return type and parameter names are ***not*** part of the type signature. The order of parameters is important.
> 
> |Method|Type Signature|
|---|---|
|`int add(int X, int Y)`|`(int, int)`|
|`void add(int A, int B)`|`(int, int)`|
|`void m(int X, double Y)`|`(int, double)`|
|`void m(double X, int Y)`|`(double, int)`|

If we have two methods `calculate(String): void` and `calculate(int): void`, then `calculate` is overloaded since the methods have the same name but **differing type signatures**.

> [!warning] Remark
> Overloaded methods can have the same or different return types. What matters is the **parameter list** instead.

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
### 1.2c Overriding
> [!note] Overriding
> **Method Overriding** occurs when a subclass changes the behaviour of the parent class by re-implementing the parent's methods. Overridden methods have the *same name*, *same type signature* and the *same* (or a subtype of the original) *return type*.
> 
> |`Report` methods|`EvaluationReport` methods|Overrides?|
|---|---|---|
|`print()`|`print()`|Yes|
|`write(String)`|`write(String)`|Yes|
|`read():String`|`read(int):String`|No. Reason: the two methods have **different signatures**; this is a case of _overloading_ (and <u>NOT</u> overriding) |

### 1.2d Basics of Inheritance
> [!example] Inheritance basic properties
> 1. A class that is derived from another class is a subclass (a.k.a. derived, extended or child class). The class in which the subclass is derived is a superclass (a.k.a. base or parent class).
> <br>
> 2. A subclass **inherits all the members** (fields, methods and nested classes) *from its superclass*. Constructors are not inherited as they are not members. Note that a superclass's constructor can be called from the subclass.
> 	- in general, all `public` and `protected` attributes and methods are accessible when inherited from superclass.
> <br>
> 3. Every class has exactly one direct superclass (i.e. direct inheritance), aside from the `Object` class which has no superclass.
> 	- `Object` is somewhat like the "mother class" in Java as it is the topmost class.
> 	- other classes are said to be descended from classes in the inheritance chain stretching back to `Object`
> <br>
> 4. `java.lang.Object` class defines and implements the behaviour that is common to all classes.
> 	- $\exists$ a single hierarchy of classes, with `Object` as the topmost class.
> <br> 
> 5. **Keyword `extends`** indicates that one class inherits from another.

**Bicycle Class**
```java
public class Bicycle {
	public int speed;
	public int gear;
	
	public Bicycle(int startSpeed, int startGear) {
		speed = startSpeed;
		gear = startGear;
	}
	
	public void setGear(int newVal) {
		gear = newVal;
	}
	
	public void applyBrake(int decrement) {
		speed -= decrement;
	}
	
	public void speedUp(int increment) {
		speed += increment;
	}
}
```

$$
\begin{align}
\\\\\\
\end{align}
$$
**MountainBike Class**
- inherits all fields and methods from `Bicycle`, besides the constructor.
- adds the field `seatHeight` and the method `setHeight()`
```java
public class MountainBike extends Bicycle {
	public int seatHeight;
	
	public MountainBike(int startSpeed, int startGear, int startHeight) {
		super(startSpeed, startGear);
		seatHeight = startHeight;
	}
	
	public void setHeight(int newVal) {
		seatHeight = newVal;
	}
}
```
#### Accessing parent/superclass members
If the subclass method overrides one of the superclass's methods, we can invoke the overridden superclass method with `super.method()`.
- `super` can be used to refer to a hidden field (i.e. superclass variables overshadow the subclass ones as they have the same name)
```java
public class Subclass extends Superclass {
	public void printMethod() {
		super.printMethod();
		// other stuff for subclass
	}
}
```

#### Calling superclass constructors
A subclass constructor can invoke the superclass constructor through `super()` / `super(<params>)` in the *first line* of the subclass constructor.
- Java automatically inserts `super()` when no superclass constructor is explicitly called $\implies$ compile-time error if there is no *no-argument superclass constructor*
- `Object` has such a no-argument constructor
```java
public MountainBike(int startSpeed, int startGear, int startHeight) {
		// call superclass constructor
		super(startSpeed, startGear);
		seatHeight = startHeight;
	}
```

#### Access modifiers (simplified)
> [!note] Access level modifiers
> **Access level modifiers** determine whether other classes can use a particular field or invoke a particular method for a given class.

The access control levels below assume that classes are **not placed in different packages**.
1. At **class level** $\textemdash$
	- **`public`**: class is visible to *all other classes*
	- no modifier: package-private access

2. At **member** level $\textemdash$
	- **`public`**: member is visible to *all other classes*
	- **`protected`**: visible within its own package *and* to **subclasses in other packages** (not to unrelated classes)
	- no modifier: package-private access.
	- **`private`**: member is not visible to other classes; access is restricted to the class in which it is declared.
#### Exercise: inherit the `Task` class
```mermaid
classDiagram
	Task <|-- Todo
	Todo <|-- Deadline
```

```java
public class Task {
	protected String description;
	
	public Task(String description) {
		 this.description = description;
	}

	public String getDescription() {
		return description;
	}
}

public class Todo extends Task {
	private boolean isDone = false;

	public Todo(String description) {
		super(description);
	}

	public boolean isDone(){
		return isDone;
	}

	public void setDone(boolean newVal) {
		isDone = newVal;
	}
}

public class Deadline extends Todo {
	private String by;

	public Deadline(String description, String by) {
		super(description);
		this.by = by;							
	}

	public String getBy() {
		return by;
	}

	public void setBy(String newBy) {
		by = newBy;
	}
}
```

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
## Object-Oriented Programming: Polymorphism
### 1.3a,b Polymorphism Intro & Implementations
> [!note] Polymorphism
> **Polymorphism** is the ability of different objects to respond in their own ways to identical messages.
> - ability to make many forms
> 
> **Polymorphism** allows us to write code targeting superclass / parent objects, use that code of subclasses and potentially achieve different results based on the object's actual class.

> [!example] Properties of polymorphism
> Assuming that `Cat` and `Dog` are `Animal` objects, we can:
> 1. Store `Cat` and `Dog` objects in `ArrayList<Animal>`
> <br>
> 2. Define a method that takes an `Animal` object as a parameter and pass `Cat` and `Dog` objects to it.
> <br>
> 3. Call a method on a `Dog` or `Cat` object as if it's an `Animal` $\implies$ method will result in different responses based on its actual class
> - `dog.speak()` $\rightarrow$ `Woof`
> - `cat.speak()` $\rightarrow$ `Meow`

Java is **strongly typed** so code only works with object types that it targets. The strong typing can lead to *unwanted verbosity* of creating similar code to do similar things for different object types.
- solution is to write a **superclass** that works with all the subclass objects (i.e. use `Animal` array and iterate over it).
```java
public class PetShelter {
	// instead of having separate arrays for Cats and Dogs
    private static Animal[] animals = new Animal[]{
            new Cat("Mittens"),
            new Cat("Snowball"),
            new Dog("Spot"),
            new Animal("Unknown") // still works because a valid animal with speak() is defined
	};
    public static void main(String[] args) {
        for (Animal a: animals){
            System.out.println(a.speak());
        }
    }
}
```

> [!success] Advantages of Polymorphism
> Code is **shorter**, **simpler** and **more flexible** (i.e. accommodate multiple `Animal` types).
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Exercise: print shape area
Modifications made to `Main` include:
- addition of `addShape()` and `printAreas()` methods
- addition of `sList` and `shapeCount` class-level attributes to keep track of stuff within `Main`
```java
public class Main {
    // TODO: add your methods here
    private static Shape[] sList = new Shape[100];
    private static int shapeCount = 0;

    public static void addShape(Shape s){
        sList[shapeCount] = s;
        shapeCount++;
    }

    public static void printAreas() {
        for (Shape s : sList) {
            // there are null objects in the list because not all slots have been filled yet
            if (s != null) {
                System.out.println(s.area());
            }
        }
    }

    public static void main(String[] args) {
        addShape(new Circle(5));
        addShape(new Rectangle(3, 4));
        addShape(new Circle(10));
        printAreas();
        addShape(new Rectangle(4, 4));
        printAreas();
    }
}
```

### 1.3c,d Abstract classes and methods
> [!note] Abstract Class
> An **abstract class** is a class that cannot be instantiated, but can be subclassed.
> 
> An abstract class is merely a representation of commonalities amongst its subclasses and it does not make sense to instantiate objects of said class.
> - i.e. `Animal` exists as an abstract generalization of subclasses `Cat`, `Dog` etc.

> [!note] Abstract Method
> An **abstract method** is a method signature ***without*** a method implementation.
> - ⚠️defined with the keyword `abstract`
> - i.e. `move()` method of `Animal` is likely to be abstract as $\not\exists$ a common movement type for all animals.

> [!warning] Remark
> A class that has an **abstract method** becomes an **abstract class** because:
> 1. class definition is incomplete due to missing method implementation(s).
> 2. not possible to create objects using incomplete definitions.
>    
> $\therefore$ class w defined abstract methods $\implies$ *abstract class*

$$
\begin{align}
\\
\end{align}
$$
> [!example] Properties of abstract classes
> 1. Declared with the **keyword `abstract`**.
> <br>
> 2. Can be used as reference types, but cannot be instantiated.
> 	```java
> 	public abstract class Animal {
> 		private String birthDay;
> 		public int getAge(String birthDay) {
> 			// ...
> 		}
> 	}
> 	Animal elephant;      // ✅
> 	Animal duck = new Animal();  // ❌ Compile error
> 	```
> 	<br>
> 3. In Java, a class that **does not have** any abstract methods **can be declared** as `abstract`.
> <br>
> 4. When an abstract class is subclassed, the subclass **should provide implementations** for all `abstract` methods in said superclass, otherwise it must also be declared as `abstract`, per below.
> 	```
>	┌──────────────────────────────┐
>	│          {abstract}          │
>	│            Animal            │
>	├──────────────────────────────┤
>	│ - name : String              │
>	├──────────────────────────────┤
>	│ + Animal(name : String)      │
>	│ + getName() : String         │
>	│ + setName(newName : String)  │
>	│ + speak() : String [abstract]│
>	└──────────────▲───────────────┘
> 	               │
> 	               │
>	┌──────────────┴───────────────┐
>	│          {abstract}          │
>	│            Feline            │
>	├──────────────────────────────┤
>	│ + Feline(name : String)      │
>	└──────────────▲───────────────┘
> 	               │
> 	               │
>	┌──────────────┴───────────────┐
>	│         DomesticCat          │
>	├──────────────────────────────┤
>	│ + DomesticCat(name : String) │
>	│ + speak() : String           │
>	└──────────────────────────────┘
> 	```
> 	```java
> 	Animal a = new DomesticCat("Garfield"); // ✅
> 	```
#### Exercise: print area with abstract `Shape`
Add the missing shape class that has two abstract methods.
```java
public abstract class Shape {
    public abstract int area();
    public abstract void print();
}
```

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!warning] Remarks
> - Concrete classes **cannot** contain even one single abstract method.
> <br>
> - Abstract classes can contain concrete methods.
> - Abstract classes can contain $\ge 0$ abstract method(s), per Property 3.
 
### 1.3e,f Interfaces
> [!note] Interface
> An **interface** is a behavioural specification or collection of method specifications. When a class implements a certain interface, it supports behaviours specified by the interface.
> - sort of like a contract that details how software interacts.
> - methods specified **must** be implemented.
> 
> A class implementing an interface results in an **is-a relationship**, similar to inheritance.

> [!tip] Example of interface
> ```java
> public interface SalariedStaff {
> 	void setSalary(int sal);
> 	double getSalary();
> }
> 
> public class AcademicStaff implements SalariedStaff {
> 	public void setSalary(int sal) {
> 		// implementation...
> 	}
> 	public double getSalary() {
> 		// implementation...
> 	}
> }
> ```

> [!example] Properties of interfaces
> 1. An interface is a **reference type** (similar to a class) that mainly contains method signatures.
> <br>
> 2. Use the `interface` keyword to define one.
> <br>
> 3. Method signatures have **no braces, no method body** and are **semicolon-terminated**.
> <br>
> 4. Interfaces <i><u>cannot be instantiated directly</u></i>. They can be **implemented by classes** using `implements`, or **extended by other interfaces** using `extends`.
>    
> 	```java
> 	public interface DrivableVehicle {
> 	   void turn(Direction direction);
> 	   void changeLanes(Direction direction);
> 	   void signalTurn(Direction direction, boolean signalOn);
> 	   // more method signatures
>	}
>		
>		
>	public class CarModelX implements DrivableVehicle {
> 	   @Override
> 	   public void turn(Direction direction) {
> 	      // implementation
> 	   }
>	
> 	   // implementation of other methods
>	}
> 	```
> 	<br>
> 5. Interfaces can be **used as a type** as well (refer to the earlier example).
> 	```java
> 	DrivableVehicle dv = new CarModelX();
> 	```
> <br>
> 6. Interfaces can **inherit from other interfaces**, forming a chain (similar to chain of inheritance).
> <br>
> 7. Java allows **multiple inheritance of interfaces**: a single **interface can extend multiple interfaces**. A single **class can also implement multiple interfaces**.
> 	- ==🟠solid line with hollow triangle==: *inheritance of interfaces* (`extends`)
> 	- ==🟠dashed line with hollow triangle==: *interface implementation by classes* (`implements`)
> 	  
> 	![multiple-interface-implementation|420](../assets/multiple-interface-implementation.png)
> 	- `Staff` inherits from both `TaxPayer` and `Citizen` interfaces
> 	- `TA` implements methods from both `Student` and `Staff` interfaces (also `TaxPayer` and `Citizen`)
> 	- `TA` is a `Staff`, `TaxPayer`, `Citizen` and `Student`
> <br>
> 8. Interfaces can contain **constants** and **static methods**.
> 	```java
>	public interface DrivableVehicle {
> 	   int MAX_SPEED = 150;
> 	   static boolean isSpeedAllowed(int speed){
> 	       return speed <= MAX_SPEED;
> 	   }
>	
> 	   void turn(Direction direction);
> 	   void changeLanes(Direction direction);
> 	   void signalTurn(Direction direction, boolean signalOn);
>	}
>	```
>	<br>
> 1. Interfaces can contain **default methods**, **private helper methods**, and **nested types**.
>   <br> 
> 2. All ==🟠interface methods *default to* **public**== if there is no access modifier specified!

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Exercise: print `Printable` items
**Interface `Printable`**
```java
public interface Printable {
    public void print();
}
```

**Class `Person`**
```java
public class Person implements Printable {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    @Override
    public void print() {
        System.out.println("Person of name " + name);
    }
}
```
### 1.3g Substitutability
Every instance of a subclass is an instance of a superclass, but **not vice-versa**.
> [!note] Substitutability
> **Substitutability** is the ability to substitute a child class object wherever a parent class object is expected.

> [!example] Properties of Substitutability
> ![Staff-hierarchy|180](../assets/Staff-hierarchy.png)
> Can substitute a `Staff` for either an `AdminStaff` or an `AcademicStaff`, since `AdminStaff` **is-a** `Staff`.
> ```java
> Staff stf = new AcademicStaff();
> ```
> ⚠️But, cannot assign a more general `Staff` object to an `AdminStaff` 
> 

### 1.3h Dynamic & static binding
> [!note] Dynamic Binding
> **Dynamic Binding** (a.k.a. late binding) is the mechanism in which the method call is resolved at runtime rather than at compile time.
> - overridden methods (*same signature across superclass/subclass*) use the object's actual type at runtime to determine the appropriate method implementation to run.
$$
\begin{align}
\\\\\\\\\\\\\\\\\\
\end{align}
$$
##### Example
Referring to the earlier example in [[#1.3g Substitutability]], we can have a method `adjustSalary(int)` that iterates over the list of all staff (the list itself is not found in `Staff` or any of its subclasses).
```java
void adjustSalary(int byPerct) {
	for (Staff s: staff) {
		s.adjustSalary(byPerct);
	} 
}
```
- at runtime, `s` can be an object of any subclass of `Staff` $\implies$ `adjustSalary()` will depend on the subclass's implementation (if it overrides `Staff`'s `adjustSalary()` implementation).

> [!note] Static Binding
> **Static Binding** (a.k.a. early binding) is the mechanism in which the method call is resolved at compile time.
> - overloaded methods (*same method name, different parameter list*) are resolved at compile time using static binding.
##### Example
- overloaded constructor (one with 0 arguments and one with multiple)
- `void calculateGrade(int[])` and `void calculateGrade(String)`
### 1.3i Achieving Polymorphism
Polymorphism is achieved by substitutability, operation overriding and dynamic binding.
- ==**substitutability:**== can write code that expects parent objects but substitute these for child objects $\implies$ treating objects of different types as one (i.e. `Staff`, `AdminStaff` and `AcademicStaff` are all of type `Staff` ultimately)
- ==**overriding methods**== in subclasses can allow objects of different subclasses to display different behaviours in response to the same method call.
- ==**dynamic binding:**==  implementations of overridden methods are chosen at runtime based on the object's runtime type.
## Java Collections

### 1.4a The Java Collections framework
> [!note] Collection
> A **collection** (a.k.a. container) is an object that groups multiple elements into the same unit. Collections are used to store, retrieve, manipulate and communicate *aggregate data*.
> - representation of data items forming a natural group

> [!tip] Collections Framework
> The collections framework is a unified architecture for representing and manipulating collections, consisting of:
> - ==🟠**Interfaces:**== ADTs that represent collections and allow them to be manipulated independently of the details of their representation.
> 	- i.e. Use `List<E>` interface to manipulate list-like collections, e.g. `ArrayList<E>`, `LinkedList<E>`
> - ==🟠**Implementations:**== concrete implementations of collection interfaces; reusable data structures
> 	- i.e. `ArrayList<E> implements List<E>` and `HashMap<K,V> implements Map<K,V>`
> - ==🟠**Algorithms:**== methods to perform computations like searching or sorting on objects implementing collection interfaces.
> 	- algorithms are polymorphic (same method for manipulating different implementations of collection interface)
> 	- i.e. `sort(List<E>)` can sort a collection that implements `List<E>` interface.

Example of collections framework: C++ Standard Template Library (STL).
- $\exists$ implementation differences between C++ STL and Java's collections framework.
#### Core collection interfaces
- **Collection**: Root interface for groups of objects; some collections allow duplicates and/or ordering.
    
- **Set**: No duplicate elements; models a mathematical set.
    
- **List**: Ordered collection; allows duplicates and index-based element access.
    
- **Queue**: Holds elements for processing, with insertion/removal-style operations.
    
- **Map**: Stores key–value pairs, cannot have duplicate keys.
    
- **Others**: `Deque`, `SortedSet`, and `SortedMap` are specialized collection interfaces.

### 1.4b `ArrayList<E>` class
- resizable implementation of `List` interface and is mutable in nature (can add/remove elements)
- Elements need to be of wrapper classes, not primitive types

**Key Methods**
- `add(E)`: adds element to end of `ArrayList`
- `add(int pos, E)`: adds element to specified index of `ArrayList`
- `remove(E)`: remove specified element
- `size()`, `indexOf(E)`
- `get(int pos)`: retrieve element at specified position
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
##### Exercise: Numbers list
```java
import java.util.ArrayList;

public class Main {
    //TODO: add your methods here
    public static ArrayList<Integer> numList = new ArrayList<Integer>();
    
    public static void addNumber(Integer num) {
        numList.add(Integer.valueOf(num));
        printList();
    }

    public static void removeNumber(Integer num) {
        numList.remove(Integer.valueOf(num));
        printList();
    }

    public static int getTotal() {
        int sum = 0;
        for (Integer i: numList) {
            sum += i;
        }
        return sum;
    }

    public static void printList() {
       System.out.println(numList);
    }

    public static boolean isFound(Integer num) {
        for (Integer i : numList) {
            if (i.equals(num)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Adding numbers to the list");
        addNumber(3);
        addNumber(8);
        addNumber(24);
        System.out.println("The total is: " + getTotal());
        System.out.println("8 in the list : " + isFound(8) );
        System.out.println("5 in the list : " + isFound(5) );
        removeNumber(8);
        System.out.println("The total is: " + getTotal());
    }
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### 1.4c `HashMap<K,V>` class
- implementation of `Map` interface, can store collections of key-value pairs
##### Exercise: Weekly roster
```java
import java.util.HashMap;
import java.util.Map; // Entry belongs to Map interface conceptually

public class Main {
    private static HashMap<String, Integer> roster = new HashMap<>();

    //TODO: add your methods here
    public static void addToRoster(String day) {
        if (roster.containsKey(day)) {
            Integer val = roster.get(day) + 1;
            roster.put(day, Integer.valueOf(val));
        }
        else {
            roster.put(day, Integer.valueOf(1));
        }
    }

    public static void printRoster() {
        for (Map.Entry<String, Integer> entry: roster.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        addToRoster("Monday"); // i.e., one person signed up for Monday
        addToRoster("Wednesday"); // i.e., one person signed up for Wednesday
        addToRoster("Wednesday"); // i.e., another person signed up for Wednesday
        addToRoster("Friday");
        addToRoster("Monday");
        printRoster();
    }
}
```

## Exception Handling

### 1.5a,b,c Exceptions and Exception Handling
Ideally should have error-handling code to allow applications to recover gracefully from unexpected errors.

> [!note] Exceptions
> **Exceptions** are used to deal with **unusual** but **not entirely unexpected** situations that the program *may encounter at runtime*.
> 
> Exceptions are events that, during the program's execution, disrupt the normal flow of instructions. Some situations can include:
> - network timeouts due to a slow server
> - file I/O read from the hard disk fails because the file is corrupted or there are no read permissions
#### Exception Types
1. ==**Checked exceptions**:== exceptional conditions that a well-written app should ***anticipate and recover from***. Includes all exceptions aside from `Error`, `RuntimeException` and their subclasses.
	- i.e. supplying the name of a non-existent file to `FileReader` object $\implies$ throw `java.io.FileNotFoundException`
	- should catch and notify the user about this

2. Unchecked exceptions $\textemdash$ Errors and Runtime exceptions, per below.
	1. ==**Errors:**== conditions *external* to the app that the app *usually* cannot anticipate and cannot recover from.
		- indicated by `Error` and its subclasses
		- i.e. open file for input, but unable to read file because of hardware failure $\implies$ throw `java.io.IOError`
		- errors can be caught for user notification purposes or just print stack trace and exit
	
	2. ==**Runtime exceptions:**== conditions *internal* to the app that the app *usually* cannot anticipate and cannot recover from.
		- indicated by `RuntimeException` and subclasses (for programming bugs, logical errors or improper API usage)
		- i.e. logic error where null is passed to constructor $\implies$ throw `NullPointerException`
		- bug should be fixed to eliminate the exception
### 1.5d Error Handling
We can opt for throwing or raising an exception object so that another piece of code can deal with it in most languages.
$$
\begin{align}
\text{Error} \xrightarrow{ \text{ creates } } \boxed{\text{Exception Object}} \xrightarrow{ \text{ hands off } } \text{Runtime system}  \xrightarrow{ \text{ find appropriate handler in call stack } } \boxed{\text{Exception handler}} \\\\
\boxed{\text{Exception Object}} \xrightarrow{ \text{ passed to } }  \boxed{\text{Exception handler}} \implies \text{Exception caught}
\end{align}
$$
- **exception object** contains error **type** and **state** of program when error occurred

- *throwing an exception* $=$ creating a runtime object $+$ handing it to the runtime system
<br>
- runtime system searches for an exception handler from the method where the error occurred (topmost callee) and previous callers in reverse order of function call.
- exception is passed to the *appropriate exception handler* when it is found. Exception handler is considered to be appropriate when `type(ExceptionObj)` matches that of what can be handled by the handler.

> [!success] Advantages of handling exceptions
> - able to propagate error info through call stack
> - separation of code: exception handling deals with exceptions only, functionality code does the usual work.
### 1.5e,f Using Exceptions
We can catch exceptions with `try` and `catch` blocks
- `try` identifies a block of code where an exception can occur
- `catch` identifies the exception handler to handle said exception
- `finally` is used to execute code regardless of whether the exception occurs.

**Use cases**
- use exceptions only for unusual conditions.
- otherwise should use normal return statements to pass back control to caller methods.

##### Example
- below, there can be three cases $\textemdash$ no exceptions, `IOException` caught or `IndexOutOfBoundsException` caught.
```java
public void writeList() {
    print("starting method");
    try {
        print("starting process");
        process();
        print("finishing process");

    } catch (IndexOutOfBoundsException e) {
        print("caught IOOBE");

    } catch (IOException e) {
        print("caught IOE");

    }
    print("finishing method");
}
```

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
- `finally` is used for cleanup, regardless of the presence of the exception (i.e. will run for all three cases)
```java
public void writeList() {
    print("starting method");
    try {
        print("starting process");
        process();
        print("finishing process");

    } catch (IndexOutOfBoundsException e) {
        print("caught IOOBE");

    } catch (IOException e) {
        print("caught IOE");

    } finally {
        // clean up
        print("cleaning up");
    }
    print("finishing method");
}
```
#### Catching Exceptions
> [!example] Properties of catching exceptions
> 1. `try` statement should contain:
> 	- $\geq 1$ catch blocks, or
> 	- a `finally` block, or
> 	- $\geq 1$ catch blocks $+$ a `finally` block
> 2. The class of the exception object indicates the type of exception thrown. The exception object can contain additional error information like an error message.
#### Throwing Exceptions
We can use the `throw` keyword to throw an exception, which requires a `Throwable` object or any of its subclasses as the argument.
```java
if (size == 0) {
	throw new EmptyStackException();
}
```

> [!warning] Remarks
> Checked exceptions (which the program should recover from) **must conform to** the *catch or specify requirement* per below.
>- either catch the checked exception using a `try`-`catch` (requirement for exception handler), **or**
>- have a method specifying the ability to throw the exception; the method must provide a `throws` clause that lists the exception.
>
>Unchecked exceptions (i.e. Errors and Runtime Exceptions) **not subject** to the *catch-or-specify requirement*.
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
##### Example: Callee-Caller exception throwing
**Callee**
```java
public void writeList() throws IOException, IndexOutOfBoundsException {
    print("starting method");
    process();
    print("finishing method");
}
```

**Caller** (has the exception handler)
```java
public void caller() {
    try {
        writeList();
    } catch (IOException e) {
        System.out.println("IOException handled here");
    }
}
```
##### Exercise: parse rectangle descriptor
```java
public class Main {
    public static void printArea(String descriptor){
        try {
            System.out.println(descriptor + "=" + calculateArea(descriptor));
        }
        catch (NumberFormatException e) {
            System.out.println("WIDTH or HEIGHT is not a number: " + descriptor);
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("WIDTH or HEIGHT is missing: " + descriptor);
        }
        catch (IllegalShapeException e) {
            System.out.println("Too many dimensions: " + descriptor);
        }
    }

    private static int calculateArea(String descriptor) throws IllegalShapeException {
        String[] dimensions = descriptor.split("x");
        if (dimensions.length > 2) {
            throw new IllegalShapeException();
        }
        return Integer.parseInt(dimensions[0]) * Integer.parseInt(dimensions[1]);
    }

    public static void main(String[] args) {
        printArea("3x4");
        printArea("3xy");
        printArea("3x");
        printArea("3");
        printArea("3x4x5");
    }
}
```
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
## Software Engineering: An Introduction
### 1.6 SWE
> [!note] Software Engineering
> **SWE** is the application of a systematic, disciplined and quantifiable approach to the development, operation and maintenance of software.

SWE turns human needs into *dependable software* while dealing with real-world limitations.
- limitations include **scarce resources** like time, money, manpower and incomplete information.
- SWE includes programming, what to build, testing/verification and relevance as requirements change.
- joys of participating in SWE processes draw people $\textemdash$ building products that help people, solving problems that feel like puzzles and turning ideas into working software without high overheads.

> [!tip] Software Crisis
> Software had become larger and grew in importance in the late 1960s. Projects were late, costly, failed after release (unreliable) or were not finished.

**Difficulty of software development**
*Accidental complexity* arising from *imperfect tools* and *essential complexity* arising from *problems being solved*.
- essential complexity takes up most of the work as compared to accidental complexity.
- essential complexity comes from the domain.
- we should try to get rid of accidental complexity.

AI helps with the entire SWE lifecycle such as studying user needs, designing the system, testing/reviewing, deployment and security, fixing failures and iteratively improving the system.

> [!note] Vibe coding
> **Vibe coding** is accepting agent-generated code *without checking* it carefully.

Generating code faster doesn't automatically produce better software $\implies$ finding small mistakes in generated code requires a great amount of skill and time.
- AI improves speed, but it is still uncertain from studies how large the improvement is.

AI amplifies both strengths and weaknesses of the engineering process around SWE.
- clear goals, good tests, effective reviews and fast feedback to AI models.
- humans still need to decide what to build and come up with metrics to measure if it has been built well.
##### Future
> [!note] AI-native Software Engineering
> **AI-native Software Engineering** involves designing the workflows for collaboration between humans and AI.
>   

> [!note] AI-assisted Software Engineering
> **AI-assisted Software Engineering** involves humans directing processes that the AI works in.

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!note] Agentic Software Engineering
> **Agentic Software Engineering** involves humans providing the AI with tasks that have several steps.
> - Humans need to record *goals*, *constraints*, *designs* and *acceptance criteria* in forms that agents can use.
> - Humans set goals, make difficult decisions and decide when it is safe to deploy the systems.

##### Tips
- understand the work at hand before directing, evaluating or fixing it
- deciding what should/should not be built, how to divide work into clear parts, designing with maintainability in mind, spotting and rectifying mistakes become more important
- important to also take responsibility for agent-generated code
## Git Mastery Tour 1

### T1L1: Intro to Revision Control
> [!note] Revision Control
> **Revision Control** is the process of managing versions of artifacts (i.e. source files, build scripts, logs and configs etc.) as they evolve, tracking the versions of a project's files.
> - doing this automatically saves time and is less error-prone than doing it manually.

> [!note] Revision Control Software (RCS)
> **Revision Control Software (RCS)** automates revision control. RCS tools can handle large teams working together on projects with *thousands of files*.
> - a.k.a. version control software, source control management

> [!tip] Revision versus Version
> **Revision** ("how it changed") is a *discrete change* made to an artifact at a specific point in time 
> - i.e. edit that fixes a typo in `README.md`
>   
> **Version** ("what it is") is a *specific state of an artifact* and is usually the result of one or more revisions.
> 
> ![revision-version|450](../assets/revision-version.png)

RCS tools can be used to:
- **track project history:** who changed what and when, and why it changed (commit message).
- **make collaboration easier:** spotting and resolving conflicts
- **recover from mistakes:** pinpoint where problem was introduced, revert to earlier (stable) version.
- **work on multiple versions at once** and **manage drift** between them.

GitHub is the web-based platform for hosting projects that use Git for revision control.

### T1L3: Putting folder under Git's control
We can use Git to manage revision history of a specific folder $\textemdash$ providing the ability to revision-control any file or subfolder within a folder.

> [!tip] Repository
> To put a folder under Git's control, *initialize a repository* in the folder.
> - we can create different repos in different folders $\implies$ enables revision-control of clusters of files independently

$$
\begin{align}
\\
\end{align}
$$
##### Repo Initialization
```bash
git init .
```
1. Git recognizes this folder as a repository, which can help in tracking the **version history** of files inside the folder
2. Git creates a hidden subfolder `.git` inside the `things` folder (which is the local repo), which is used by Git to store repository metadata.

*Alternative:* to initialize repo with branch `main`
- note that branch only shows up in `git branch` when changes are committed to it.
```bash
git init -b main
```

> [!warning] Remark: working directory
> The **working directory contains the current versions of all checked-out files**, including:
>
>- files that are unchanged
>- files with unstaged changes
>- files whose current changes have been staged
##### Repo Removal
```bash
git status       # check repo present
git rm -rf .git  # remove tracking folder
git status       # error message as it is no longer tracking
```

### T1L4: Specifying what to include in a Snapshot
> [!note] Staging area
> The **staging area** (or ***index***) is an internal space which is used to build the next snapshot.
#### Staging a file
By default, git treats new files added to the working directory as *untracked* (i.e. not in Git's control).
- applies to files existing in the working directory **at the point of repo initialization**
- can **stage** an untracked file $\implies$ tells Git that we want to include the current version of said file in the next snapshot / commit.
	- process of staging: *copy untracked file* from *working directory* to *staging area*
	- results in the file becoming ***tracked*** (under Git's control)
- i.e. `U` flag in VSCode badge

![staging-area|500](../assets/staging-area.png)

$$
\begin{align}
\\\\\\\\
\end{align}
$$
#### Modifying a staged file
We just need to modify the staged file and then add the new version to the staging area again for it to be included in the next snapshot.
- i.e. `M` flag in VSCode badge

![modifying-staged-file|500](../assets/modifying-staged-file.png)

> [!example] Properties of Staging
> 1. Staging applies **regardless** of whether a file is currently being *tracked*.
> 	- staging an untracked file $\textemdash$ file will be tracked $+$ file will be included in next commit. Copy of file is now created in staging area.
> 	- staging an already tracked file $\textemdash$ marks current changes for inclusion in the next commit. The current version of the file in the staging area is overridden with the one from the working directory.
> 2. Git supports fine-grained selective staging (covered later) $\textemdash$ staging only **specific changes in a file**.
> 3. Git *does not track empty folders*, only folders with files.

> [!tip] Change staging tips
> `pathspecs` are patterns that tell Git about the files and directories to operate on.
> - specifying multiple files, space-delimited
> ```bash
> git add f1.txt f2.txt data/lists/f3.txt  # stages the specified three files
> ```
> - glob pattern (placed within quotes to prevent the shell from expanding the pattern)
> ```bash
> git add '*.txt'
> ```
> - period indicating all in current working directory and subdirectories
> ```bash
> git add .
> ```
> - negated `pathspecs` (stage all excluding `.log` files)
> ```bash
> git add . ':!*.log'
> ```

### T1L5: Saving a Snapshot
> [!note] Commit
> Saving a snapshot of a repo is known as **committing** and the saved snapshot is called a **commit**.
> - commits are constructed based on staging area
$$
\begin{align}
\\
\end{align}
$$
#### Staging area
The **index / staging area** is a complete record of the exact version of every tracked file that would be written into the next commit.
- ⚠️ it is not a record of staged changes (or a captured delta)

The staging area is empty of changes only after a commit. It still contains a record of **all tracked files**.
#### Commit
- **full snapshot** of all tracked files in the staging area at the moment (***includes files not changed*** since previous commit) $\implies$ can recreate the "full" snapshot of tracked files
- has metadata like author, date and an *optional* commit message to describe the change
	- add optional commit message using `-m` flag
- diagram below shows `git add fruits.txt` having been run

	![staging-area-2|600](../assets/staging-area-2.png)

> [!note] Repository
> A repository usually refers to the disk area of the `.git` folder and has three internal zones:
> 1. **working directory** (a.k.a. ***working tree***) which is the local folder containing the repo files or the workspace for editing files.
> 2. **staging area** (a.k.a. **index**) which contains a copy of the exact versions of all tracked files (modified $+$ unmodified) that will be written into next commit. Resides within `.git` folder.
> 3. **committed history** which stores commits and other metadata related to revision history. Also resides within `.git`
> ![repository|160](../assets/repository.png)
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Git Operations
They are mostly for transferring information from *one internal zone to another*.
- **staging**: copy current version from working directory $\to$ staging area.
- **committing**: save staged versions of all tracked files in staging area $\to$ committed history.

	![git-operations|600](../assets/git-operations.png)
##### File States in Git
Files can be in one of three states in Git:
- **==🟠committed==** $\textemdash$ The current version of the file has been added to a commit, and Git has stored it in committed history
- **==🟠staged==** $\textemdash$ The file has been marked for inclusion in the next commit, but hasn't been committed yet (and Git hasn't stored it yet). 
- **==🟠modified==** $\textemdash$ The file has been modified since the last commit, but *isn't staged yet*.
#### Staging File Deletions
We need to stage deletions **explicitly** since Git doesn't automatically assume deletions are wanted in the next commit, which is done using either:
1. Delete file $+$ stage deletion $\textemdash$ use of `git rm <pathspec>`
```bash
git rm data/list.txt plan.txt    # removing multiple files
```

2. Remove manually, then run `stage` or its synonym `add`
```bash
git stage data/list.txt          # same as: git add data/list.txt
```
#### Unstaging Changes
Unstaging a change **removes it from the staging area**, but **changes in the working directory's files** are **kept**. This is useful when we actually want to stage files for *subsequent commits after the next one*.
1. When there are already commits present.
	- "modern way" of **unstaging files** because it is more **intuitive**
	- fails with `fatal: could not resolve HEAD` if $\not\exists$ commits
```bash
git restore --staged data/list.txt plan.txt
```

2. When there are no commits yet present $\textemdash$ using `git reset <pathspec>`
	- alternative way to unstage files whether there are commits or not (serves more purposes than unstaging changes).
```bash
git reset plan.txt
```
#### `restore` command
Can accept multiple files or paths as inputs (i.e. `pathspec`).
```bash
git restore --staged .  # unstages all changes in cwd and subdirectories
```

To unstage file deletions staged using `git rm`, we can use `git restore --staged <pathspec>`. 

Meanwhile, to rid all staged and unstaged changes to ***tracked files***, we can add `--worktree` to the command.
```bash
git restore --staged --worktree . # nuke all changes in current folder and subfolders
```
#### Related detours
- able to amend the most recent commit, like fixing a typo in a commit message or excluding an unwanted change from a commit.
- able to reset (get rid of) uncommitted changes so that we can have a *fresh start* for a new commit.
### T1L6: Examining Revision History
Git commits form a timeline of snapshots of the tracked files in the staging area.
- each commit links to $\ge 1$ previous / parent commit (except the initial one). Some commits can have multiple parent commits.

> [!note] Branch
> A named timeline of commits is called a **branch**.
> - defaults to the name `master`, but now `main`.
#### Git data model
The Git data model consists of **objects** and **refs** (references).

> [!note] Revision Graph
> A Git commit graph (a.k.a. ***revision graph***) is a visualization of a repo's revision history, consisting of *one or more branches*.
> - edges in the revision graph represent the links between a commit and its parent(s). We can have both arrows or lines showing how each commit points to its parent.

<b><u>Object types</u></b>
- **==🟡commits==** $\textemdash$ nodes in the revision graph, a snapshot of the repo's state
- **==🟣blob==** (binary large object) $\textemdash$ stores file contents
- **==🔴tree==** $\textemdash$ represents a directory and records hierarchy of contents by referencing other blobs and trees
- ==🟢(annotated) **tag**== $\textemdash$ label-like object that can store additional metadata and point to a specific commit

> [!warning] Remark: Commits and SHA
> Commits are identified by their SHA value, a 40-character hexadecimal string that acts like a **fingerprint**. Every commit has a *unique hash value* that is used to reference it unambiguously.

<b><u>Refs</u></b>
References are used to name and track various points in a repository's history (i.e. they are **pointers** to serve as bookmarks).
![revision-graph-sample|150](../assets/revision-graph-sample.png)
- *`main`* is a **branch ref** pointing to the **latest commit** on a branch. When one creates a new commit, the ref moves to it.
- *`HEAD`* is a special ref typically pointing to the current branch and moves along with that branch ref.
	- in some cases, *`HEAD`* can point to a specific commit instead of a branch (i.e. a detached *`HEAD`*)

#### Useful Commands
```bash
git log --oneline --graph    # one line per commit with message in graph view
git log --stat               # more verbose log with number of inserts and deletes
git show <SHA_value>         # shows the detailed changes, even more verbose
```
