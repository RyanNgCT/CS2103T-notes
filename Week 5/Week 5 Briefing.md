### Questions 1 to 4
Some are better abstractions (such that we can infer functionality even if the JavaDoc is there).
- `delimiter`, or return a List of Strings $\implies$ need to dig deeper
- might not matter if there are 500 lines of code (LoC), but make a big difference if there are 50,000 LoC

> [!warning] Takeaway
> Picking the right abstraction for the problem at hand is key.

AI repeats existing patterns (i.e. uses our coding style)
- a messy coding style results in more messy code.

> [!warning] Takeaway
> Important to tidy up code sooner than later.

When defining methods, we are sort of defining a new vocabulary for users.

### SLAP
Try to use the Single Level of Abstraction, with the highest level possible.
- breaking it down into blocks and naming each with a method, need not necessarily be SLAP.
- instead try to extract the right vocabulary to explain the high-level logic.
- ideal SLAP may not be able to achieve all the time.

> [!warning] Takeaway
> SLAP is not always block-by-block code.

Need to design code for communicating with humans, machines (computers) and AI.

#### Determining Level of Abstraction
Code blocks with lines separating them.
- comments can be wrong, but assuming they are correct, then it is readable.

#### Example
In-lining a library function like `System.out.println()` is unlikely to be helpful at all.
- i.e. putting the implementation details inline

> [!warning] Takeaway
> If a method is well-abstracted, then we usually don't need to bother about the implementation details.

If we want to show the intention of the `println()` statement, then it makes sense to extract it out.
![println-levels-of-abstraction|230](../assets/println-levels-of-abstraction.png)

### Code Quality
Quality is not a destination
- don't know when the stop? $\implies$ is it the best it can be under some circumstances?
- consider the benefits
	- effort required
	- intended code usage
	- who will change the code and how often?
	- cost of regressions?