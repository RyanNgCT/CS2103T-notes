## Tutorial 1: Tracing Code

### Architecture Diagram

![AB3-archi-diagram|260](../assets/AB3-archi-diagram.png)

#### Main Components $\textemdash \text{Main} + \text{4 core components}$
1. **Main** $\textemdash$ responsible for application launch and shut down (consisting of `Main` and `MainApp`)
	- on launch, init components in sequence and connect them to each other
	- on exit, shut down other components and invoke clean-up methods
<br>
2. `Ui` $\textemdash$ **presentation layer** of the application
<br>
3. `Model` $\textemdash$ ownership of application **in-memory data** and filtered contact list
<br>
4. `Logic` $\textemdash$ parsing of input and **execution of commands**
	- coordinates saving data through storage
<br>
5. `Storage` $\textemdash$ persistence of data 
	- reading and writing (saving) of data to the hard disk as JSON

6. **Commons:** Shared utilities that are used by multiple components.

> [!tip] Relationships between components
> - **User → UI:** The user enters commands and sees results through the interface.
> - **UI → Logic:** The UI sends commands for parsing and execution.
> - **UI → Model:** The UI displays contact data from the model and updates when that data changes.
> - **Logic → Model and Storage:** Logic changes or filters in-memory data, then saves it.
> - **Storage → Model and data file:** Storage converts model objects to and from the file on disk.
> - **Main → UI, Logic, Model, Storage:** Main creates and connects the components at startup.
### Sequence Diagram
Example sequence diagram for `delete 1`.
![AB3-sequence-diagram|470](../assets/AB3-sequence-diagram.png)


### API Services
Each of the four main components `Ui`, `Logic`, `Storage` and `Model` define API in an interface with same name as the Component, i.e. `{Component Name}Manager.java`
- i.e. `UiManager.java`

	![AB3-api-services|280](../assets/AB3-api-services.png)
### `Ui`
Main Component is the **`MainWindow`**, which is made up of the following sub-components:
- **`CommandBox`**
- **`ResultDisplay`** 
- **`PersonListPanel`**
- **`StatusBarFooter`**

All of `MainWindow` and subcomponents inherit from `UiPart` (abstract).
- `*Window` classes are *`UiPart<Stage>`*
- Subcomponents are *`UiPart<Region>`*

Utilizes JavaFX UI framework
- **layouts** contained within `{Subcomponent}.fxml`, located in `src/main/resources/view`.

Delegates command execution to `Logic`.
- Keep a reference to `Logic` as it relies on `Logic` to execute commands.

Listens for `Model` data changes so that it can update itself.
- depends on some `Model` subclasses to display `Person` object.

### `Logic`
![Logic-delete-sequence-diagram|650](../assets/Logic-delete-sequence-diagram.png)

1. When `Logic` is called to execute command, the command is passed to `AddressBookParser` (one of the `Parser`s).
	- `AddressBookParser` creates a parser matching the command, `*CommandParser` 
	- (i.e. `DeleteCommandParser` for delete action).

2. `*Command` object is returned (in this case `DeleteCommand`) and this is executed by the `LogicManager`.

3. `*Command` object communicates with `Model` to carry out the appropriate action.
	- abstracted to one step for simplicity (several interactions between `*Command` and `Model` are actually required).

4. Result of Command, i.e. `CommandResult` is returned from `Logic`

#### Parsing Process
1. `AddressBookParser` creates `*CommandParser`
2. Parser uses other classes to parse result, then creates and returns `*Command`

> [!warning] Remark
> `*CommandParser` implement the `Parser<T extends Command>` interface.
> - `AddressBookParser` ***does not*** implement such an interface.

### `Model`
#### Key Responsibilities
1. store all address book data (i.e. `Person` objects contained within the `UniquePersonList`).
2. stores `Person` objects selected by current filter in a separate filtered list, which is `ModelManager.filteredPersons`.
	- $\exists$ an immutable `ObservableList<Person> internalUnmodifiableList` that `Ui` can look at to update when the list changes.
	- **Full list** (`UniquePersonList.internalList`): holds every person in the address book. Adding, editing, deleting, and saving operate on this data.
	- **Filtered list** (`ModelManager.filteredPersons`): provides the people the UI should currently display. A `find` command changes its filter; a `list` command shows everyone again.

3. `UserPrefs` object stored to represent the user preferences for GUI.
	- exposed only via `ReadOnlyUserPrefs#getGuiSettings()`

#### Properties
- not dependent on other three core components








