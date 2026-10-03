## Issues
1. **What** $\textemdash$ Tasks posted as issues on the issue tracker
2. **Who** $\textemdash$ Issues are given assignees.
3. **When** $\textemdash$ Issues are assigned a milestone, which has a deadline.
4. **How** $\textemdash$  PRs for tasks in progress, Merged PRs indicating task completion.
5. **Where** $\textemdash$ 
	- GitHub milestone used to track iterations.
	- GitHub releases used to represent iteration deliverables.
	- progress of interaction estimated from # closed and open issues.

### Guidelines for tracking tasks as issues
1. Define project requirements as issues.
	- breaking features down as much as possible to smaller tasks.
	- typical tasks should be **small enough** for a person to do in a **few hours**.
<br>
2. Ensure issue details are "good enough".
	- write a descriptive title for issues
	- assigned the `type.*` and `priority.*` *labels*, if applicable.
	- *omit redundant details* (i.e. detailed task descriptions, not repeating title in description, can omit labels where appropriate).
<br>
3. No need to track things that are taken for granted (i.e. pushing code to the repo)
<br>
4. Ensure that issues are compliant with the breadth-first iterative approach.
	- code merge to master should take the product from one working version to another slightly better working version.
	- don't add all data classes at once (this is using depth-first approach).

> [!tip] Use issues to track user stories
> Use **user stories** to track user requirements. You may record each user story as an issue in the GitHub issue tracker.
>
> 1. A user story can be split between the issue title and description.
>
> 	| Field | Example |
> 	| --- | --- |
> 	| Title | `As a user, I can add a deadline` |
> 	| Description | `... so that I can keep track of my deadlines.` |
> 
> 2. Alternatively, a user story can also be entirely in the Issue Description.
> 
> 	| Field | Example |
> 	| --- | --- |
> 	| Title | `Add deadline` |
> 	| Description | `As a user, I can add a deadline so that I can keep track of my deadlines.` |
> 	
> Can choose to apply `type.Story`/`type.Epic` label.
### Assigning Issues
Assign issues to a member who will complete the task.
- discouraged to assign multiple members to the same task as it makes allocation and accountability harder to track.
- shared tasks can be split into separate issues. (i.e. `Update teams page with XXX's info`)