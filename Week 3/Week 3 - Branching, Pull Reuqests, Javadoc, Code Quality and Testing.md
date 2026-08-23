## Branching
### T6L1: Creating Branches
**Motivation:** require some way to maintain multiple parallel timelines in the same repository.

**Branches** allow us to create *multiple parallel changes* in a single repository without one of the changes affecting the others.
- leverage the Directed Acyclic Graph property of Git revision graphs to implement and maintain parallel timelines.
	- Git can maintain two timelines that ***diverge*** from the *main timeline* at commit `c`, allowing us to switch, compare and choose which timeline to keep.
	![branch-timelines-diverge|130](../assets/branch-timelines-diverge.png)

- branches allow us to manage diverged timelines in practical ways as branch name ***points to the latest commit*** in the timeline.
	- i.e. experimenting with *multiple alternative fixes* for a given bug in parallel.

> [!note] Branch; branch tip
> A branch is a named timeline of commits, implemented as a reference (or `ref`) that points to the latest commit in that timeline.
> - i.e. `fix1`, `fix2` and `main` below.
> 
> The latest commit that a **branch ref** points to is the **tip** of the branch.
> - i.e. `c` is the tip of `main`, `f1` is the tip of `fix1` and `e2` is the tip of `fix2`
> 
> ![branch-ref-example|130](../assets/branch-ref-example.png)

> [!example] Properties of branches
> 1. All commits **reachable from the branch ref** are considered to be **part of the branch**.
> 	- reachability depends on each commits parent link (i.e. `c`, `b`, and `a` are on `main` and `f1`, `e1`, `d1`, `c`, `b`, and `a` are on `fix1`
> 	  ![parts-of-branch|350](../assets/parts-of-branch.png)
> <br>
> 2. *Start of a branch*: A branch technically does not have a start point since it can start from any of its commits (since all commits are reachable by a branch ref). However, we often call the **point that a branch diverges from another** to be the **start point**.
> 	   - $\therefore$ `c` is called the start of branches `fix1` and `fix2`
> <br>
> 3. `HEAD` is a **special ref** that points to the *branch ref of the current branch* (or active branch).
> 	- i.e. can point to the ref `main` which points to the latest commit on `main`.
> 	- Git automatically updates the working directory to match the branch tip $\implies$ changes made only in other diverge branches don't affect it (isolation property of branches)
> 	- ⚠️ important to be mindful that when switching branches, uncommitted changes could be ***carried across, conflict with other changes or block the switch***.

When switching branches, Git updates the staging area and working directory to match the target branch where necessary. 
- Non-conflicting uncommitted changes may be preserved.
- Conflicting changes cause the switch to fail unless handled.

![branches-changes-in-working-dir|450](../assets/branches-changes-in-working-dir.png)

#### Behaviour of branches
| Step                            | Diagram                                      | Description                                                                                                                                                                                                                                                                                           |
| ------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **1. Repo Initialization**      | ![T6L1-Step1\|400](../assets/T6L1-Step1.png) | Git has a `HEAD` ref pointing to a branch ref, which is:<br>- `master`: Git's default name for initial branch<br>- `main`: Git's other more popular default branch name (default for GitMastery)<br><br>We have a branch with **no commits on it**.                                                   |
| **2. Create first commit**      | ![T6L1-Step2\|400](../assets/T6L1-Step2.png) | `main` branch ref points to the commit `a`, making it the tip of main<br><br>`HEAD` points to `main` which points to `a` as a result.                                                                                                                                                                 |
| **3. Add new commit**           | ![T6L1-Step3\|500](../assets/T6L1-Step3.png) | 1. new commit `b` uses the commit that `HEAD` points to as its parent (i.e. commit `a`).<br><br><br>2. branch ref that `HEAD` points to moves to the new commit (i.e. `b`)<br>- `main` branch ref moves to `b`<br>- `HEAD` continues to point to `main`, and so `main` is still the **active branch** |
| **4. Add new branch**           | ![T6L1-Step4\|400](../assets/T6L1-Step4.png) | Git **adds a branch ref** pointing to a commit (default to tip of current branch, unless specified otherwise).<br>- adds `fix1` branch ref<br>- `fix1` points to the same commit as `main` (i.e. commit `c`)                                                                                          |
| **5. Switched to new branch**   | ![T6L1-Step5\|400](../assets/T6L1-Step5.png) | We need to make the new branch active by switching to it, so that `HEAD` points to the new branch ref (i.e. `fix1`).<br>- `fix1` is now active after the switch                                                                                                                                       |
| **6. New commit on new branch** | ![T6L1-Step6\|400](../assets/T6L1-Step6.png) | When we add new commit `d1` to `fix1` branch, the `fix1`ref is moved and along with it, since `HEAD` points to `fix1`, it moves along as well.<br><br>`main` branch ref remains as it was.                                                                                                            |
#### Adding and switching
**Option 1: `branch` $+$ `checkout`**
> Add a branch (*step 4*) using:
> ```bash
> git branch <new-branch-name>
> ```
> 
> Switch to the branch (*step 5*) using:
> ```bash
> git checkout <new-branch-name>
> ```

**Option 2: `checkout -b`**
> We can do the add a branch and switch to it in one combined step.
> - valid only if branch not yet exists
> ```bash
> git checkout -b <new-branch-name>
> ```

**Option 3: `branch` $+$ `switch`**
> Add a branch (*step 4*) using:
> ```bash
> git branch <new-branch-name>
> ```
> 
> Switch to the branch (*step 5*) using:
> ```bash
> git switch <new-branch-name>
> ```

**Option 4: `switch` create**
> We can do the add a branch and switch to it in one combined step.
> - valid only if branch not yet exists
> - can use `--create` as an alternative
> ```bash
> git switch -c <new-branch-name>
> ```

#### Listing branches
**Local branches only**
- the `*` in the output indicates the current branch.
```bash
git branch
```

**Remote tracking branches only**
```bash
git branch -r
```

**Local and remote tracking branches**
```bash
git branch -a
```

> [!warning] Remarks: creating branches
> - We can start branches from the current or earlier commits.
> - Before creating a branch, one should ensure that he is at the correct commit where **the branch should start from**.

#### Adding and switching from an older commit
To create and switch to a new branch with a given start point, we can run the command
```bash
git switch -c <new-branch-name> <start-point>
```

### T6L2: Merging Branches
> [!note] Merging
> **Merging** combines the changes from one branch into another to bring their diverged timelines back together.
> - branch merging into (current branch that one is on) is the **destination branch** (*a.k.a. receiving or target branch*)
> - branch which we are merging is the **source branch** (*a.k.a. incoming or merge branch*)
> - i.e. `main` is the *destination branch* and `fix1` is the *source branch*.
>   
>   ![merging-src-dest-branches|200](../assets/merging-src-dest-branches.png)
#### Steps for normal merge
1. Git compares how two branches have diverged since their **merge base**, i.e. *most recent common ancestor* commit.
	- commit `c` is the merge base in this case.

2. Git applies the **source branch's** changes **to the current (destination) branch**, which typically creates a *new commit* in the **current (destination) branch**. This merge commit records the combined changes made since the merge base. 
	- there are cases where a new commit is not created, i.e. a fast forward merge.

	![merge-commit-eg|200](../assets/merge-commit-eg.png)

> [!note] Parent
> A typical two-branch merge has two parent commits *(but can have $\gt 2$ in some cases)*.
> 
> The **first parent** is the parent commit on the **(current) destination branch.**
> - i.e. `d` on `main` is the first parent of merge commit `f`
> 
> The **second parent** is the parent commit on the **source branch.**
> - i.e. `e1` on `fix1` is the second parent of merge commit `f`

> [!warning] Remark: Merging is directional
> Merging `fix1` (src) into `main` (dest) is not the same as merging `main` (src) into `fix1` (dest)
> 
> | ![merge-fix1-main\|200](../assets/merge-fix1-main.png)  | ![merge-main-fix1\|225](../assets/merge-main-fix1.png)  |
> |---|---|
> | changes made on the `fix1` branch are available on `main`, but changes on `main` (i.e. commit `d`) are not available on `fix1` |  changes made on `main` are available on `fix1`, but changes made on `fix1` (i.e. `d1`, `e1`) are not available on main. |
> 

Merge command for merging a source onto a destination branch.
```bash
git switch <dest-branch-name>    # if already not on branch
git merge <src-branch-name>
```
##### Notation
Given the `HEAD` reference and two merged branches, 
- `HEAD^1` is the first parent on the destination branch
- `HEAD^2` is the second parent on the source branch

Based on the property described when merging `main` into `fix1`, after the merge commit is created, we can run the following command while `HEAD` points to the merge commit on the `fix1` branch:
```bash
git diff HEAD^1 HEAD^2
```
This compares the two branches' states immediately before the merge: `HEAD^1` is the previous `fix1` state, while `HEAD^2` is the previous `main` state.
#### Fast-forward merge
> [!note] Fast-forward merge
> A **fast-forward merge** occurs when we move the destination branch pointer forward to include the new commits in the source branch.
> - ⚠️ *criteria*: the destination branch has **not** diverged (i.e. no new commits on dest branch since the merge base commit).
> - Git fast-forwards the destination branch ref to the tip of the other branch (i.e. `main` is fast forward to `fix1` ref)
> 
> After the fast-forward merge, the revision graph looks as if ***changes were made directly on the destination branch*** (i.e. Git no longer records the diversion).
>   
> ![fast-fwd-merge](../assets/fast-fwd-merge.png)

> [!error] Disadvantage of fast-forward
>  Revision graph **does not show** when the source branch was merged into the destination (or current) branch as there was no merge commit made.
>  - makes revision history *harder* to understand.
##### Forcing Git to create commit
When we want to force git to create a commit even though fast-forwarding is possible, we can use the `--no-ff` switch.
```bash
git merge --no-ff <src-branch-name>
```
- `--no-ff`: no fast forward
- `--ff-only`: merge only if fast-forward is possible
- (default) `--ff`: prefer fast-forwarding, but default to a merge commit if its not possible (default behaviour).
#### Squash Merge
> [!note] Squash Merge
> A **Squash Merge** combines all changes from the source branch into a single commit on the destination branch, which is used to declutter history.
> - squash commits have a **single parent from the destination branch**, unlike merge commits with two parents from both source and destination branches.
> - the source branch is typically **deleted** after the squash merge so that its individual commits don't appear in the destination branch's history.
>   
> ![squash-merge|500](../assets/squash-merge.png)

**Squash merge command**
- use the `--squash` switch.
- the merge is to be done before the commit (i.e. creating the squash commit).
```bash
git merge --squash <source-branch>   # stages the combined changes
git commit -m "Add feature"          # creates the new squash commit
```
#### Types of merge
Behaviour of the three different types of merge
- regular merge (with merge commit)
- fast-forward merge (without any new commits)
- squash merge (with squash commit)

![types-of-merge|436](../assets/types-of-merge.png)

#### Undoing a merge
**Steps**
1. Switch to the *destination branch of the merge* (if not already on it)
```bash
git switch <dest-branch-name>
```

2. **Hard reset** the branch to its **pre-merge tip** to rewind to the pre-merge state.
```bash
git reset --hard <SHA>
```
#### Comparing branches
We can use Git to show how two lines of development differ, through the following notations:
- **double-dot notation:** `git diff branchA..branchB`
	- compares the latest snapshot / commits of the two branches 
	- i.e. `branchA` vs `branchB`

- **triple-dot notation:** `git diff branchA...branchB`
	- shows changes introduced in `branchB` since diverging from `branchA` $\implies$ how: Git compares the merge base with the tip of `branchB`

### T6L3: Resolving merge conflicts
> [!note] Conflict and Merge conflict
> A **conflict** occurs when Git cannot automatically reconcile different changes made to the *same part of a file*.
> 
> A **merge conflict** occurs when Git cannot automatically combine branches because both branches changed the same part of a file in different ways.
> - `merge` operation is paused and Git marks the conflicting sections in affected files requiring resolution.
> - `merge` operation can continue after conflicts are resolved.
#### Steps for resolving conflicts
1. remove conflict markers, i.e. `<<<<<<< HEAD`, `=========` and `>>>>>>> fix1`

2. edit the remaining text as required (keep or delete one or both lines).
	- can also choose to insert new text

3. If there are multiple conflicts, resolve all of them in the same way

4. Stage the changes ⚠️

5. Complete the merge by **either** *committing the changes* **or** asking Git to *resume the merge*.
> ```bash
> git add .
> git merge --continue
> ```
> 
> ```bash
> git commit -am "<Some commit message>"
> ```

