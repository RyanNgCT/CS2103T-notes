## 8.4 Testing Types
### Integration Testing
Assumes that system is *divided into components* and have **passed their own unit tests**.
- components work perfectly when they standalone, but may not be the case when put together.

> [!note] Integration Testing
> **Integration Testing** involves testing whether *different parts of software* work together as expected.
> - focus on the interactions only.
> - aims to discover bugs in the "glue code" w.r.t. **how components interact** with each other.
> - i.e. *call right methods and return correct results?*

An integration test can involve $\ge 2$ components (usually 2).
- does the entire system work correctly and solve the user's problem?

Bugs found using integration tests are often caused by misunderstanding what the parts are supposed to do (vs what they do in reality).
- (some) developers may be **working under false assumptions** $\implies$ throw a `null` or an `Exception`?
- i.e. `Car` depends on `Engine` and `Wheel`. `Car` class assumes wheel supports $\le 200$ mph when it only does $\le 150$ mph in reality $\implies$ should be picked up by integration test.
#### Implementing Integration Tests
Not about *repeating unit tests with actual dependencies* (i.e. replacing stubs with actual ones), but about ==**additional test cases** focusing on the *component's interactions*==.

##### Pure unit and integration testing
Use of stubs.
- test case for integration has interactions for success and failure (don't care of the "why" of the failure)
```
Sample Test
1. Unit test both `Engine` and `Wheel`.
2. Unit test `Car` in isolation of `Engine` and `Wheel` (using stubs for both the dependencies).
3. Do an integration test for `Car` by using it with `Engine` and `Wheel` classes.
```

##### Hybrid Approach
Use a hybrid of unit and integration tests *at the same time* to **minimize the need for stubs**.
- ⚠️car is no longer tested in isolation of its dependencies.
- typically has more scenarios (more than just one success and one failure scenario)
```
Sample Test
1. Unit test both `Engine` and `Wheel`.
2. Do an integration test for `Car` by using it with `Engine` and `Wheel` classes to ensure that `Car` integrates properly.
   i. Include unit tests for `Car`
   ii. Include integration tests for `Car`, `Wheel` and `Engine`
```

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
### System Testing
> [!note] System Testing
> **System Testing** involves taking the whole system and testing it against the system specification.
> - typically done by the QA (or *testing*) team, who are part of the SE team or software vendor. But can be done by devs in smaller projects.

*System test cases* are based on the specified external behaviour of the system.
- sometimes, the tests may go beyond the bounds defined by the specification.
- useful to check if system fails gracefully when pushed beyond limits.

##### Sample Test Case
SUT is a browser.
```
Test case: load a web page that is too big
* Input: loads a web page containing more than 5000 characters.
* Expected behavior: aborts the loading of the page and shows a meaningful error message.
```
Success is defined as expected behaviour and failure would occur if the browser attempts to load the large web page and crashed.

#### NFRs of System testing
- Performance Testing $\textemdash$ ensure quick system response.
- Load Testing (a.k.a. *stress or scalability test*) $\textemdash$ ensure system works under heavy load.
- Security Testing $\textemdash$ ensure security of system.
- Compatibility Testing (a.k.a. *interoperability test*) $\textemdash$ ensure system can work with other systems.
- Usability Testing $\textemdash$ ensure ease of using the system.
- Portability Testing $\textemdash$ ensure system works on different platforms.

#### Test Automation
For a GUI application, product-level testing needs to be done through the GUI, which can be harder to test than a CLI/API because:
- GUI can support large number of operations in **arbitrary orders**.
- GUI operations are **more difficult to automate** than API testing $\textemdash$ reliable automation of tests and verification of behaviours is harder than calling an operation and checking its expected value
	- Regression Testing of GUIs can be difficult
- **Appearance (and behaviour)** of GUI can **vary** across platforms and environments.

![testing-GUI|200](../assets/testing-GUI.png)

> [!quote]  Best practices
> ✅Move logic out of GUI as much as possible $\implies$ rest of the system is tested using automated API testing.
> - number of test cases can be greatly reduced.

**Automated GUI Testing tools**
- TestFX for testing JavaFX GUIs
- Visual Studio "record replay"
- Selenium, Playwright, Cypress and Puppeteer for web GUIs.

$$
\begin{align}
\\\\\\\\
\end{align}
$$
### Acceptance Testing
> [!note] Acceptance Testing
> **(User) Acceptance Testing** are tests performed to ensure that the system *meets the user requirements*.
> - provide assurance to the customer that the system does what it is intended to do (POV of the actual users).

Acceptance test cases are often defined at the **beginning of the project** based on the use case (or requirements) specification.
- successful completion of UAT is often a prerequisite to project sign-off.

> [!example] Properties of Acceptance Testing
> 1. Acceptance tests come **after system tests.**
> <br>
> 2. Acceptance tests involve testing the **entire system.**
> <br>
> 3. Passing system tests **does not necessarily mean** also passing acceptance tests.
> 	- system working on test environment may not work in the same way as in deployment $\implies$ there could be subtle differences
> 	- system can conform to system spec but fail to solve the problem for the user due to flawed system design.
#### System vs Acceptance Testing
Both system and acceptance testing focus on testing the product, from the outside.

| System Testing                                                  | Acceptance Testing                                                                                 |
| --------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- |
| Done against the system specification                           | Done against the requirements specification                                                        |
| Done by testers of the project team                             | Done by a team that represents the customer (can be real users or testers representing real users) |
| Done on the development environment or a *test bed*             | Done on the deployment site or on a *close simulation* of the deployment site                      |
| Both ==🔴negative* and positive test== cases                    | ==🔴*More focus*== on **positive test cases** (does not mean negative are completely excluded).    |
| POV of the QA                                                   | POV of the user                                                                                    |
| *The system shall allow sorting by the sender's email address.* | *I want to find an email from a given sender quickly.*                                             |
- *Negative test cases* are cases where the SUT is not expected to work normally (i.e. provided incorrect inputs).
- System specification corresponds to the requirements specification.

#### System vs Requirement specification
Requirements and System specifications need not be the same, but they can be contained within a single document.
- system specification can be written either targeting users or engineers.

| System specification                                                                                                                                | Requirements specification                                                                                     |
| --------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| can also include details on how it will fail gracefully when pushed beyond limits, how to recover, etc. (i.e. more extensive than requirements)     | limited to how the system behaves in normal working conditions                                                 |
| written in terms of how the system solves those problems (e.g., explain the email search feature)                                                   | written in terms of problems that need to be solved (e.g., provide a method or API to locate an email quickly) |
| could contain additional APIs not available for end-users (for the use of developers/testers)                                                       | specifies the interface available for intended end-users                                                       |
| from the product designers who translate requirements into specification to satisfy user needs.<br><br>engineers will implement this specification. | from the business analysts who find out needs from end-users (similar to `user stories`).                      |
### Other Testing Types
> [!note] Alpha Testing
> **Alpha Testing** is performed by the end-users, under controlled conditions set by the software dev team.

> [!note] Beta Testing
> **Beta Testing** is performed by a select subset of target users of the system in their *natural work setting.*

> [!note] Open Beta Release
> An **Open Beta Release** is the release of not yet production quality, but almost there software to the general population.
> - i.e. Gmail was in "beta" for many years before the label was removed.

> [!note] Dogfooding
> **Dogfooding**  is when creators use their own product to experience how end-users experience the product.
> - derived from "eating your own dogfood"
> - differs from acceptance testing, where devs become the end-user instead of pretend to be the end-user

For dogfooding to be useful, need to **deliberately collect and process observations**, in addition to using the product.
##### Dogfooding Example
Getting some employees to use email software that the company has created on a daily basis.

> [!success] Advantages of Dogfooding
> - long-term, authentic use of software can help *identify areas of improvement* that often short-term testing may not encounter.
> - can help to improve product design and the user experience through observations collected.

### Alternative Testing Approaches
#### Scripted Testing
> [!note] Scripted Testing
> **Scripted Testing** involves first writing a set of test cases based on the expected behaviour of the SUT, then performing testing based on said test cases.
> - test cases are **predetermined** even before testing starts, ***does not*** require executable script.

> [!success] Advantage of Scripted Testing
> Scripted Testing is **more systematic** and likely to **discover more bugs** given *sufficient time*.

> [!fail] Disadvantages of Scripted Testing
> - Scripted Testing can be **costly to set up** and **take longer** than exploratory testing to reach certain bugs.
> - Certain things that the tester **does not think of** will **not** get tested (worry that test cases omitted turned out to be bugging)
$$
\begin{align}
\\\\\\\\
\end{align}
$$
#### Exploratory Testing
> [!note] Exploratory Testing
> **Exploratory Testing** involves devising test cases on-the-fly, creating new test cases based on the results of past test cases.
> - *"simultaneous learning, test design and test execution"* $\implies$ follow-up test cases are based on behaviour of previous cases.
> - driven by *observations* made during testing, usually **done manually**, provides the ability to **improve and refine** tests as we execute them.

 a.k.a. *reactive testing*, *error guessing* technique, *attack-based testing*, *bug hunting*

- Exploratory Testing is not entirely made up, as the tester will already have a set of tests that they know to be able to find certain bugs (mostly still planned).
##### Steps for Exploratory Testing
1. Start with testing areas identified as error-prone, based on past experience.
2. Conduct tests for the operations where more faults are found (requires some form of customization).

```
When we test Minesweeper by simply playing it in various ways, especially trying out those that are likely to be buggy.
```

```
Assume features x, y and z perform the same operation under different contexts. If feature X fails for a particular input, retest features Y and Z with that input, since all three perform the same operation.
```

> [!fail] Disadvantage of Exploratory Testing
> - the success of exploratory testing depends on the **tester's prior experience** and **intuition** $\implies$ if done by experience testers using a clear strategy, then it can detect problems within a relatively short time.
> - not possible to ensure all important test cases are sufficiently tested.
#### Preferred approach
A mix of scripted and exploratory testing approach is ideal.
- both have its pros and cons, so having both will bring out the pros in each of them.

## 8.5 Testing Concepts (Intermediate)
### Dependency Injection
> [!note] Dependency Injection
> **Dependency Injection** is the process of injecting objects to replace current dependencies with different ones.
> - injection of stubs to isolate the SUT from its dependencies for a successful test in isolation.

Dependency injection is often done using **polymorphism** (i.e. using the `extends` keyword).
- are likely to have more classes as a result of implementing dependency injection.
- can be done using ***inheritance and/or interfaces*** (need a way to ensure that we have a way to inject something that is accepted by the SUT)

Stubs allow us to isolate our test from any side effects from the dependencies.
- dependencies/stubs that replace them can be passed in as arguments to the SUT.
#### Examples
**Example 1:** Injecting `BarStub` in place of `Bar`, so that the `Foo` object can be tested in isolation.

![dependency-injection-example|400](../assets/dependency-injection-example.png)


**Example 2:** Injecting `StorageStub` and `HistoryStub`, so that `MSLogic` can be tested in isolation.
- Drivers are used to test components that don't have a GUI.
- Drivers are also required if tests are automated.

	![stubs-diagram-white-background|400](../assets/stubs-diagram-white-background.jpg)

#### Another Example
Want to unit test `Payroll#totalSalary()`, which depends on `SalaryManager` object to perform `SalaryManager#getSalaryForEmployee()`.
```java
class Payroll {
    private SalaryManager manager = new SalaryManager();
    private String[] employees;

    void setEmployees(String[] employees) {
        this.employees = employees;
    }

    void setSalaryManager(SalaryManager sm) {
        this.manager = sm;
    }

    double totalSalary() {
        double total = 0;
        for (int i = 0; i < employees.length; i++) {
            total += manager.getSalaryForEmployee(employees[i]);
        }
        return total;
    }
}


class SalaryManager {
    double getSalaryForEmployee(String empID) {
        // code to access employee’s salary history
        // code to calculate total salary paid and return it
    }
}
```

Instead, we use `setSalaryManager(SalaryManager)` to inject a "fake" `SalaryManager` object.
```java
class PayrollTest {
    public static void main(String[] args) {
        // test setup
        Payroll p = new Payroll();
        // dependency injection
        p.setSalaryManager(new SalaryManagerStub());
        // test case 1
        p.setEmployees(new String[]{"E001", "E002"});
        assertEquals(2500.0, p.totalSalary());
        // test case 2
        p.setEmployees(new String[]{"E001"});
        assertEquals(1000.0, p.totalSalary());
        // more tests ...
    }
}


class SalaryManagerStub extends SalaryManager {
    /** Returns hard coded values used for testing */
    double getSalaryForEmployee(String empID) {
        if (empID.equals("E001")) {
            return 1000.0;
        } else if (empID.equals("E002")) {
            return 1500.0;
        } else {
            throw new Error("unknown id");
        }
    }
}
```

> [!success] Advantage of Dependency Injection
> - Dependency Injection allows us to isolate SUT from its dependencies.

### Testability
> [!note] Testability
> **Testability** is the indication of how easy it is to test an SUT. It depends a lot on the design and implementation of the SUT.
> - should aim to increase the testability of software $\implies \: \uparrow$ testability $=$ easier to achieve better quality software.
#### Example
Method `getGreeting()` returns `"Good morning"` before noon and `"Good afternoon"` otherwise.
- **Less testable:** read current time from system clock. Requires waiting for the right time or tampering with the clock to test both cases.
- **More testable:** read the hour as a parameter, `getGreeting(int hour)` $\implies$ we can simply check at any time of the day that:
	- `getGreeting(9)` returns `"Good morning"` 
	- `getGreeting(12)` returns `"Good afternoon"` 
	- `getGreeting(15)` returns `"Good afternoon"` 

### Test Coverage
> [!note] Test Coverage
> **Test Coverage** is the metric to measure the extent to which testing exercises the code (i.e. how much of the code is covered by tests).

Indirectly helps us answer: how good are one's tests?

*Coverage criteria includes:*
- Function/method coverage
- Statement coverage ⚠️
- Decision/branch coverage
- Condition coverage
- Path coverage ⚠️
- Entry/exit coverage
#### 1. Function/method coverage
Based on the functions executed in the system (i.e. testing 90 of 100 executed functions).
#### 2. Statement coverage
Based on the **number of lines of code** that have been executed (i.e. testing 23k out of 25k executed LoC).
- ideally, we can achieve 100% statement coverage.
- based on the state of the program, can be a subset of the full path.
#### 3. Decision/branch coverage
Based on the decision points exercised (i.e. `if` statement evaluated to both `true` and `false` in separate test cases $\implies$ conditional is considered to be covered).
- did the overall conditional go both ways?
#### 4. Condition coverage
Each boolean sub-expression of a decision point is evaluated to both `true` and `false` _**at least once**_.
- checking each individual part of the decision.
>##### Example case
>`if (x > 2 && x < 44)`
>- one decision point, with two boolean sub-expressions
>
><u>To fulfil <b>Decision or branch:</b></u>
>- `(x > 2 && x < 44) == true` (i.e. set `x` to be 4)
>- `(x > 2 && x < 44) == false` (i.e. set `x` to 100)
>
><u>To fulfil <b>100% condition coverage:</b></u>
>- required to check **short-circuiting**: `(x > 2) == true` and `(x < 44) == true` (i.e. set `x` to 30)
>- `(x < 44) == false` (i.e. set `x` to 100)
>- `(x > 2) == false` (i.e. set `x` to 0)
>
>##### Example case 2
>`if (age >= 18 && hasID)`. Test achieves decision/branch coverage but **not** condition coverage.
>
>
> | Test          | `age >= 18` | `hasID`       | `if` result |
> | ------------- | ----------- | ------------- | ----------- |
> | Adult with ID | True        | True          | True        |
> | Minor with ID | False       | Not evaluated | False       |

#### 5. Path coverage
Coverage in terms of possible paths through a **particular portion** of executed code.
- looks at the sequences of decisions together as a whole $\implies$ how many of the unique paths in the system have been executed by the system.
	- not the same as the number of statements.

- 100% path coverage means all possible paths have been executed.
- commonly use a **Control Flow Graph** to analyse path coverage $\implies$ code execution that is modelled as a directed graph.

Path coverage requires **at least as many** test cases as statement coverage.
##### Example
```java
void findRate(int input) {
    if (input == 0) {
        return 0;
    }
    cap = 100/input;
    if (cap < 0) {
        return -1;
    } else {
        return cap;
    }
}
```
Three possible execution paths (so need 3 test cases to ensure 100% path coverage).
1. $\text{Enter} \to 2 \to 3 \to \text{Exit}$
2. $\text{Enter} \to 2 \to 5 \to 6 \to 7 \to \text{Exit}$
3. $\text{Enter} \to 2 \to 5 \to 6 \to 9 \to \text{Exit}$

> [!fail] Disadvantages for path coverage
> - **Loops:** Achieving 100% path coverage for a method with a loop can be extremely difficult (path depends on # of iterations).
> - **Missing Behaviour:** Path coverage measures paths that exist in the code. It cannot reveal a required path that was never implemented. This limitation applies to other code coverage measures too.

> [!tip] Path Coverage and Test Intensity
> 100% path coverage means every execution path **through the implemented code** has been tested $\implies$ this is also known as **exhaustive testing**.
> - very hard to achieve for non-trivial SUTs (loops multiply the number of paths).
> - exhaustive testing is still not proof of correctness: it shows the presence of bugs, not their absence.
> - it also cannot reveal a **required path that was never implemented** (see above), so 100% path coverage *does **not** mean the SUT is guaranteed to be "bug free"* $\implies$ requires formal verification to guarantee lack of bugs.
#### 6. Entry/exit coverage
Based on the possible calls to and exits from operations within the SUT.
- **entry points** are places from which the callee method is called by the rest of the code (i.e. points where control is handed to method in question)
- **exit points** are places where control is returned to the caller by the callee (i.e. return statements, throwing of exceptions)
### Coverage Analysis
Measuring of coverage can be done using coverage analysis tools, which are usually built into IDEs/available as plugins or extensions.
- indicates which lines are covered, partially covered or not covered.
- measurement of coverage requires information from running the tests.

*Build Automation and CI tools* can be configured to **measure and report** coverage.
- in some cases, they can prevent the reduction of coverage (for PRs).
- AB4 has automated GUI tests, unlike AB3.

Coverage analysis can help to **improve the quality of testing/test cases** (i.e. adding more tests to cover a specific coverage criteria).

> [!quote] Code Coverage Analysis in Intellij
> Able to select "Run all tests with coverage".
> - can show breakdown of tests by package.
>   
> Able to export coverage reports.
> - colours to indicate lines that have good or poor test coverage.

$$
\begin{align}
\\\\\\
\end{align}
$$
### Test-Driven Development
> [!note] Test-Driven Development
> **Test-Driven Development** advocates writing tests before writing the SUT, while evolving functionalities and tests in small increments.
> - first define the precise behaviour of the SUT using test code, then update the SUT to match the specified behaviour.

> [!success] Advantages of TDD
> - good way to **reduce defects** by guaranteeing that the code written is testable.
> - testing won't be neglected due to time pressure, having been done first.
> - forces devs to think about exactly how components should behave, before implementing them
> - avoids wasting programmer effort (code does exactly when it's meant to do).
> - forces programmer to automate all tests.

> [!question] Debatable arguments against TDD
> - test might be viewed as "executable specifications", leading to neglect of other forms of documentation
> - promotes "trail and error" programming instead of making programmers think through algorithms (pass all test case $=$ good enough?)
> - gives a false sense of security as some edge cases may not be tested
> - not intuitive and some programmers may not like adopting it.

#### Steps for TDD*
TDD does not imply writing all test cases first before writing functional code.
1. Decide what behaviour to implement.
2. Write or modify a test case to test that behaviour specified.
3. Run test case and watch them fail.
4. Implement the behaviour in the SUT.
5. Run the test cases again.
6. Keep modifying the code and re-running the test cases until they all pass.
7. Refactor code to improve quality.
8. Repeat the cycle for each small unit of behaviour that needs to be implemented.
#### Rules of Test-driven Development
1. not allowed to writing any production code unless it is to make a failing unit test case pass.
2. not allowed to write any more of a unit test than is sufficient to fail.
	- stop once it fails for the expected reason.

3. not allowed to write any more production code that is sufficient to pass one failing unit test.