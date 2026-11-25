# Coding Standard
## Naming 

> [!warning] Basic Rules for Naming
> 1. **Package names** should all be in lowercase.
> 	- root name of the package should be group or project name
> <br>
> 2. **Class and enums** must be nouns written in `PascalCase`.
> 	```java
> 	Person, Circle, ComputableShape
> 	```
> <br>
> 3. **Variable names** must be written in `camelCase`.
> 	```java
> 	age, fullName, colourOfHair
> 	```
> <br>
> 4. **Constant names** must be all uppercase and using underscores to separate words (i.e. use of `SCREAMING_SNAKE_CASE` / `UPPER_SNAKE_CASE`)
> 	- constants are `static final` fields whose contents are **immutable** and whose methods have **no side effects**
> 		- modifying external state
> 		- allowing for program input or output (practice is to collect and display outputs with the `toString()` method instead).
> 		- throwing exceptions
> 
> 	- *example of constant types:* primitives, `String`s, immutable value classes and values set to `null` (and to not be modified).
> 
> 	- variables names must not change.
> <br>
> 1. **Method names** must be verbs in `camelCase`.
> 	- regular methods
> 	```java
> 	getName(), computeTotalWidth()
> 	```
> 	- for test cases, underscores also *may be used* using the following three-part format: `<featureUnderTest>_<testScenario>_<expectedBehavior>()`
> 	```java
> 	sortList_emptyList_exceptionThrown(), getMember_memberNotFound_nullReturned()
> 	```
> <br>
> 2. **Names** should all be written in English (given the international nature of the audience).
> <br>
> 3. Boolean variables and methods with `boolean` return values **should sound like booleans**.
> 	- use verbs to make then sound like a boolean.
> 	```java
> 	// variables
> 	isSet, isVisible, isFinished, isFound, isOpen, hasData, wasOpen
> 	
> 	// methods
> 	boolean hasLicense();
> 	boolean canEvaluate();
> 	boolean shouldAbort = false;
> 	```
> <br>
> 1. **Plural form** should be used on names representing a collection of objects
> 	```java
> 	Collection<Point> points;
> 	int[] values;
> 	```
> <br>
> 2. Iterator variables can be named `i` for outer loop iterator, as well as `j` and `k` for inner loop variables where required.

$$
\begin{align}
\\\\\\
\end{align}
$$
> [!error] Intermediate Rules for Naming
> 1. Abbreviations and acronyms should not be uppercase as part if a name.
>  ![style-guide-acronyms|500](../assets/style-guide-acronyms.png)
>  <br>
> 2. Variable names with a large scope should have long names, while variable with a small scope can have short names.
> 	- scratch variables (i.e. loop counter) used for temporary storage or indices should be kept short
> 	- integers: `i,j,k,l,m,n` ; characters: `c,d` 
> <br>
> 3. **Associated constants** should have a **common prefix** to indicate they are of the same kind.
> 	```java
> 	static final int COLOR_RED   = 1;
> 	static final int COLOR_GREEN = 2;
> 	static final int COLOR_BLUE  = 3;
> 	```

## Layout

> [!warning] Basic Rules for Layout
> 1. Basic indentation should be **four spaces** and <u>not a single tab</u>.
> <br>
> 2. Line length should be no longer than 120 characters (hard limit). Ideally, should keep it to shorter than 110 characters (soft limit).
> 	- use appropriate line wrapping where necessary (i.e. `+` concat operator). 
> 	- indentation for wrapped lines should be 8 spaces.
> <br>
> 3. Use the K&R (or Egyptian) style of brackets, i.e. don't move first curly down.
> ![style-guide-K&R-style|500](../assets/style-guide-K&R-style.png)
> <br>
> 4. Method definitions should follow the form as follows:
> 	```java
> 	public void someMethod() throws SomeException {
> 	   ...
> 	}
> 	```
> <br>
> 5. `if`/`else` statements should also follow K&R style brackets.
> ![style-guide-if-conditionals|500](../assets/style-guide-if-conditionals.png)
> <br>
> 6. `for` statement should have the following form:
> 	```java
> 	for (init; condition; update) {
> 		// statements;
> 	}
> 	```
> <br>
> 7. `while` and so while statements should have the following form;
> 	```java
> 	while (condition) {
> 		// statements;
> 	}
> 	
> 	do {
> 		// statements;
> 	} while (condition);
> 	```
> <br>
> 1. `switch` statement should have the following form:
> 	```java
> 	int size = switch (condition) {
> 	case ABC:
> 		// statements;
> 		// fallthrough;
> 	case DEF:
> 	       statements;
> 	       break;
> 	  case XYZ:
> 	       statements;
> 	       break;
> 	  default:
> 	       statements;
> 	       break;
> 	}
> 	```
> <br>
> 2. `try`-`catch` statements should have the following form:
> ![style-guide-try-catch](../assets/style-guide-try-catch.png)

> [!error] Intermediate Rules for Layout
> 1. Place line breaks to **improve readability** and don't always accept to auto-formatting suggested by IDEs.
> 	- line breaks after a comma
> 	- line breaks before an operator (i.e. a method, `.getName()`).
> 	- a method or constructor name should be *attached to the open parenthesis*.
> 	![style-guide-constructor-paren](../assets/style-guide-constructor-paren.png)
> 	- prefer **higher-level breaks** to lower-level breaks
> 	![style-guide-line-break-level](../assets/style-guide-line-break-level.png)
> <br>
> 2. Whitespace are prefered within statements.
> <br>
> 3. Logical units within a block should be separated by one line to improve readability

$$
\begin{align}
\\\\\\\\
\end{align}
$$
## Statements
> [!warning] Basic Rules for Statements
> 1. Every class should be part of some package.
> <br>
> 2. Imported classes should always be listed explicitly and not with `*` wildcard.
> <br>
> 3. Array specifiers must be attached to the type and not the variable.
> 	```java
> 	int a[] = 20  // ❌
> 	int[] a = 20  // ✅
> 	```
> <br> 
> 4. Loop body should be wrapped in curly brackets regardless of how many lines there are in the body.
> 	- avoid subtle bugs associated with omitting braces.
> <br>
> 5. Conditional should be placed on a separate line compared to the statement(s) following it.
> <br>
> 6. Single conditional statements should be wrapped in curly brackets.

> [!error] Intermediate Rules for Statements
> 1. Ordering of import statements must be consistent (i.e. put related imports together) to enhance readability when there are many imports.
> <br>
> 2. Variables should be initialized and declared and they should be declared within the smallest scope possible.
> 	- ensure variable validity at any time.
> <br>
> 3. Class attributes should **never be `public`** unless the class is a data class with no behaviour.
> 	- does not apply to `static` constants
> 	- ensures encapsulation and information hiding is maintained

## Comments

> [!warning] Basic Rules for comments
> 1. All comments should be written in **American English**, avoid local slang.
> <br>
> 2. JavaDoc comments should have the following:
> 	- opening `/**` on a separate line
> 	- first sentence as a short summary of the method $\implies$ automatically placed in the method summary table (and index).
> 	- Should start with ***simple present tense*** (i.e. `Returns...`, `Sends...`, `Adds...`).
> 	- subsequent `*` in docstring is **aligned** with the first one and a space should be present after each `*`
> 	- **empty line** between description/summary and paramater section.
> 	- punctuation after parameter description.
> 	- no blank lines between documentation block and the method or class
> 	- `@return` can be omitted if there is no return value or the return value is obvious from the rest of the comment.
> 	- `@param`s can be omitted if all parameters have self-explanatory names or are explained in the coment.
> 	- can use the `@inheritDoc` tag to reuse header comments from parent, but with further modifications.
> 	- Javadoc of class members can be specified on a single line
> <br>
> 3. Comments should be **indented** *relative to their positions in code*.
> 	- trailing comments are allowed as well.

$$
\begin{align}
\\\\\\
\end{align}
$$
> [!error] Intermediate Rules for Comments
> 1. Write **descriptive comments** for all public classes / methods.
> 	- comments can be **omitted** when writing ***accessors*** (i.e. getters and setters), when ***overriding methods*** (*provided no modification to parent method*, else use `@inheritDoc`) or in test class and methods (i.e. JUnit TCs).

# Git Standard
## Commit Message Subject

> [!warning] Basic Rules for Commit Message Subject
> 1. Every commit must have a **well-written** commit message subject, which should be limited to 50 characters (hard limit of 72 characters).
> <br>
> 2. Use the *imperative mood* in the subject line, with no past or present continuous tenses.
>    
>    ![subject-imperative-mood|230](../assets/subject-imperative-mood.png)
> <br>
> 3. **Capitalize** the first letter (of the first word) of the subject line.
> <br>
> 4. Do not end the commit subject with a period.
> <br>
> 5. Add **descriptive modifiers** in front, where applicable, like `<scope>:` or `<category>:`.
> 	- `Person class: Remove static imports`  
> 	- `Main.java: Remove blank lines`  
> 	- `bug fix: Add space after name`  
> 	- `chore: Update release date`

## Commit Message Body

> [!warning] Basic Rules for commit message body
> 1. Commits which are non-trivial should have a commit to provide details about the commit.
> 	- separate subject line with body using a new blank line as a delimiter
> 	- wrap the body at 72 characters
> 	- use blank lines to separate paragraphs
>   <br>
>   2.  Use **bullet points** in the commit body if required instead on relying on paragraphs of text to increase readability.
>      
> ```
> Find command: make matching case-insensitive
> 
> Find command is case-sensitive.
> 
> A case-insensitive find is more user-friendly because users cannot be
> expected to remember the exact case of the keywords.
> 
> Let's,
> * update the search algorithm to use case-insensitive matching
> * add a script to migrate stress tests to the new format
> ```

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!error] Intermediate Rules for commit message body
> 1. Use the body to explain the **what** and the **why** of the commit (i.e. design choices) to be detailed enough so that reader knows what is changed and if the change was a good thing, but **not** *how* the change was implemented.
>    - if description is getting too long $\implies$ sign that need to split into more granular commit.
>    - minimize repeating info in code comments/JavaDocs 

> [!summary] Structure of a commit
> Avoid terms like "currently", "originally" when describing the current situation or state.
> 
> ```
> {current situation} using present tense
> 
> {why current sit needs to change}
> 
> {what is being done, using imperative mood}
> 
> {why change is done that way}
> 
> {any other relevant info or links}
> ```
> 
> <u>Example</u>
> ```
> Person attributes classes: extract a parent class PersonAttribute
> 
> Person attribute classes (e.g. Name, Address, Age etc.) have some common
> behaviors (e.g. isValid()).
> 
> The common behaviors across person attribute classes cause code duplication.
> 
> Extracting the common behavior into a super class allows us to use
> polymorphism when dealing with person attributes. For example, validity
> checking can be done for all attributes of a person in one loop.
> 
> Let's pull up behaviors common to all person attribute classes into a new
> parent class named PersonAttribute.
> 
> Using inheritance is preferable over composition in this situation
> because the common behaviors are not composable.
> 
> Refer to this S/O discussion on dealing with attributes
> http://stackoverflow.com/some/question
> 
> ```
## Branch Names
1. Use a **meaningful name** consisting of relevant keywords, in the kebab-case format.
	- branch names can contain ***lowercase letters***, numbers, forward slashes, dashes, underscores and dots.
	- i.e. `refactor-ui-tests`

2. For branches related to an issue, we can use the format:
	```java
	<issueNumber>-title-words
	```

3. In general, we can also **prefix** branch names and denote the name using a forward slash.
	- `feature/login-form` — for **new features** (`origin/feature/login-form` could be the matching remote-tracking branch)
	- `bugfix/profile-photo` — for **fixing bugs**
	- `hotfix/payment-crash` — for **urgent production fixes**
	- `release/2.0` — for preparing a **release**
	- `experiment/ai-chatbot` — for “just trying stuff”