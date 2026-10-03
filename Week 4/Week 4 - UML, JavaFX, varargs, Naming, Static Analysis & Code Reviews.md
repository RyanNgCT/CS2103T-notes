## tP Admin
- create project for a smaller group of users (able to create a target user profile or a persona)
## 4.1 Design Models
> [!note] Model
> A **model** is a representation of something else.
> - i.e. a class diagram is a model representing software design (with the UML modelling notation).
>   
> **Models** provide a simpler view of a complex entity as it only captures a selected aspect.
> - omission of certain aspects implies that models are abstractions
> - i.e. class diagram captures software design structure without the behaviours
>   
> Hence multiple models of the same entity may be needed to capture it fully
> - additional diagrams are needed to capture various aspects of software aside from one or many class diagrams
### Usefulness of Models
##### (a) Analysing complex entities
We can *analyse complex entities* such as the **problem domain** (operational environment) that the software is expected to operate in.
- models of the problem domain can be constructed to aid understanding of the problem to be solved.
- models are created to figure out how the solution is to be built (i.e. an *architecture diagram*).

>[!tip] Architecture Diagram
>An **architecture diagram** depicts the high-level design of a software.
>
>![highlevelArchitecture|470](../assets/highlevelArchitecture.png)
##### (b) Information Communication
Models are used as a visual aid to communicate or relay information among stakeholders, typically used in discussions and documentation.
- architecture diagrams for explaining the high-level design of the software to developers.
- business analysis can utilize use case diagrams to explain the functionality of the system to customers.
- class diagrams (reversed engineered from code) used by new developers to explain the design of components

#### (c) Blueprints
Models can be used as instructions for building software.
- senior dev draws class diagram to propose OOP design for software and passes it to junior dev for implementation
- software tool allows users to draw UML diagram and generates the necessary code based on the model.

> [!note] Model-Driven Development (MDD)
> **Model-driven development (MDD)** is an approach to SWE that strives to exploit models as blueprints (i.e. option c). 
> 
> MDD uses models as the primary engineering artifacts when developing software. The system is first created in models, then converted to code using code-generation techniques.
> 
> MDD requires the use of a very expressive modelling notation, which is often *specific to a given problem domain* and necessitates sophisticated tools to generate code and maintain links between models and code.

### UML Models
> [!note] Unified Modeling Language (UML)
> **Unified Modeling Language (UML)** is a graphical notation to describe various aspects of a software system.
> - brainchild of Rumbaugh, Booch and Jacobson (a.k.a. the Three Amigos).
> 
> <br>
>UML is currently the most commonly used modeling notation in the software industry.

**UML Subtypes**
![UML-subtypes|550](../assets/UML-subtypes.png)


## 4.2 Basics of Class and Object Diagrams
- Useful to model how relevant objects interact with each inside software.


Format of class diagram:
- `ClassName` (compulsory)
- properties (optional)
- methods (optional)

`+` is used for public, `-` for private and underline represents `static` methods / attributes.

`:` + underline $\implies$ object

Square brackets indicate a collection of objects (i.e. array, list etc.)
- Association: an attribute of another class stored in the other **OR** a line between two classes (show either a line or an attribute, but not both)
	- line is preferred because it more visual


Association labels $\textemdash$ to describe the association


Get AI to detect stuff that linters do not detect.

