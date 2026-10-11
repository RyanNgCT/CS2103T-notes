## 9.1 Conceptual Class Diagrams (OODMs)
Analytical process for identifying objects and classes is recognized as one of the most difficult areas of object-oriented development.

> [!note] Domain Modeling
> **Domain Modeling** refers to modeling the problem domain, including the relevant information required to be examined to understand a problem in the real world.
> - useful for understanding the problem domain and therefore the success of the project.

### How-to: domain modeling?
It can be done using:
- **domain-specific modeling notation**, provided this exists (i.e. modeling banking workflows using elements to represent loans, accounts, transactions etc.).
- **general-purpose modeling notation** such as **UML** (i.e. using UML activity diagram for modeling loan application workflows).
- other general-purpose notations (i.e. org chart to model organizational employee hierarchies).

> [!note] Conceptual Class Diagrams
> **Conceptual Class Diagrams** capture the class structures that exist in the problem domain.
> - are a might lighter version of class diagrams
> - a.k.a. OO domain models (or OODMs)

Are not the same as conceptual class diagrams (CCDs), which are one of the many types of domain model for modeling OOP problems.
#### Example: CCD of snakes and ladders
- Played by two or more `Player`s using a `Board` and a die and the `Board` has a number `Snake`s and `Ladder`s.
- `Board` has 100 `Square`s each marked `1` to `100`.
- Each `Player` owns a `Piece`, which can be moved from one square to another.
- `Player`s take `Turn`s to throw the die.

![ccd-snakes-and-ladders|400](../assets/ccd-snakes-and-ladders.png)

> [!example] Properties of Conceptual Class Diagrams
> 1. CCDs **do not contain solution-specific classes** (i.e. classes $\in \text{Solution Domain}, \not\in \text{Problem Domain}$) $\implies$ are about the problem domain.
> 	- i.e. `DatabaseConnection` can appear in a class diagram, but not in a CCD since it is related to the solution but is not an entity in the problem domain.
> 	- Class Diagrams are about the solution domain
> <br>
> 2. CCDs **represent the class structure of the problem domain** and *not their behaviour*.
> 	   - similar to class diagrams.
> 	   - to show behaviour, use sequence diagrams.
> <br>
> 3. CCD notation is a **subset of class diagram notation** that *omits methods and navigability*.

## 9.2 Activity Diagrams
> [!note] Workflows
> **Workflows** involved in software projects define the flow in which a process or set of tasks is executed.
> 
> Understanding workflows is important for the success of software projects.

Software needs to take into account workflows for various tasks in the real-world.

> [!note] Activity Diagram
> **UML Activity Diagrams (AD)** can model workflows. They are the UML equivalent of flow charts.
> 
> An activity diagram captures an activity through its *actions* and *control flows* (that it is composed of).
> 
> ![activity-diagram-sample|370](../assets/activity-diagram-sample.svg)

> [!note] Action
> An **action** is a single step in an activity that is shown as a rectangle with **rounded corners**.

### Linear Paths
> [!note] Control Flow
> **Control Flow** shows the flow of control from one action to the next. This is done by drawing a line with an arrowhead to indicate direction of flow.
> - there is a slight different between the start and end nodes, which represent the start and end of activity respectively.
>   
> ![control-flow-linear-path|180](../assets/control-flow-linear-path.png)

**Example:** bus
![activity-diagram-linear-path|350](../assets/activity-diagram-linear-path.png)

#### Rules
1. Start and end arrow heads need to be in the correct order.
2. Action boxes should have **rounded corners**.
3. There should not be any double-headed arrows, since a flow is sequential.

### Alternative Paths
> [!note] Branch Node; End Node
> A **branch node** shows the start of alternative paths.
> 
> A **merge node** shows the end of alternative paths.

Both branch and merge nodes are **diamond shapes**. 

> [!note] Guard Condition
> A **guard condition** is a boolean condition that *should be true* for execution to take that particular path.
> - ==🟡**exactly one of the guard conditions** should be **true**== at a given branch node.
>   
> ![guard-condition-alt-paths|350](../assets/guard-condition-alt-paths.png)

Guard conditions must be in **[square brackets]**.

**Example:** Alt paths for the activity *"shop for product"*.
![activity-diagram-alt-path-eg|200](../assets/activity-diagram-alt-path-eg.png)

#### Acceptable Simplifications
1. Omitting the merge node if it does not cause ambiguities.
2. **Multiple arrows** can **start** from the **same corner** of the branch node.
3. Omitting the `[else]` guard condition.
	- there are `n` alternative paths and we label `n-1` of them $\implies$ remaining path is automatically interpreted as `[else]`

	![alt-path-simplifications|300](../assets/alt-path-simplifications.png)

### Parallel Paths
> [!note] Fork Node; Join Node
> **Fork nodes** indicate the start of concurrent/parallel flows of control.
> 
> **Join nodes** indicate the end of parallel paths.
> 
> ![parallel-paths|400](../assets/parallel-paths.png)

Both fork and join nodes are indicated using a **bar**.
- we **cannot omit** the bar for the join node!

All parallel paths **should be completed** before the execution can start on the outgoing control flow of the join.
- i.e. both paths when there are two parallel paths.

**Example:** Parallel paths for online catalog browsing
![online-catalog-browsing-parallel-paths|200](../assets/online-catalog-browsing-parallel-paths.png)

> [!warning] Remark: Interleaving
> In parallel paths, interleaving between steps are possible, as long as **all paths are completed eventually** and **actions** in each path **follow the given order**.
