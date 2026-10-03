More major problems include missing components such as:
- **missing** important user story
- **missing** important NFR

Can make or break the application entirely $\implies$ significant performance, security requirements.

> [!example] Minor problems
> More **minor mistakes** in documentation include:
> - mistakes in step numbering $\textemdash$ reorder
> - misclassifying a non-functional requirement $\textemdash$ does not matter if we meet the requirement
> - unnecessary glossary term
> - put UI detail in the use case
> - inaccurate phrasing of user story

> [!warning] Remark
> Minor issues may be **more visible** and more likely to be fixed than the major ones. But it is important to fix the more severe ones.
> - impact or damage from the bigger problems can be more severe

> [!warning] Remark
> Requirements are rather **subjective**, case-by-case and open to interpretation.
> - not always black and white $\implies$ need to consider pros and cons.
> - no choice but make a **judgement call** on the potential costs to decide how much effort, and **verify the decision** by stakeholders (rather than making assumptions).
#### Example of Decisions
When to save data to disk

Only if user gives a command to save data and when the application is closed
- fewer writes, but higher risk of data loss (if user forgets or application crashes).

After every user command (redundant write operations) or after every user command that changes data (better)
- more writes, no risk of data loss.
- users will prefer these options.

> [!tip] Workarounds for concerns
> - worried about saving data after an incorrect action $\implies$ mitigate using `undo` command
> - worried about UI flag $\implies$ use of multiple threads (one for `Ui` and one for saving)
> 	- this may have additional complications (i.e. introducing premature optimization)

### Method Signature Change
1. Affects **abstraction** because previously we are dealing with a list of tasks, now a file.
2. **Coupling** has **increased** because the task list is now coupled to a `File` object.
3. Task list exists in a file, so **cohesion** is **not as strong** as before (has loosened).
4. **Dependencies** is another word for coupling.

### UML Diagrams
Diagrams can be about the same system, just different aspects.

| Diagram  | What it shows                                | Temporal Locality                                                 |
| -------- | -------------------------------------------- | ----------------------------------------------------------------- |
| Object   | Object structure at a specific time          | A moment (a photo of the football hame)                           |
| Class    | Class structure                              | All the time (rules of the game that must be enforced throughout) |
| Sequence | How entities interact in a specific scenario | A specific time period (a goal scoring strategy)                  |
#### Drawing UML Diagrams
*Need to draw diagrams with their purpose in mind.*

Draw UML diagrams to explain the already implemented code.
- quick and dirty to provide barely enough details

Explain what to implement based on an idea (even more useful than the first).
- requires it to be neater (more detailed, but not too verbose)
- requires high maintainability (use a tool supporting incremental edits like PlantUML)
- requires future proofing
	- multiple smaller diagrams instead of a all-in-one
	- omit volatile parts that are subject to change (minimal number of changes)
	- draw at a higher level of abstraction (pseudocode level)

### Testing
When performing unit test of a SUT with a dependency, we can use dependency injection.

Making some code easier to test via testability.

Extent in which the code is tested via test coverage.

