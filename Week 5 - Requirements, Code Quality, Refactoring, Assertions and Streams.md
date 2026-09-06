## 5.1 Introduction to Requirements
> [!note] Software Requirement
> A **software requirement** specifies a need to be fulfilled by the software product. These requirement(s) come from stakeholders, who are individuals or organizations involved or potentially affected by the software project.
> 

> [!tip] Software Project Types
> A software project can be:
> - a **brownfield project** to replace or update an existing software product.
> 	- i.e. adding online payment option to an existing university course registration system.
> 
> - a **greenfield project** to develop a new system from scratch.
> 	- i.e. building a new app for swapping tutorials, where *no such system exists yet*.

Identification of requirements is often ***not easy*** as stakeholders may not be:
- aware of their precise needs
- able to communicate requirements correctly
- willing to spend effort to identify requirements.

Stakeholders can include users (of the application), sponsors, developers, interest groups and government agencies etc.

> [!example] Requirement Types
> 1. **Functional requirements** specify what the system should do.
> 	- i.e. system should allow for user to search a book via its title.
>    <br>
> 2. **Non-functional requirements** specify constraints under which the system is developed and operated.
> 	- consists of ***data requirements*** (i.e. size, data volatility, persistence), ***environmental requirements*** (i.e. technical env which system would operate in or need to be compatible with), ***performance, security, usability, interoperability, maintainability, compliance with regulations*** etc.
> 	- i.e. search should return results within *two seconds*.
### Non-Functional Requirements (NFRs)
##### Examples
1. Business or domain rules $\textemdash$ size of the minefield cannot be $\lt 5$
2. Constraints on functionality / constraints on how project is done $\textemdash$ application testers only available during last month of project
3. Performance requirements $\textemdash$  system should respond within two seconds
4. Quality requirements $\textemdash$ system should be usable by a novice who have never perform such an action before /carried out an online purchase.
5. Process requirements $\textemdash$  project expected to adhere to schedule that delivers a feature set every month.

> [!warning] Remark: Extra effort in identifying NFRs
> **Extra effort** needs to be spent identifying NFRs because:
> - they are easy to miss (stakeholders may prioritize functional requirements).
> - they may be critical to the success of the software (i.e. application with good functionality but is too laggy is unlikely to succeed).
### Prioritizing Requirements
Requirements can be prioritized based of **urgency and importance.**
- need to keep in mind constraints in schedule (time), budget (money), staff (human) and quality goals.

We can organize requirements into priority categories, with scales to define the meeting of each category or level.
- Essential/Typical/Novel or Must-have/Nice-to-have/Unlikely-to-have
- High/Medium/Low
- Level 0, Level 1, Level 2

Out-of-scope requirements can be discarded.
- scope refers to the extent in which features should go.
### Quality of Requirements
##### Individual
For a *well-defined individual requirement*, it needs to be
- **unambiguous** $+$ **testable** (or verifiable) to state an observable result
	- testable involves some form of measurability
	- unambiguous means not being subjective and debatable

> **Example**
> The system should be usable by a novice who has never carried out an online purchase.
> - ambiguous since "usable" is debatable.
> - no metric of measurement.

- clear, correct, understandable, feasible, independent, atomic, necessary and implementation-free (i.e. use of abstraction).
##### Collection / Set
For a set of well-defined *requirements*, they should **together** be:
- consistent
- non-redundant
- complete

### Changing Requirements
Requirements are bound to keep changing while the product is being built because:
- stakeholders work out what they want by seeing something concrete (i.e. describe what they like and don't want in a feature).
- the world that the product lives in change (i.e. new regulation affects the implementation, competitor ships a new feature that users expect from the app).
- team learns what things actually cost (i.e. learn that some features not worth the effort).

> [!warning] Remarks
> - specification that is outdated does not become harmless, it becomes misleading (do extra work that is not required)
> - every change is a decision about what will not be built (need to visit the priorities that are competing)

## 5.2 Requirements Gathering

