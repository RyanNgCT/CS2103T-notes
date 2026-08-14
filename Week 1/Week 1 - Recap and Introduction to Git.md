## Object-Oriented Programming
### W1.1a Introduction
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

Programming languages can support more than one paradigm, such as procedural, functional, object-oriented and logical programming paradigms.
- OOP is higher level than procedural as it works with objects, which are an abstraction over data related functions. Classes contain simple data structures (like a `struct`)
### W1.1b,c Objects
> [!note] Object
> An **object** in OOP has state and behaviour, similar to objects in the real world. It models real systems and fulfil their assigned roles.
> - state comes in the form of data
> - behaviour (i.e. *the ability to do things*) comes in the form of operations on said data

> [!example] Properties of Objects
>1. OOP views the world as a network of interacting objects.
>2. OOP solutions create a "virtual simulation" of real-world scenarios programmatically. It does not need to be an exact replica of the real-world object (i.e. no need to follow exactly).
> 	  - i.e. `Highlighter` object can be replace by functionality `canHighlight()` or `highlights()` 
> 3. Each object has state and behaviour.
> 4. Every object has **an interface** where other objects can interact with it and **an implementation** that supports the interface but may not be accessible by the other objects.
> 	- i.e. web interface for displaying request and responses. backend processing (implementation) to derive responses.
> 	- interface specifies how other objects interact with said object.
> 	- implementation is the internal facilitating interactions that are not exposed.
> 5. Objects interact by **sending messages** to each other.
> 	- result is `SenderObject` receive response and/or `ReceiverObject`'s state changed
> 	- message can be somewhat thought of as an instruction to execute

Objects in OOP is an abstraction mechanism as it abstracts away lower-level details and works with things at *larger units*.
- i.e. don't need to know implementation when interacting with the services provided by interfaces.
### W1.1d Encapsulation of Objects
> [!note] Object Encapsulation
> An **object** is an encapsulation of some data and related behaviour in two ways:
> 1. **packaging** $\textemdash$ objects package data and related behaviour in one self-contained unit.
> 2. **information hiding** $\textemdash$ data is usually hidden and only accessible via object's interface.

Encapsulation has the connotation of **containing something**, *does not* have to do with abstraction (high versus low level).
### W1.1e Classes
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
### W1.1f Defining Classes
> [!example] Properties of Classes
> 1. Defining a class introduces a *new object type*
> 2. Every object has some object type $\iff$ every object is an instance of some class.
> 3. A **class definition** is like a *template for object* that specifies the attributes and methods that the object has.
> 4. The `new` operator creates new instances of a class.
> 5. (Instance) methods operating on a given object type are defined in the class for the respective object.
> 	- exceptions are inherited (in parent class) and `static` methods (take in `Person` object as a param and operate on it while being outside `Person` class).
> 	

> [!warning] Remarks
> - Classes can be named meaningfully as required. The Java convention is to use `PascalCase` for class names.
> 
> - The code for a class is usually placed in the file whose name matches the class (i.e. `Person` class in `Person.java`).
>   
> - When a class is defined with `public`, it can be used in other classes. But attributes being `private` can only be access within the class containing them.
#### Constructors
> [!example] Properties of Constructors
> 1. Name of Constructor $=$ Name of Class.
> 2. The keyword `static` is **omitted**, unlike other methods.
> 3. Constructor does not `return` anything, besides a reference to the created object, by default.
> 4. When `new` keyword is used, Java creates an object and calls the constructor to initialize instance variables and then a reference to the new object is returned by the constructor.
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
We can add another constructor to the same class with the same name, as long as the parameter list differ.
```java
public Time(int h, int m, int s) {
	hour = h;
	minute = m;
	second = s;
}

Time justBeforeMidnight = new Time(11, 59, 59);
```
#### `this` keyword
> [!note] `this`
> `this` is a **reference variable** in Java referring to the *current object*. `this` can be used the same way that we use the name of an object (i.e. passed as an argument to other methods).
> - cannot assign anything to `this`.
> - cannot declare `this`.
> - can read + write to the instance variables of `this`.
> - can be used to reference attributes or instance methods of the current object.

**Example use case 1**
use of the `this` keyword to tell apart the names of parameters and instance variables.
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