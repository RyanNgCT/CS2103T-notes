![wk8_tutorial_task1|600](../assets/wk8_tutorial_task1.png)
### Question 1
For a class diagram:
- interface keyword should be wrapped in double angled brackets.

- for classes implementing an interface:
	- it should be a *triangle with line* (does not matter if solid or filled triangle) for either inheritance or implementing interfaces.
	- should be a **dashed line.**
	- when inheriting from a class, should be a solid line.

- `bill()` does not appear in the `Item` class, simply because `Item` does not implement it.

- a class or interface can have up to 3 boxes
	- it is optional to include empty boxes.
#### Visibility of Interface Methods
Default visibility in Java is package-private.
- But all interface methods default to **public**
#### Notations
Need to be precise so that we do not convey the wrong idea.
- Slight changes to notation can alter the meaning of the component of a diagram.
- Using the right symbol allows us to convey the information correctly.

### Question 2
- All methods should be contained within one box.
- Should only display an association as a line or an attribute and not both.

Dependency between `Inventory` and the `Billable` interface, as one of `Inventory`'s methods is: `generateNill(Billable)`.
- dependencies have a direction.

`Inventory` already has an association on the `Item` class.
- it is implied that `Inventory` is also dependent on `Item`.
- **Aggregation relationship:** `Inventory` works as a container of `Item`s (i.e. `Inventory` keeps `Item`s) $\implies$ do not need to show aggregation in class diagrams as it does not add much value.

It is perfectly fine to indicate return types.

### Question 3
Multiplicity may be `0..1` or just `1` (seems like each `Review` requires a `Rating`).

Composition adds value so it should be shown.
- the `Rating` is part of the `Review` $\implies$ both `Rating` and `Review` are one component, although they appears as two parts (i.e. whole-part relationship, not because of delete cascading).

### Question 4
Usually, we don't include the built-in classes like `String` (which is unnecessary).'

Multiplicity of `Review` can be either `0..1` or `1`.

`StockItem` is dependent on `Rating`.

### Question 5
In Object Diagrams:
- Need a colon before the `ClassName`
- Use of underlines (but this is not applicable in sequence diagrams)

### Question 6
Two classes are involved, but there should only be one object displayed.
- show parent or child, but not both.

Usually, we can show `:Item` or `:Billable` (supertypes) as well. This is fine provided that the exact subclass is not relevant to the purpose.
- but we are referring to the object by name of `"spanner"`, so we can use either of them $\implies$ use the exact subclass `:StockItem` instead.

Inheritance does not show up in Object Diagrams.
### Question 7
We **do not show dependencies** in object diagrams as they occur between the code of classes and not objects.

We **do not show multiplicities** in object diagrams.
- Multiplicities tell us how many objects make up the object structure.
- An object diagram already will convey this.

It is more common and preferred to show an enumeration under `:Review`.

![wk8_tutorial_task2|500](../assets/wk8_tutorial_task2.png)
### Question 8
Not correct.
- no underline in sequence diagram.
- constructor activation bar should hit the name box.
### Question 9
Not correct. 
- activation bar should not be longer than the return arrow position (handover control; is no longer active).
- return arrow should start at the end of the activation bar.
### Question 10
Not correct.
- `Tag`'s constructor is being called by `Person p`.

### Question 11
Correct.
- `addPerson()` is being called on the `PersonList` object. `p` is passed as a parameter.

Able to omit all of the return arrows.

### Question 12
- The larger box is correct
- Corner of frame identifier should be cut off (cosmetic thing).
	- condition for looping should be in square brackets, **not** in normal parentheses.

### Question 13
`addPerson()` activation bar at some point calls `add()` in the same lifeline/object $\implies$ activation bar of `add()` is on top.
- return arrow returns to the parent's activation var.

