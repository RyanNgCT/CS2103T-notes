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
#### Solution
Force communication through an interface known to both parties.
##### Generic Description
![observable-interface-gendesc|450](../assets/observable-interface-gendesc.png)
- `<<Observer>>` is an ***interface***, with any class able to observe said `<<Observerable>>`.
	- any number of `<<Observer>>` objects can listen to/watch changes of `<<Observerable>>`, hence the multiplicity `*`

- `<<Observerable>>`s maintain a list of `<<Observer>>` objects.
	- `addObserver(Observer)` adds new Observers to said list.

- when there is a change in the `<<Observerable>>`, the `notifyObservers()` method invokes `update()` all observers in the list.
##### Polymorphism in `Observer` pattern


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

