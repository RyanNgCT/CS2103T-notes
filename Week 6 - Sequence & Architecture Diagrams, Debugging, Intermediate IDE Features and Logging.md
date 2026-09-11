## 6.1 Sequence Diagrams

> [!note] Sequence Diagrams
> **Sequence Diagrams** model the interactions between various entities in a system, with respect to a *specific scenario*.
> - useful to model scenarios to *verify that the design of internal interactions* **meet** the expected outcomes.
### Use cases
- model how system components interact with each other to respond to a certain user action.
- model how objects in a component interact with each other to respond to a method received from another component.
#### Sample
1. Assume `m:Machine` has been instantiated.
2. call `m.producePrototype()`.
3. instantiate `prototype:Unit` using `Unit()` constructor
4. loop and call `prototype.stressTest()` 5 times.
5. return `prototype`

![sequence-diagram-sample|350](../assets/sequence-diagram-sample.png)

```java
class Machine {
    Unit producePrototype() {
        Unit prototype = new Unit();
        for (int i = 0; i < 5; i++) {
            prototype.stressTest();
        }
        return prototype;
    }
}

class Unit {
    public void stressTest() {

    }
}
```

### Basic Notation

![sequence-diagram-basic-notations|450](../assets/sequence-diagram-basic-notations.png)


> [!example] Properties of Notation
> 1. **Method calls** invoked with **solid arrows** and method name, **return of control** (and values) using **dashed arrows**.
> <br>
> 2. In sequence diagrams, the class/object name is not underlined (unlike for object diagrams).
> <br>
> 3. **Synchronous** method calls *(i.e. blocked until return)*: use **filled arrowheads**
> 	- applies to most Java method calls
> <br>
> 4. **Asynchronous** method calls (i.e. not blocked, don't have to wait until return): use **lined arrow** heads.
> 	- out of scope for textbook
> 	  
> 	|synchronous|asynchronous|
|---|---|
|───────▶|───────**>**|

#### Minesweeper game
We invoke `:TextUi`, an unnamed instance of the class `TextUi`. This is only allowable if we have one instance. 
- for $\gt 1$ instance: make sure to name the objects, i.e. `TextUiA:TextUi` and `TextUiB:TextUi`.

**Steps**
1. Player calls `newgame()` on `:TextUi`.
2. `:TextUi` shows the minefield.
3. Player calls `clear(x,y)` on `:TextUi`
4. `:TextUi` shows the updated minefield.

	![sequence-diagram-sample-2|175](../assets/sequence-diagram-sample-2.png)

#### Erroneous Notations
1. **Activation bar is too long**
	- activation bar of method cannot start before method arrives 
	- activation bar of method cannot end after it returns (saying the method continues execution after it returns)

	![activationBarTooLong|375](../assets/activationBarTooLong.png)


2. **Broken activation bar**
	- activation bar should be unbroken while the method is execution, even if it calls another function (i.e. from invocation until return)

	![brokenActivationBar|430](../assets/brokenActivationBar.png)

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$

### Loop Notation
Loops are represented by a rectangle with a tag of `loop` and a `[condition]`.

![sequence-diagram-loop|150](../assets/sequence-diagram-loop.png)

#### Example
Player calls `TextUi#mark(x,y)` or `TextUi#clear(x,y)` until game is either `won` or `lost`.
- if so then we return `minefield` (updated)

	![sequence-diagram-loop-eg|200](../assets/sequence-diagram-loop-eg.png)

### Object Creation
Instantiating object consists of two parts:
1. Arrow representing the constructor arrives at side of the box representing the instance itself (i.e. the object).
2. Activation bar *attached to the object* represents the period in which the constructor is being executed.

	![sequence-diagram-obj-creation|300](../assets/sequence-diagram-obj-creation.png)

#### Example
`Logic` object creates a new `Minefield` object.

![sequence-diagram-obj-creation-eg|270](../assets/sequence-diagram-obj-creation-eg.png)

### Minimal Notation
We can discard **activation bars** and **return arrows**, if the omission *does not result in ambiguities* or *loss of information relevant to purposes of the sequence diagram*.
- can also omit method parameters if they don't matter to the purpose of sequence diagram, i.e. `foo(...)` vs `foo(int size, double weight)`.

	![sequence-diagram-minimal-eg|300](../assets/sequence-diagram-minimal-eg.png)

$$
\begin{align}
\\\\\\
\end{align}
$$
### Object Deletion
UML uses an `X` at the end of a lifeline of an object to indicate deletion.
- indicating `X` $=$ object ceases to exist at that point

![sequence-diagram-obj-deletion|250](../assets/sequence-diagram-obj-deletion.png)


We can use object deletion notation to indicate when objects are ready to be garbage-collected (i.e. no longer referenced).
- Java doesn't support a `delete` operation per se.
#### Example: Deletion of Minefield Object
1. Call `reset()` on `:Logic`.
2. While executing `reset()`, `:Logic` deletes the `:Minefield` object.
3. `reset()` returns to its caller.

![sequence-diagram-obj-deletion-eg|270](../assets/sequence-diagram-obj-deletion-eg.png)

#### Example: Clean-up of Dish Object

```java
class Chef {
	void cook() {
		Dish d = new Dish();
	}
}
```

1. Call `cook()` on `:Chef`
2. Initialize `d:Dish` using constructor
3. When `cook()` ends, `d:Dish` becomes eligible for garbage collection.
4. `cook()` returns to caller

	![sequence-diagram-obj-deletion-eg2|250](../assets/sequence-diagram-obj-deletion-eg2.png)

### Self-invocation
We can show an object calling its own method as follows.

1. call `foo()` on `:Gizmo`
2. when executing `foo()`, call `bar()` on `:Gizmo`
3. `bar()` returns a result to its caller `foo()`
4. `foo()` returns to its caller


	![sequence-diagram-self-invocation|210](../assets/sequence-diagram-self-invocation.png)

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$

#### Example of a Callback
This is a callback because Book calls a method in Chapter and while handling that Chapter calls a method in Book.

1. call `write()` on `:Book`
2. while executing `write()`, call `getText()` on `:Chapter`
3. while executing `getText()`, call `getAuthor()` on `:Book`
4. `getAuthor()` returns to caller `getText()`
5. `getText()` returns to caller `write()`
6. `write()` returns to its caller

	![sequence-diagram-callbacks|320](../assets/sequence-diagram-callbacks.png)

#### Unrolling methods
One long chained method
```java
new Book().add(new Chapter());
```

Break down the above into three steps.
- Initialize Book
- Initialize Chapter
- Add Chapter to book $\textemdash$ `add(c)`
```java
Book b = new Book();
Chapter c = new Chapter();  // c is a temporary variable used for unrolling
b.add(c);
```

![unrolling-methods-1|175](../assets/unrolling-methods-1.png)

One long chained method
```java
Person person;
person.getAddress().printStreet();
```

Break down the above into three steps.
- Initialize `person:Person`
- call `getAddress()` on `person` to get `a:Address`
- call `printStreet()` on `a`

![unrolling-methods-2|250](../assets/unrolling-methods-2.png)

$$
\begin{align}
\\\\
\end{align}
$$
### Alternative Paths
UML uses `alt` frames to indicate alternative paths.
- each frame consists of $\ge 1$ partition.
- **no more than one alternative partition** is executed in an `alt` frame $\implies$ can have none of the partition execute; but cannot have multiple partitions executing.

	![sequence-diagram-alt-paths|200](../assets/sequence-diagram-alt-paths.png)

#### Example
If `mined_cell` is `true` then:
- `setMine()` called on `:Cell`

Otherwise:
- `setCount(count)` called on `:Cell`

	![sequence-diagram-alt-paths-eg|220](../assets/sequence-diagram-alt-paths-eg.png)




