## 8.4 Testing Types
### Integration Testing
Assumes that system is *divided into components* are and have **passed their own unit tests**.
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
Not about repeating unit tests with actual dependencies (i.e. replacing stubs with actual ones), but about the **additional test cases** focusing on the *component's interactions*.

**Pure unit and integration testing**
Use of stubs.
- test case for integration has interactions for success and failure (don't care of the "why" of the failure)
```
Sample Test
1. Unit test both `Engine` and `Wheel`.
2. Unit test `Car` in isolation of `Engine` and `Wheel` (using stubs for both the dependencies).
3. Do an integration test for `Car` by using it with `Engine` and `Wheel` classes.
```

**Hybrid Approach**
Use a hybrid of unit and integration tests *at the same time* to minimize the need for stubs.
- ⚠️car is no longer tested in isolation of its dependencies.
- typically has more scenarios (more than just one success and one failure scenario)
```
Sample Test
1. Unit test both `Engine` and `Wheel`.
2. Do an integration test for `Car` by using it with `Engine` and `Wheel` classes to ensure that `Car` integrates properly.
   i. Include unit tests for `Car`
   ii. Include integration tests for `Car`, `Wheel` and `Engine`
```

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
| Done on the development environment or a *test bed*             | Done on the deployment site or on a close simulation of the *deployment site/environment*          |
| Both negative* and positive test cases                          | More focus on positive test cases                                                                  |
| POV of the QA                                                   | POV of the user                                                                                    |
| *The system shall allow sorting by the sender's email address.* | *I want to find an email from a given sender quickly.*                                             |
- *Negative test cases* are cases where the SUT is not expected to work normally (i.e. provided incorrect inputs).

#### System vs Requirement specification
Requirements and System specifications need not be the same, but they can be contained within a single document.
- system specification can be written either targeting users or engineers.

| System specification                                                                                                                                | Requirements specification                                                                              |
| --------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- |
| can also include details on how it will fail gracefully when pushed beyond limits, how to recover, etc. (i.e. more extensive than requirements)     | limited to how the system behaves in normal working conditions                                          |
| written in terms of how the system solves those problems (e.g., explain the email search feature)                                                   | written in terms of problems that need to be solved (e.g., provide a method to locate an email quickly) |
| could contain additional APIs not available for end-users (for the use of developers/testers)                                                       | specifies the interface available for intended end-users                                                |
| from the product designers who translate requirements into specification to satisfy user needs.<br><br>engineers will implement this specification. | from the business analysts who find out needs from end-users (similar to `user stories`).               |