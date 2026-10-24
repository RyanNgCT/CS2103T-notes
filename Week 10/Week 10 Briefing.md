### Architecture
Consists of the high level structures and important technical decisions.
![architecture.png|250](../assets/architecture.png)

Predicting what the system is going to be and then ensuring that the prediction is correct.
- architects need to know more things like how to model the software, experience (predicting how things will go).
- companies want architects in software engineering roles with the advent of AI $\implies$ used to require 10 years to become an architect.
	- industry does not need as many SWEs anywhere.
	- AI can help us get there faster.
### Acceptance Testing
Acceptance Testing is a type of testing.
- users have no knowledge of the code, but they have it on the external behaviour only $\implies$ most likely to be black box.
### Equivalence Partitions
![test-heuristics|400](test-heuristics.png)

Determine from the JavaDoc which says what is advertised
- use boundary near too long and too short.
- ensure cover all partitions, all boundaries

Type mismatched inputs should be omitted from equivalence partitioning, when using a strongly-typed language.
### Unit Testing
Remove any dependencies (i.e. anything that a method calls that is elsewhere are dependencies).
- isolate the SUT and use Stubs or Mocks or dependency injection
### Integration Testing
Should we include test cases of the unit's as well? $\textemdash$ **no**, we just test the integration with other dependencies.

Integration tests focus on the interaction between components, they don't test the behaviour of individual components.

Possible to combine unit and integration testing to a ***hybrid approach*** for convenience.
- hybrid approach indicates that we are doing it at the same time.
- Invest in writing short and simple methods such that we can do it together and have less test cases $\implies$ payoff for writing good code is that test cases are simpler and fewer.

Code that looks correct may not stay correct all the time.
- changing something somewhere else can screw up the code (may not even be in the PR change).
### Assertions, Exceptions
Line 6: if it is an assumption, the comment (i.e. JavaDoc) should mention something about it
- either an undocumented assumption or an exception.


Lines 7 to 9: Slight mismatch on what is written on the JavaDoc vs what is implemented.
- two things can be equivalent, but we don't know as we are making assumptions
- is a dangerous problem
### Coupling and Cohesion
dependency is created on `AccountManager` 
### Defensive Coding

### AI
Safer to get AI to follow what we know and what works for us.
- some practices are to make the code easier to maintain $\textemdash$ avoid duplications.
- some practices meant to improve human readability $\textemdash$ use good method names and keep methods short.

