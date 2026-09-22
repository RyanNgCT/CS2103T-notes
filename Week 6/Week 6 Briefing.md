## Quiz

#### Question 5
Don't bother about intricate things (i.e. exceptions, try blocks, lambdas and recursions) and since this is not the purpose of sequence diagrams.
- instead, use a UML note as a fallback when notations are not enough.
- can also use code or pseudo code to illustrate our point.

> [!warning] Takeaway
> UML is not meant to be "code in diagram form", but rather for:
> - capturing only **one** of the many **aspects** of the code (as sequence diagrams don't indicate subclasses, abstract methods etc.)
> - capturing only things that are relevant to the purpose of the diagram (we should already know what the diagram is trying to help us explain) $\textemdash$ they usually come with some text as well.
> - should be simple, and thus we should not have very complex diagrams

## Content
### Leveraging Agentic Models
> [!fail] Disadvantages
> There are ways to make design look less "generically AI generated" (i.e. AI slop) by performing some content clean-up.
> - if clean up is not done, then it will do it the same way (i.e. AI is good at replicating things)
> - AI has a tendency to add things that we do not wish to have.
> 
> Apps will look more half baked.
> - requires more work to be more polished and hit production quality
> - low value as it was created with a few prompts (looks good but may not actually be functionally very good)
> - last mile will task very much more effort.

> [!success] Advantage
> However, it can be used as a Proof of Concept or a prototype before working on something more concrete and polished.
> - can use to showcase one's *product idea* (i.e. creativity) and how the application solves problems for people.

We as the developer can ask AI about new elements (i.e. cards)
- value addition comes in the form of new elements or algorithms etc.
#### Experience
- Comes with peer PR reviews, smoke tests and helping others in the forums etc.
	- adds to the experience in addition to creating a single app for the iP

- experience sort of gives some form of preparation.
#### Question 6: Logging, Assertions and Exceptions
- monitor logs like a CCTV
- use logs to do post-mortem (investigate when something bad happens)
- assertions crash the program loudly, like smoke alarms
- exceptions enable us to recover the program, like safety nets

#### Question 7: Requirements vs NFRs
A requirement can "sit on the boundary" of a functional and non-functional requirement.

> [!warning] Takeaway
> Why we bother: it is easy to miss NFRs and they can be critical to the success of the project
