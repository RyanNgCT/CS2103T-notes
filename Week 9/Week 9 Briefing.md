### Question 1
```java
class LibraryCatalog{
    //...
    public void updateAuthorInfo(Book b, String info){
        try {
            b.author.setInfo(info);
        } catch (ReadOnlyBookException robe){
            System.out.println(">>>>Error: author info cannot be edited!");
        }
    }
}
```

Option 1: Separation of Concerns' opposite is of mixing of concerns.
- talking about cross-cutting concerns like mutating of data and use interactions.
- maybe violating separation of concerns.

Option 2: SRP, is about a class.
- one reason to change implies one responsibility. multiple reasons to change implies multiple responsibilities.
- maybe violating as well

Option 3: LSP
- not violated

Option 4: Open to extension, should be able to reuse the implementation existing.
- one way of reusing is using a subclass and then override the parent's methods.
- can reuse the `System.out.println` message
- maybe

Option 5: Law of Demeter (this is the violation)
- tells us about which object we shouldn't talk to and which we can
	- is we receive something as a parameter, then we consider it as a friend $\implies$ able to invoke methods.

- Line 5 $\textemdash$ `author` Object is a friend of `Book`, but not a friend of `LibraryCatalog`.

- We care about this because `Book` maintains a reference to `Author` object within its internal structure.
	- suddenly, `LibraryCatalog` has a dependency on the internal object structure of `Book` $\implies$ when `author` changes, then we may need to change `LibraryCatalog` also.

#### Accessors
Even if we provide a `getter` for `author`, the dependency still remains.

#### Resolving the issue
- Send the `Author` object directly inside.
- Ask the `Book` to be the one to change the `author` information (which is fine).

### Question 2
CCDs are a model of the real world.
- terms classes, objects and attributes are alright

Option A: should not mention `variable` and `ArrayList`
Option B: should not mention `methods`
Option C: remove design, efficient and implement.
### Question 3
CCDs, object diagrams and activity diagrams can model problem domains.

Sequence diagrams can also model problem domains, but it will be in more natural language.

Class diagrams **cannot** be used to model problem domains.

Use case diagrams normally are used to model solutions (tell us which diagram can be used for which aspect).
- understand who are the people involved and how do they do the manual things.

### Question 4
The SDLC processes are catered to match the project and environment.
- take specific parts of models like scrum.

### Question 5
Try to keep each document or section within a single category.

### Question 6
Multiplicities have changed.
- can constraint with a note (student can take up to 1 primary and 3 focus areas).

### Question 7
Important to handle errors appropriately (don't treat errors as commands).
- cannot assume other's code will behave as expected $\implies$ defend code against mistakes by others

**Misunderstandings**: use assertions (like smoke detectors).
- create wrong code $\implies$ need to stop the program as there is no recovery.

**Mishaps:** use exceptions (detect, indicate and allow for recovery)

**Mysteries:** use logging 
- debugger can be used as a next step to explore deeper

**Misuse:** use defensive mechanisms
- write code in such a way that it defended
- not mutually exclusive from the others (is using assertions, exceptions and logging, with other components as well).

### Question 8
Have to assume that the system will still fail, so still use exceptions.





