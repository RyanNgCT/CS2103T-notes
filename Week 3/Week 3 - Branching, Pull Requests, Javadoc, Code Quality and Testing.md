## 3.1a Branching
### T6L1: Creating Branches
**Motivation:** require some way to maintain multiple parallel timelines in the same repository.

**Branches** allow us to create *multiple parallel changes* in a single repository without one of the changes affecting the others.
- leverage the Directed Acyclic Graph property of Git revision graphs to implement and maintain parallel timelines.
	- Git can maintain two timelines that ***diverge*** from the *main timeline* at commit `c`, allowing us to switch, compare and choose which timeline to keep.
	![branch-timelines-diverge|170](../assets/branch-timelines-diverge.png)

- branches allow us to manage diverged timelines in practical ways as branch name ***points to the latest commit*** in the timeline.
	- i.e. experimenting with *multiple alternative fixes* for a given bug in parallel.

> [!note] Branch; branch tip
> A branch is a named timeline of commits, implemented as a reference (or `ref`) that points to the latest commit in that timeline.
> - i.e. `fix1`, `fix2` and `main` below.
> 
> The latest commit that a **branch ref** points to is the **tip** of the branch.
> - i.e. `c` is the tip of `main`, `f1` is the tip of `fix1` and `e2` is the tip of `fix2`
> 
> ![branch-ref-example|160](../assets/branch-ref-example.png)

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of branches
> 1. All commits **reachable from the branch ref** are considered to be **part of the branch**.
> 	- reachability depends on *each commit's parent link* or the **parent pointer** (i.e. `c`, `b`, and `a` are on `main` and `f1`, `e1`, `d1`, `c`, `b`, and `a` are on `fix1`
> 	
> 	  ![parts-of-branch|370](../assets/parts-of-branch.png)
> <br>
> 2. *Start of a branch*: A branch technically does not have a start point since it can start from any of its commits (since all commits are reachable by a branch ref). However, we often call the **point that a branch diverges from another** to be the **start point**.
> 	   - $\therefore$ `c` is called the start of branches `fix1` and `fix2`
> <br>
> 3. `HEAD` is a **special ref** that points to the *branch ref of the current branch* (or active branch).
> 	- i.e. can point to the ref `main` which points to the latest commit on `main`.
> 	- Git automatically updates the working directory to match the branch tip $\implies$ changes made only in other diverged branches don't affect it (isolation property of branches)
> 	- ⚠️ important to be mindful that when switching branches, uncommitted changes could be ***carried across, conflict with other changes or block the switch***.

When switching branches, Git updates the staging area and working directory to match the target branch where necessary. 
- Non-conflicting uncommitted changes may be preserved.
- Conflicting changes cause the switch to fail unless handled.

![branches-changes-in-working-dir|470](../assets/branches-changes-in-working-dir.png)

#### Behaviour of branches
| Step                            | Diagram                                      | Description                                                                                                                                                                                                                                                                                           |
| ------------------------------- | -------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **1. Repo Initialization**      | ![T6L1-Step1\|400](../assets/T6L1-Step1.png) | Git has a `HEAD` ref pointing to a branch ref, which is:<br>- `master`: Git's default name for initial branch<br>- `main`: Git's other more popular default branch name (default for GitMastery)<br><br>⚠️ When we have a branch with **no commits on it**, there is **no branch ref** created yet.   |
| **2. Create first commit**      | ![T6L1-Step2\|400](../assets/T6L1-Step2.png) | `main` branch ref points to the commit `a`, making it the tip of main<br><br>`HEAD` points to `main` which points to `a` as a result.                                                                                                                                                                 |
| **3. Add new commit**           | ![T6L1-Step3\|500](../assets/T6L1-Step3.png) | 1. new commit `b` uses the commit that `HEAD` points to as its parent (i.e. commit `a`).<br><br><br>2. branch ref that `HEAD` points to moves to the new commit (i.e. `b`)<br>- `main` branch ref moves to `b`<br>- `HEAD` continues to point to `main`, and so `main` is still the **active branch** |
| **4. Add new branch**           | ![T6L1-Step4\|400](../assets/T6L1-Step4.png) | Git **adds a branch ref** pointing to a commit (default to tip of current branch, unless specified otherwise).<br>- adds `fix1` branch ref<br>- `fix1` points to the same commit as `main` (i.e. commit `c`)<br>- can use `git branch` or `git switch` depending on our use case.                     |
| **5. Switched to new branch**   | ![T6L1-Step5\|400](../assets/T6L1-Step5.png) | We need to make the new branch active by switching to it, so that `HEAD` points to the new branch ref (i.e. `fix1`).<br>- `fix1` is now active after the switch                                                                                                                                       |
| **6. New commit on new branch** | ![T6L1-Step6\|400](../assets/T6L1-Step6.png) | When we add new commit `d1` to `fix1` branch, the `fix1` ref is moved and along with it, since `HEAD` points to `fix1`, it moves along as well.<br><br>`main` branch ref remains as it was.                                                                                                            |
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
> We can add a branch and switch to it in one combined step.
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

$$
\begin{align}
\\\\\\\\
\end{align}
$$
**Option 4: `switch` create**
> We can add a branch and switch to it in one combined step.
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
> - Before creating a branch, ensure that you are at the correct commit from which **the branch should start**.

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
>   ![merging-src-dest-branches|220](../assets/merging-src-dest-branches.png)
$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
#### Steps for normal merge (with new commit)
1. Git compares how two branches have diverged since their **merge base**, i.e. *most recent common ancestor* commit.
	- commit `c` is the merge base in this case.

2. Git applies the **source branch's** changes **to the current (destination) branch**, which typically creates a *new commit* in the **current (destination) branch**. This merge commit records the combined changes made since the merge base. 
	- there are cases where a new commit is not created, i.e. a fast-forward merge.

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
> - Git fast-forwards the destination branch ref to the tip of the other branch (i.e. `main` is fast-forwarded to the `fix1` ref)
> 
> After the fast-forward merge, the revision graph looks as if ***changes were made directly on the destination branch*** (i.e. Git no longer records the diversion).
>   
> ![fast-fwd-merge|630](../assets/fast-fwd-merge.png)

> [!fail] Disadvantage of fast-forward
>  Revision graph **does not show** when the source branch was merged into the destination (or current) branch as there was no merge commit made.
>  - makes revision history *harder* to understand.
##### Forcing Git to create commit
When we want to force Git to create a commit even though fast-forwarding is possible, we can use the `--no-ff` switch.
```bash
git merge --no-ff <src-branch-name>
```
- `--no-ff`: no fast-forward
- `--ff-only`: merge only if fast-forward is possible
- (default) `--ff`: prefer fast-forwarding, but default to a merge commit if it's not possible (default behaviour).
#### Squash Merge
> [!note] Squash Merge
> A **Squash Merge** combines all changes from the source branch into a single commit on the destination branch, which is used to declutter history.
> - squash commits have a **single parent from the destination branch**, unlike merge commits with two parents from both source and destination branches.
> - the source branch is typically **deleted** after the squash merge so that its individual commits don't appear in the destination branch's history.
>   
> ![squash-merge|500](../assets/squash-merge.png)

$$
\begin{align}
\\\\
\end{align}
$$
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

![types-of-merge|550](../assets/types-of-merge.png)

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
#### Aborting a `merge`
One can also abort a merge that is still in progress using the following:
- recommended to `stash` changes before merging, because an `abort` might fail to preserve said changes
```bash
git merge --abort
```

### T6L4: Renaming Branches
We can easily rename local branches to fix a mistake in the branch's name.
- renaming a branch changes the branch reference (i.e. the name used to uniquely identify branches and point to the branch tip)
- cosmetic change that doesn't modify commits, file contents and merge relationships.

Renaming a branch involves using the `-m` switch, meaning move.
```bash
git branch -m <current-name> <new-name>
```
#### Branch naming conventions
Branch names can contain: *lowercase letters, numbers, forward slashes, dashes, underscores and dots*.
- try to **avoid uppercase letters** for consistency.
- forward slashes in prefixes can create a new folder (but not in Git), as some tools treat it as a path $\implies$ allows for grouping of related branches.
	- i.e. happens in SourceTree

Common branch naming convention is to prefix branch names with `<category>/`, i.e.
- `feature/login-form`: login form feature, which can correspond to `origin/feature/login-form` as its remote-tracking branch
- `bugfix/profile-photo`: for fixing bugs (dev)
- `hotfix/payment-crash`: for urgent production fixes
- `release/2.0`: for preparing a release
- `experiment/ai-chatbot`: experimental features
### T6L5: Deleting Branches
> [!note] Deleting Branches
> **Deleting** a branch deletes the corresponding branch reference from revision history, but not the commits.

> [!warning] Remark
> Deleting branches only **removes the branch tracking pointer** (i.e. `ref`), all the commits are still there.

$$
\begin{align}
\\
\end{align}
$$
> [!tip] Deleted Branch consequences
> Impact of the loss of branch ref depends on whether the branch has been merged.
> - ***merged:*** commits of branch remain in history and only the branch ref is lost.
> 	- some prefer to delete branches after merging them to reduce clutter.
> <br>
> - ***unmerged:*** loss of the branch ref can render some commits unreachable (still recoverable or reachable if commit ID is known)
> 	- if commit SHA is known, still can recover for some period
> 	- commits that are lost are at risk of being lost eventually
#### Unreachable commits
![deleting-branches|550](../assets/deleting-branches.png)

> [!note] Reachability
> A commit is considered **reachable** if one gets to it by starting at a branch, tag or other ref and ***walking backwards*** through parent commits.
> - reachable is the normal state for commits.
> 
> A commit is considered **unreachable** if no branch, tag or ref in the repo can be used as a starting point to reach it.
> - occurs when we (a) ==🟡*delete a branch*== or (b) ==🟡*rewrite history* with `reset` or `rebase`== which leaves some commits as **orphaned** or **dangling**.
>   
> Unreachable commits are kept for a period of <u>at least 30 days</u> before they are garbage-collected and lost for good.

Branches can be deleted using the following commands
- normal deletion `-d` (for merged branches)
```bash
git branch -d <branch-name>
```

- forced deletion `-D` (for unmerged branches): commit history will be "gone" as well.
```bash
git branch -D <branch-name>
```

To show changes of unreachable commits, use:
```bash
git show <SHA-value>
```

$$
\begin{align}
\\\\\\\\
\end{align}
$$
### T6L6: Working on multiple branches with Worktrees*
#### Motivation and Use cases
 - switching between branches can alter the working directory, so there is a need for worktrees.
	 - otherwise, we will need to keep stashing things or commit changes (which makes history rather messy)

 - coordinating multiple AI agents to work on different tasks in parallel, with each agent working on its own branch.

Instead of using worktrees, we can clone the repo separately and get AI and oneself to work on different branches.

> [!note] Git Worktree
> **Git Worktree** allows one to *create additional working directories* (i.e. have multiple such working directories) in the same local repository.
> 
> Worktrees are lightweight and share the same underlying repo data, which makes it easy to bring changes from one worktree to another.
#### Differences in terminology
Working directory is a folder on the local machine containing local repo files.
- it is a filesystem idea
- typically, `.git` directory lives in the top-level working directory and contains repo metadata.

Working tree is Git's view of checked out project files in the working directory, excluding Git's metadata.
- Git compares the working tree with the staging area and `HEAD` to determine modifications

Worktree is a working directory managed by Git's worktree feature of managing linked working directories.
#### Worktrees
Local repos start with one worktree checked out in a single working directory.
- files in the working directory are updated when we switch branches

> [!note] Linked worktree
> A **linked worktree** is an additional checkout connected to the same local repo and has its own working directory, staging area and current `HEAD` ref, while sharing the same repo data.

> [!example] Properties of worktrees
> - Each worktree can be on a different branch as each has its own `HEAD`.
> 
> - Changes made to one worktree **don't appear as uncommitted changes** on other worktrees (can verify using `git status --short`).
> 
> - Commits and branch refs updated in one worktree are immediately visible in all other worktrees using commands like `git log --all`, but each worktree's checked out files remain separate.
>   
> - worktrees can be located anywhere in the filesystem. A common convention is to create it in the same parent directory as the original working directory and name it as `<project name><branch name>`

Git generally allows a branch to be checked out in only one worktree at a time to prevent independent worktrees from moving the same branch ref.

We cannot switch back to a branch on another worktree.
$$
\begin{align}
\\\\\\\\\\\\\\
\end{align}
$$
#### Adding and removing worktrees
###### Adding
- by default, the current `HEAD` ref is the start of the new worktree
```bash
git worktree add -b <new-branch-name> <path-to-worktree>
```

- to create a worktree starting from a commit on a tip of a branch:
```bash
git worktree add -b <new-branch-name> <path-to-worktree> <branch-name>
```
###### Listing
To display all current worktrees attached to the repo:
```bash
git worktree list
```

###### Deleting
- By default, Git refuses to remove worktrees with uncommitted changes, so we can **add the `--force` option** to **remove worktrees with uncommitted changes**.
- remove command deletes the folder where the worktree is situated, but **does not delete the branch**
- ⚠️ If we deleted a worktree folder manually without using `git worktree remove <path>` (i.e. using `rm -rf`), then Git may keep a **stale entry** until we run `git worktree prune`.
	- Note that we use the worktree path here and *not* the name.
```bash
git worktree remove <worktree-path>

git worktree remove <worktree-path> --force
```

To remove branch, use the syntax:
```bash
git branch -d <branch-name>
```

## 3.1b Keeping Branches in Sync
### T7L1: Merging to Sync Branches
> [!tip] Merging
> **Merging** is the simplest way to *synchronize branches*.
> - can periodically merge `main` into feature branches to keep in sync with the changes introduced in `main`
> ![merge-to-sync|620](../assets/merge-to-sync.png)

```bash
<merged other branches into main>
...
git switch feature
git merge main
```

`main` usually contains the "most up to date" and working code, so we merge it into our feature branches.
$$
\begin{align}
\\\\\\\\
\end{align}
$$
### T7L2: Rebasing to Sync Branches
> [!tip] Rebasing
> **Rebasing** is another way to synchronize one branch with another, while keeping the history cleaner and more linear.
> - moves the entire sequence of commits from one branch to the tip of the other *instead of creating a new merge commit*
> - useful when we want to update the feature branches with latest changes from a `main` branch with less clutter
>   
>   ![rebase-to-sync|600](../assets/rebase-to-sync.png)

Changes from the `main` branch are more visible to the `feature` branch.
- after the rebase, the commits from `feature` branch have new SHA values (i.e. `f1` $\neq$ `f1a` and `f2` $\neq$ `f2a`).

> [!warning] Remark: Don't rebase published branches
> We should **avoid** rebasing branches that are **already published** that others may be using because it can rewrite published history and cause confusion and conflicts.

> To rebase a `<src-branch>` (i.e. `feature`) onto a `<dst-branch>` (i.e. `main`), run
> ```bash
> # git switch <src-branch>
> git switch feature
> 
> # git rebase <dst-branch>
> git rebase main
> ```
> or
> ```bash
> # git rebase <dst-branch> <src-branch>
> git rebase main feature
> ```

Then the resultant output is as follows.
```bash
gloga
* 806526d (HEAD -> feature) f2: continue feature
* ee857ce f1: start feature
* 9140464 (main) m2: fix a bug
* dd801c1 m1: initial commit
```

> [!warning] Remark: conflict on rebase
> If Git cannot automatically combine a replayed commit, i.e. $\exists$ a conflict, then it pauses the rebase and marks the conflict in the files, similar to a merge conflict. 
> - Resolve the conflict
> - Stage the files using `git add`
> - Run `git rebase --continue` to resume (or `--abort` to return `feature` branch to its pre-rebased state $\implies$ esp. if too messy then we might want to try a merge instead)

$$
\begin{align}
\\\\\\\\
\end{align}
$$
### T7L3: Copying specific commits
> [!note] Cherry-picking
> **Cherry-picking** is a Git operation that copies a specific commit from one branch to another. It is another way to synchronize branches by applying specific commits from one branch onto another.
> - creates new commits on the branch with the *same changes* but ***different SHA values***.
> ![cherry-pick-to-sync|620](../assets/cherry-pick-to-sync.png)

> [!success] Advantages of cherry-picking
> - more granularity in picking individual commits and applying just those one at a time.
> - useful for bringing over a bug fix / small feature from one branch to another.

Cherry-picking can result in conflicts (i.e. changes from the cherry-picked commit conflict with other commits on the receiving branch).

```bash
git switch <dest-branch>

git cherry-pick <SHA-value>
```

## 3.1c Working with Remote Branches
### T8L1: Pushing branches to a remote
> [!tip] Pushing branches to a remote repo
> Pushing a copy of local branches to the corresponding remote repo makes those branches available remotely.
> 
> Pushing any other local branch to a remote works in the same way as pushing the default branch $\textemdash$ we just specify the target branch in question.

By pushing another (local) branch to the remote repo, we set up a **new remote-tracking branch** corresponding to said local branch.
- new remote tracking branch ref is also created.
```bash
git push <remote-name> -u <branch-name>
```

### T8L2: Pulling branches from a remote
> [!tip] Pulling branches from a remote repo
> Branches in a repo can be replicated in the local repo and maintained in sync with each other.
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### ==🟠Use case 1: working with branches already existed in remote repo when we cloned it==
Git checks out the **default branch** of the repo **by default**. The (local) default branch is tracking the default branch in the remote and corresponds to it $\implies$ able to easily sync changes by pushing / pulling.

Git also **fetches other branches** from the remote, but they are **not immediately available** as local branches (i.e. only visible as remote-tracking branches).
- *remote-tracking branches* are *"read-only references"* to the state of branches on remote at the time of cloning. Need to make local copies of them to see the work done.
- Can create a new local branch corresponding to the remote-tracking branch $\textemdash$ local branch should be configured to track the remote.

**Listing all branches** (where `*` indicates the active branch)
```bash
git branch -a
```

**Creating a local copy of a remote branch** (and switching to it)
- specifying the remote branch corresponding to the new local branch associates the two, enabling `push` and `pull` operations to be done w/o specifying the remote.
- can also run `git switch <local-branch-name>` provided the **remote-tracking branch exists** and the **local branch does not**.
```bash
# git switch -c <local-branch-name> <remote-tracking-branch>
git switch -c track-sales origin/track-sales
```

#### ==🟠Use case 2: working with branches added to remote repo after cloning==
Case where someone pushed a new branch to the remote.
1. Simply fetch to update local repo with information about new branch
2. Create a local branch corresponding to the new remote branch.

```bash
git pull

git switch <local-branch-name>
```

Syncing the remote branch with the local branch (i.e. remote has new commits that local does not have).
1. `pull` the changes on the remote branch down to the local branch
2. if there are differences between local and remote's commits $\implies$ Git will try to *combine the two by creating a merge commit* by default (although the behaviour can be changed, to use rebasing for instance)
### T8L3: Deleting branches from a remote
Git can delete a branch in a remote repo by simply removing the reference to that branch from the remote.
- **does not delete the branch from the local repo**, only *removes it on the remote*

**Deleting a branch on remote**
- can be reverted by re-pushing the branch with `-u` (provided we have the branch checked out locally)
```bash
git push origin --delete <branch-name>
```

- deleting a branch on a remote repo is possible without even checking it out locally. We just need to know its name.
$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
### T8L4: Renaming branches in a remote
Git does not have a way to rename branches in place, instead we can create a new branch with the desired name and delete the old one.

**Steps**
- pull a local copy if not already present

- rename local branch to new name
```bash
git branch -m <old-branch-name> <new-branch-name>
```

- pushing to the remote (with set upstream)
```bash
git push <remote-name> -u <new-branch-name>
```

- deleting the old branch from the remote.
```bash
git push <remote-name> --delete <old-branch-name>
```

> [!tip] Renaming a branch on GitHub
> GitHub allows renaming a branch, while **Git does not**. Even so, the local repo still needs to be updated to reflect this change. 
> 
> The steps include:
> 1. rename local branch
> 2. fetch changes from the remote
> 3. set upstream to be the newly named branch
> 4. update local cache pointer (re-sync it to the new `<remote-name>/HEAD` value)

## 3.2 RCS: Creating Pull Requests

### T9L1: Creating Pull Requests
> [!note] Pull Request
> A **Pull Request** (or PR) is a mechanism for contributing code to a remote repo (i.e. a request for the main author to pull proposed changes that one has written into their repo). It is a feature provided by RCS platforms like GitHub.
> - the two repos **must have a shared history**

Most common example is to send a PR from a fork to its upstream repo to request to "update the code".

**Steps to create**
1. *Fork* and *clone* a repo
2. Commit some changes and push the repo to the remote fork.
3. Go to the repo on GitHub (remote fork) and click `Pull requests` > `New pull request`.
4. On the compare changes pane, ensure `base repo` is set to the **upstream** and the `head repo` is set to **your own fork**.
	- able to select the branches that correspond to each other in the menu.
5. Verify the proposed changes.
6. Submit the PR after entering a name and description.
	- can also create a draft pull request if the work is still a WIP.

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of PRs
> 1. After submitting, the next step is **PR review** where members of the repo that received the PR.
> 	- if they like the changes, can merge changes into the repo, which automatically closes the PR
> 	- if they don't like the changes can close the PR to reject changes
> 	- in most cases, they will add comments to the PR to suggest further changes $\implies$ receive a notification from GitHub.
> <br>  
> 2. One can **update their PR** while it is under review.
>	- PR will update with new commits as long as we commit the code to the same branch as before and push it to one's remote fork.
><br>
> 3. Sending PRs on `main` is less common as compared with **sending PRs on separate branches**.
> 	- if we were to send two unrelated bugfixes, it would be more appropriate to have two separate PRs which can be reviewed, refined and then merged independently (on different branches) $\implies$ is the preferred method.
> 	- every change on `main` gets mixed together in one branch (bad to have unrelated issues grouped together).
> <br>
> 4.  We can create PRs within the same repo (i.e. for different branches).
#### Creating new PRs from other branches
We can create another PR while one that we have is currently still under review by:
- creating a new branch
- adding the proposed changes to the branch and committing it
- creating a new PR for that branch
#### Resolving merge conflicts in PRs
Occurs when the receiving branch of the upstream repo has been updated such that the PR code conflicts with the latest version of that branch. We can fix it by:
1. Pulling the `main` branch from upstream repo to one's local repo.
	```bash
	git switch main
	git pull upstream main    # not to be confused with fork remote
	```
2. In local repo, attempt a merge of the `main` branch into the PR branch to bring the new code present in `main` into the PR branch
	```bash
	git checkout <pr-branch-name>
	git merge main
	```

3. The merge attempted will run into a **merge conflict**. Resolve the conflict manually and complete the merge.

4. Push the PR branch to your fork $\implies$ merge conflict in the upstream's PR will go away automatically.
#### Patches
A file detailing changes (i.e. a `diff`) that one can use to propose changes before Pull Requests were popularised.
- patches are alternatives to pull requests that Git can create
### T9L2: Reviewing Pull Requests
> [!tip] Reviewing Pull Requests
> **Reviewing Pull Requests** is *another way to contribute* to a GitHub project. PR Reviews are a collaborative process where project members examine and provide feedback on PRs submitted to a remote repo.
> - *review-refine-update*: reviewers may suggest improvements or identify issues, prompting the submitter to refine and update their code in the PR (goes through several cycles of this)
> - once all feedback is addressed and the code meets the team's expectations, the PR is merged to make the changes part of the official codebase.
$$
\begin{align}
\\\\
\end{align}
$$
#### Steps
1. Locate the PR
2. Read the PR description
3. Click on the `Files changed` tab to see the diff view
4. Add review comments (hover over lines and click on the `+` icon appearing on the left margin)
	- best to phrase comments as questions
	- feel free to ask for more info from the author
	- can suggest alternatives for the author to consider

5. Submit the review
	- use `Review Changes` button to add a review summary
	- Choose the appropriate radio (i.e. `Approve`, `Comment` or `Request Changes`).

### T9L3: Merging Pull Requests
> [!note] Merging Pull Requests
> **Merging a PR** is performing a merge on a remote repository (somewhat similar to what happens for a local repo). A project member with the appropriate level of access to the remote repo can merge a PR.
#### Steps
1. Locate the PR
2. Click on the `Conversation` tab and scroll to the bottom. There will be a panel containing the PR status summary.
3. If the PR is not mergeable in the current state, then `Merge pull request` will not be *green*.
	- **PR code is out of date** (indicated by *this branch is out-of-date with the base branch*)
		- if the PR author has allowed the reviewer to update the PR and the reviewer has sufficient permissions, then they can update it using the `Update branch` button.
		- if not available, then post a message in the PR requesting for the PR author to update the PR (i.e. pull branch + merge into own PR branch)

	- **There are merge conflicts** (indicated by *this branch has conflicts that must be resolved*)
		- PR code conflicts with the `main` branch of the repo
		- If conflicts are simple, GitHub may allow one to resolve conflicts using web interface
		- If not, post a message in the PR requesting the author to update the PR and resolve them.

4. Merge the PR by clicking on `Merge pull request`, followed by `Confirm merge`.
	- output should be a "Pull request successfully merged and closed" message.
	- can choose between the **three merging options** (merge commit, squash commit or fast forward).

> [!warning] Remark
> After a PR is merged, we need to **sync other related repos**. Merging a PR only updates the upstream remote repository where it was merged.
> - PR author and other repo members need to pull the merged code from upstream to local repos and then push it to their (remote) forks to sync them.

## 3.3 Automating the build process
> [!note] Integration
> **Integration** is combining parts of a software product to form a whole.
> - one of the most troublesome tasks and rarely goes smoothly.

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
> [!note] Build automation tools
> **Build automation tools** are used to automate steps of the build process, usually by means of build scripts.
> - serves as an aid since building a product from source can be a complex multistep process
> - allows build process to be done "on demand", scheduled or triggered by various events (i.e. push to Git)
> 

> [!example] Properties of Build processes
> Certain **build steps** (i.e. compiling, linking and packaging) are **automated** in most IDEs.
> - they do several steps when we "run" or build a script.
> - some IDEs allow customization of the build process to some extent.
> 
> **Bigger projects** use **specialized build tools** to automate complex build processes.
> - Java $\textemdash$ Gradle, Maven, Apache Ant, GNU Make
> 
> Some build tools also serve as **dependency management tools**.
> - dependency management is an important part of build automation since software often *depends on 3rd party libraries* which constantly have new versions (i.e. need to be updated).


> [!note] Continuous Integration
> **Continuous Integration** is an <u>extreme application of build automation</u>, where integration, building and testing occur *automatically after each code change*.

> [!note] Continuous Deployment
> **Continuous Deployment** is a natural extension of CI, where changes are not only integrated continuously, but also deployed to end-users at the same time.
> - CI/CD tools: Travis, Jenkins, Appveyor, CircleCI, *GitHub Actions*
#### Gradle
Gradle is a **build automation tool** used to automate build processes and a **dependency manager** used to manage external dependencies as well.

> [!example] Gradle Components
> We use the build file `build.gradle` to describe how Gradle should behave for a project by using the following three mechanisms.
> 1. **Plugins** which extend the functionality of Gradle (i.e. `java` plugin adds support for Java projects).
> <br>
> 2. **Tasks** are reusable blocks of logic (i.e. task `clean` to delete the project build directory)
> 	- tasks can be composed of subtasks or dependent on other tasks
> <br>
> 3. **Properties** can change the behaviour of tasks.
> 	- i.e. using `application` plugin requires the `mainClass` property to tell Gradle which class is the program's entry point
> 	- Gradle favours convention over configuration (*design paradigm*)  $\implies$ not much config required once you follow the recommended directory structure.

- Projects require an existing JDK on the system to run Gradle builds.
$$
\begin{align}
\\\\\\\\
\end{align}
$$
##### `build.gradle`
- JUnit Jupiter engine is required to run JUnit tests.
- adding new dependencies with `Alt+Insert` or use code completion (need to be reloaded to apply changes)

A `build.gradle` file is organized as a sequence of *configuration blocks* and *task settings*.

| Section                      | Purpose                                                                                                                               |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `plugins { ... }`            | Applies Gradle plugins that add capabilities: Java support, Checkstyle, Shadow/fat-JAR packaging, `application`, and JaCoCo coverage. |
| `application { ... }`        | Configures the app itself — here, the `mainClass` entry point.                                                                        |
| `run { ... }`                | Configures the `run` task — here, enabling Java assertions.                                                                           |
| `java { ... }`               | Sets Java language/toolchain settings — here, source and target compatibility.                                                        |
| `repositories { ... }`       | Declares where dependencies are downloaded from — Maven Central and a snapshot repository.                                            |
| `checkstyle { ... }`         | Configures the Checkstyle static-analysis tool — here, its version.                                                                   |
| `test { ... }`               | Configures test execution — JUnit Platform, assertions, and JaCoCo report generation after tests.                                     |
| `task coverage(...) { ... }` | Defines a custom JaCoCo report task and its inputs/outputs.                                                                           |
| `dependencies { ... }`       | Declares libraries, grouped by scope: `implementation`, `testImplementation`, and `testRuntimeOnly`.                                  |
| `shadowJar { ... }`          | Configures the fat-JAR output — here, the archive filename.                                                                           |

1. **Apply plugins** — what Gradle should support.
2. **Configure project-wide settings** — app entry point, Java version, repositories.
3. **Configure tools and tasks** — checkstyle, tests, coverage, run settings.
4. **Declare dependencies** — grouped by how they are used.
5. **Configure packaging and defaults** — fat JAR naming, default tasks.
##### Gradle Source Sets
- define where source files live; for Java, the standard set is `main` under `src/main/java`
##### Gradle wrapper
- The wrapper lets anyone run the project's pinned Gradle version without installing Gradle first.
- It consists of `gradle/wrapper/` (`gradle-wrapper.jar`, `gradle-wrapper.properties`), plus `gradlew` and `gradlew.bat`.
- `settings.gradle` declares which modules make up the Gradle project.

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
## 3.4 JavaDoc, file I/O, packages and JARs
### 3.4a,b JavaDoc
> [!note] JavaDoc
> **JavaDoc** is a tool for generating API documentation in HTML format from comments in source code. Modern IDEs use JavaDoc comments to generate explanatory tooltips.

**Example**
- contains info about return type, params, exceptions thrown
- gives a description of the behaviour of the function.
```java
/**
 * Returns an Image object that can then be painted on the screen.
 * The url argument must specify an absolute {@link URL}. The name
 * argument is a specifier that is relative to the url argument.
 *  
 * This method always returns immediately, whether or not the
 * image exists. When this applet attempts to draw the image on
 * the screen, the data will be loaded. The graphics primitives
 * that draw the image will incrementally paint on the screen.
 *
 * @param url An absolute URL giving the base location of the image.
 * @param name The location of the image, relative to the url argument.
 * @return The Image at the specified URL.
 * @see Image
 */
public Image getImage(URL url, String name) {
    try {
        return getImage(new URL(url, name));
    } catch (MalformedURLException e) {
        return null;
    }
}
```

**Example 2: Minimal JavaDoc comment for methods**
```java
/**
 * Returns lateral location of the specified position.
 * If the position is unset, NaN is returned.
 *
 * @param x X coordinate of position.
 * @param y Y coordinate of position.
 * @param zone Zone of position.
 * @return Lateral location.
 * @throws IllegalArgumentException If zone is <= 0.
 */
public double computeLocation(double x, double y, int zone) throws IllegalArgumentException {
    // ...
}
```

**Example 3: Minimal JavaDoc comment for classes**
```java
package ...

import ...

/**
 * Represents a location in a 2D space. A {@code Point} object corresponds to
 * a coordinate represented by two integers.
 */
public class Point {
    // ...
}
```
### 3.4c File Access
#### Option 1: `File` class
We can use the `java.io.File` class to represent a file object that can be used to access properties of said file object.
- for specifying file paths on Windows, we either use the double escape (i.e. `\\`) or the single forward slash, which also works.
- `File` object is created to represent a file that exists in the parent directory (relative to current working directory) and uses the object to print some file properties.
```java
import java.io.File;

public class FileClassDemo {
	public static void main(String[] args) {
		File f = new File("../README.md");
		System.out.println("Full path: " + f.getAbsolutePath());
		System.out.println("File exists: " + f.exists());
		System.out.println("Is Directory: " + f.isDirectory());
	}
}
```

#### Option 2: `Scanner` object
- `Scanner` object is used to *read and print contents* of a text file line by line (read $\rightarrow$ `stdout`)
```java
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadingDemo {
	private static void printFileContents(String filePath) throws FileNotFoundException {
		File f = new File(filePath);
		Scanner s = new Scanner(f);
		while(s.hasNext()) {
			System.out.println(s.nextLine());
		}
	}
	
	public static void main(String[] args) {
		try {
			printFileContents("../README.md");
		}
		catch (FileNotFoundException e) {
			System.out.println("File not found!");
		}
	}
}
```
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Option 3: `FileWriter` object
We can use a `java.io.FileWriter` object to **write to a file.**
- `writeToFile()` uses `FileWriter` object to perform write operations on a file.
	- ⚠️ write operation overrides whatever file contents there are.
- `appendToFile()` uses the `FileWriter` object to append additional contents to the file
- the `close()` method is invoked for the write operation to be completed.
```java
import java.io.FileWriter;
import java.io.IOException;

public class FileWritingDemo {
	private static void writeToFile(String filePath, String textToAdd) throws IOException {
		FileWriter fw = new FileWriter(filePath);
		fw.write(textToAdd);
		fw.close();
	}
	
	private static void appendToFile(String filePath, String textToAppend) {
	    FileWriter fw = new FileWriter(filePath, true); // create a FileWriter in append mode
	    fw.write(textToAppend);
	    fw.close();
	}
	
	public static void main(String[] args) throws IOException {
		String f = "temp/lines.txt";
		
		try {
			writeToFile(f, "first line" + System.lineSeparator() + "second line\n");
			appendToFile(f, "third line" + System.lineSeparator() + "fourth line\n");
		}
		catch (IOException e) {
			System.out.println("Something went wrong: " + e.getMessage());
		}
	}
}
```

#### Option 4: using `nio` utility class
`java.nio.file.Files` is a *utility class* providing several useful file operations.
- relies on `java.nio.file.Paths` class to generate `Path` objects that represent file paths
- use `Files` class to copy and delete files

- `IOException` may occur in both the copy and delete operations and thus they are needed here.

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FilesClassDemo throws IOException{
	public static void main(String[] args) {
		Files.copy(Paths.get("temp/lines.txt"), Paths.get("lines.txt"));
		Files.delete(Paths.get("temp/lines.txt"));
	}
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### 3.4d Packages
We can organize types (i.e. classes, interfaces, enumerations etc.) into packages for easier management.

> [!tip] Package creation steps
> 1. Put the `package` statement on the ***very top of each source file*** contained within the package (declared exactly once only).
> <br>
> 2. Package of a type should match the folder path of the source file.
> <br>
> 3. Package name written in all **lowercase characters**, using a dot as a separator. Packages in Java (library) have the prefix `java.` or `javax.`
> <br>
> 4. Companies use their *reversed Internet domain names* to begin their package names, i.e. `com.whatsapp.web.package1`

`Formatter` class in `<source folder>/seedu/tojava/util/Formatter.java` is:
- in the package `seedu.tojava.util`.
- output at the location `<source folder>/seedu/tojava/util/` when compiled.
#### Accessing packages
To use a public package member from outside the package, we need to:
- **use the fully qualified name** to refer to the member
- import the **package** or the **specific package member** in question.

**Example: `seedu.tojava`**
- `import seedu.tojava.util.StringParser`: imports the class `StringParser` in the `seedu.tojava.util` package
- `import seedu.tojava.frontend.*`: imports all the classes in the `seedu.tojava.frontend` package
- can also use a member by simply specifying its specific member, i.e. `Processor`
```java
package seedu.tojava;

import seedu.tojava.util.StringParser;
import seedu.tojava.frontend.*;

public class Main {
    public static void main(String[] args) {
        // Using the fully qualified name to access the Processor class
        String status = seedu.tojava.logic.Processor.getStatus();

        // Using the StringParser previously imported
        StringParser sp = new StringParser();

        // Using classes from the tojava.frontend package
        Ui ui = new Ui();
        Message m = new Message();
    }
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!example] Properties of importing packages
> 1. Importing a package *does not import its sub-packages* (packages don't behave as hierarchies)
> 	- i.e. `import seedu.tojava.frontend.*` does not import the classes in the sub-package `seedu.tojava.frontend.widget`.
> <br>
>  2. If we don't use the `package` statement, then our type **does not have a package**
> 	- not possible for a type inside a package to import a type that is not inside a package (i.e. both have to be contained within packages).
> <br>
> 3. Optionally, `static` imports can be used to import the static members of a type so that such members can be used without specifying the type name.
> 	```java
> 	import static seedu.tojava.util.Formatter.PREFIX;
> 	import static seedu.tojava.util.Formatter.format;
> 	public class Main {
> 	    public static void main(String[] args) {
> 			// can be used without specifying `Formatter.format()`
> 	        String formatted = format("Hello");
> 	        boolean isFormatted = formatted.startsWith(PREFIX);
> 	        System.out.println(formatted);
> 	    }
> 	}
> 	```
> <br>
> 4. When using the CLI to run or compile Java, we need to take the package into account.
> 	```bash
> 	javac seedu/tojava/Main.java
> 	java seedu.tojava.Main       # running the file in JVM
> 	```

### 3.4e Access Modifiers
> [!note] Access Modifiers
> **Access level modifiers** determine whether other classes can use a particular field or invoke a method.

There are two levels of access control as follows.
#### 1. At **class** level
- **`public`**: class is visible to *all other classes*
- **no modifier (default: `package-private`)**: only visible within its own package.

#### 2. At **member** level 
- **`public`**: member is visible to *all other classes*
- **no modifier (default: `package-private`)**: member is visible only within its own package
- **`protected`**: member is visible within its own package, and to subclasses in other packages
- **`private`**: member is visible only within its own class

![access-modifiers-summary|300](../assets/access-modifiers-summary.png)

> [!warning] Remark: access modifier implications
> 1. When we use classes from *another source* (i.e. classes in the Java platform), access levels determine **which members of those classes** we **can use** in our classes.
> 2. When writing a class, we need to decide what access level every member variable and method should have.

### 3.4f Using JAR files
Java applications are typically delivered as Java Archive (JAR) files, which contain classes and other resources (i.e. icons, media files etc.).
- executable JAR files can be launched with:
	```bash
	java -jar <FileName>.jar
	```

- can use IDEs and build tools like Gradle to package application as a single JAR file (i.e. `shadowJar` command in Gradle).

#### Fat JAR files
Typical applications with dependencies (i.e. 3rd-party libraries) will not work unless the person running said JAR file also has the dependencies.

> [!note] Fat JAR
> A **fat JAR** includes all the necessary dependencies inside the JAR file itself, which makes the archive bigger than usual.
> - using third party libraries can cause this.

## 3.5 Code Quality $\textemdash$ Coding Standards
### 3.5a,b Introduction to Coding Standards
Quality of code plays a part in determining some percentage of the final grade for some courses.
- if lousy, it can have a detrimental effect on one's career.
- good quality code has many aspects (correctness, security, reliability, readability, maintainability etc.)

> [!note] Production Code
> **Production code** needs to be of high quality, since the world is becoming increasingly dependent on software and poor quality code is intolerable.

> [!note] Coding Standard
> A **coding standard** aims to make the entire codebase look like it was *written by one person* and involves following a consistent style.
> - specific to one programming language
> - defines guidelines like locations of braces, indentation, spaces and naming styles (capitalizations).
> - we should just follow coding standards.

IDEs can help to **enforce only some parts** of a *coding standard* (i.e. indentation rules) and the rest need to be configured manually.

There can be **concrete** (black and white) and **subjective** (opinion based) examples, since many rules are subject to interpretation.
- keep an *open mind* when it comes to subjective matters like code quality and the rules to conform to.
- be aware of other opinions of how code can be styled, but learn to follow the standards
#### AI and Coding Standards
AI changes who applies a coding standard.
- applying the rules **by hand** matters **less** now (since it can be automated)
- **consistency matters more**, since an agent takes cues from code already existing in the codebase $\implies$ tidy codebase always stays tidy.
- tools can check the form of the code, but not the sense of it (i.e. linter can flag cases with no `camelCase` but cannot tell why the variable name is misleading).
- still need to know the coding standard and good hygiene practices because we accept the code.
$$
\begin{align}
\\
\end{align}
$$
## 3.6 Developer Testing
> [!note] Developer Testing
> **Developer Testing** is testing done by developers themselves.
> - a way for developers to avoid having bugs in programs.
> - quality assessors are also responsible for testing after developers conduct the necessary testing.

Required because delaying testing until the full product is complete:
- makes **locating test case failures difficult** due to large search space $\textemdash$ failures could be due to multiple inter-related bugs
- may require **major reworks to fix bugs**, especially if the bug originated from the design or requirements specifications
- one bug may **hide other underlying bugs**
- may result in the **delivery of the project being delayed** if too many bugs found during testing

> [!warning] Remark: importance of early testing
> The earlier a bug is found, the easier and cheaper it is to fix. And so early testing of software should be done by developers themselves.
> 	![importance-early-testing|300](../assets/importance-early-testing.png)
> 
> When a bug is found during deployment, the line of code is logged and traced back to the developer who wrote the code (using git blame).

> [!success] Pros of developer testing
> - Can be done **early** (the earlier we find a bug, the cheaper it is to fix).
> - Can be done at **lower levels**, i.e. at the operation and class levels (testers usually test the system at the UI level).
> - It is possible to do **more thorough testing** because developers know the expected external behaviour as well as the internal structure of the component (i.e. white-box testing).
> 	 - developer works with a small amount of code, so less workload compared to QA engineer on this front
> - It forces developers to **take responsibility for their own work**, as they cannot claim that "testing is the job of the testers/QA engineers".

> [!fail] Cons of developer testing
> - A developer may subconsciously only **test situations** that they **know to work** (i.e., test it too 'gently').
> - A developer may be **blind to their own mistakes** (if they did not consider a certain combination of inputs while writing the code, it is possible for them to miss it again during testing).
> - A developer may have **misunderstood what the SUT is supposed to do** in the first place $\implies$ validation failure.
> - A developer may **lack testing expertise.**

## 3.7 Unit Testing
> [!note] Unit Testing
> **Unit testing** refers to testing smaller units of the application, such as methods, classes and subsystems to ensure that each piece *works correctly*.
- implemented as classes with test methods with the **`@Test` annotation**.
### 3.7a Test Drivers
> [!note] Test Driver
> A **test driver** is the code that drives the software under test (SUT) for the purpose of testing (i.e. invokes SUT with inputs and verifying the output behaviour is as expected).
> 

**Example: `PayrollTest` drives the `Payroll` class**
```java
public class PayrollTest {
    public static void main(String[] args) throws Exception {

        // test setup
        Payroll p = new Payroll();

        // test case 1
        p.setEmployees(new String[]{"E001", "E002"});
        // automatically verify the response
        if (p.totalSalary() != 6400) {
            throw new Error("case 1 failed ");
        }

        // test case 2
        p.setEmployees(new String[]{"E001"});
        if (p.totalSalary() != 2300) {
            throw new Error("case 2 failed ");
        }

        // more tests...

        System.out.println("All tests passed");
    }
}
```

### 3.7b,c Test Automation Tools
JUnit is a tool created for the automated testing of Java programs.
- use the **`@Test` annotation** to mark the function as a test case
- create instance then use `assertEquals()` method to test expected behaviour.

```java
	@Test
    public void testTotalSalary() {
        Payroll p = new Payroll();

        // test case 1
        p.setEmployees(new String[]{"E001", "E002"});
        assertEquals(6400, p.totalSalary());

        // test case 2
        p.setEmployees(new String[]{"E001"});
        assertEquals(2300, p.totalSalary());

        // more tests...
    }
```


$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!tip] Unit Testing
> **Unit testing** involves testing individual units like *classes, methods and subsystems* to ensure each piece works correctly.
> - for OOP code, common to write **$\ge 1$ unit tests** for *each `public` method* of a class.
> - meant to prove to oneself and other stakeholders (i.e. users/senior devs etc.) that one's code actually works $\implies$ verification step.

```java
class Foo {
    String read() {
        // ...
    }
    
    void write(String input) {
        // ...
    }
    
}

class FooTest {
    
    @Test
    void read() {
        // a unit test for Foo#read() method
    }
    
    @Test
    void write_emptyInput_exceptionThrown() {
        // a unit test for Foo#write(String) method
    }  
    
    @Test
    void write_normalInput_writtenCorrectly() {
        // another unit test for Foo#write(String) method
    }
}
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### 3.7d JUnit Basics
[Using JUnit](https://se-education.org/guides/tutorials/junit.html)

**Class under test: `IntPair`**
```java
public class IntPair {
    int first;
    int second;

    public IntPair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    /**
     * Returns the result of applying integer division first/second.
     * @throws Exception if second is 0.
     */
    public int intDivision() throws Exception {
        if (second == 0) {
            throw new Exception("Divisor is zero");
        }
        return first / second;
    }

    @Override
    public String toString() {
        return first + "," + second;
    }
}
```

**Sample test class**: `IntPairTest`
```java
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class IntPairTest {

    @Test
    public void intDivision_nonZeroDivisor_success() throws Exception {
        // both normal and int division give 2
        assertEquals(2, new IntPair(4, 2).intDivision());

        // normal division gives 1.9 but int division should give 1
        assertEquals(1, new IntPair(19, 10).intDivision());

        // dividend is zero but divisor is not
        assertEquals(0, new IntPair(0, 5).intDivision());
    }

    @Test
    public void intDivision_zeroDivisor_exceptionThrown() {
        try {
            assertEquals(0, new IntPair(1, 0).intDivision());
            fail(); // the test should not reach this line
        } catch (Exception e) {
            assertEquals("Divisor is zero", e.getMessage());
        }
    }

    @Test
    public void testStringConversion() {
        assertEquals("4,7", new IntPair(4, 7).toString());
    }
}
```

⚠️ The example above omits the `(0, 0)` case: `intDivision()` should also throw `Exception` when both the dividend and divisor are zero.
##### Setup, teardown and exception assertions
`@BeforeEach` runs **before** each test method, and `@AfterEach` runs **after** each one. Use them to create or reset *shared fixtures* and to clean up resources.

`assertThrows()` is the modern JUnit 5 way to verify that code throws an exception, replacing `try`-`catch` blocks.

```java
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class IntPairTest {
    private IntPair pair;

    @BeforeEach
    void setUp() {
        pair = new IntPair(4, 2);
    }

    @AfterEach
    void tearDown() {
        pair = null;
    }

    @Test
    void intDivision_nonZeroDivisor_success() throws Exception {
        assertEquals(2, pair.intDivision());
        assertEquals(1, new IntPair(19, 10).intDivision());
        assertEquals(0, new IntPair(0, 5).intDivision());
    }

    @Test
    void intDivision_zeroDivisor_exceptionThrown() {
        Exception e = assertThrows(Exception.class,
                () -> new IntPair(1, 0).intDivision());
        assertEquals("Divisor is zero", e.getMessage());
    }
}
```

##### Guidelines when writing tests
1. each test method is marked with a `@Test` annotation

2. Tests use JUnit's **`assertEquals(expected, actual)`** to compare the ***expected vs actual output***. If they don't match, then the test will fail.
	- can use other methods provided like `assertNull()`, `assertNotNull()`, `assertTrue()` and `assertFalse()`

3. Need to follow the coding standards when naming tests, i.e. `<featureUnderTest>_<testScenario>_<expectedBehavior>()`

4. use JUnit 5's `assertThrows()` to verify that code throws the correct exception.
##### What to test for?
We want to catch bugs in the code.
- test using inputs that can **trigger a potentially buggy path** in the code.
- write tests that will **fail** if a new developer introduces a new bug (i.e. regression testing).

$$
\begin{align}
\\\\\\\\\\\\\\
\end{align}
$$
### 3.7e Stubs
> [!tip] Motivation for Stubs
> A proper unit test requires the unit to be tested in isolation such that bugs in dependencies cannot influence the test.
> - use test doubles to shield the unit being tested from classes they depend on and external 3rd party libraries.
> 
> **Stubs** can be used to isolate the SUT from its dependencies.

> [!note] Stubs
> A **stub** (*is a type of test double*) that has the same interface as the component it replaces but it has an implementation so *simple that it is unlikely to have bugs*.
> 
> The *stub* **mimics** the responses of the component for a limited set of predefined inputs (and does not respond to others), which are hard-coded in the stub rather than computed or retrieved from elsewhere.

**Stub Example**
- Using `DatabaseStorage` <i>makes the test **impure**</i> as it has **side effects** (i.e. it throws exceptions), the SUT is <u>not isolated from its dependencies</u>, and bugs in `DatabaseStorage` can affect the result.
```java
class DatabaseStorage implements Storage {

    @Override
    public String getName(int index) {
        return readValueFromDatabase(index);
    }

    private String readValueFromDatabase(int index) {
        // retrieve name from the database
    }
}
```

- `StorageStub` has the same interface (i.e. `Storage`) as `DatabaseStorage`
- preconfigured with a hard-coded response for certain method calls
```java
class StorageStub implements Storage {

    @Override
    public String getName(int index) {
        if (index == 5) {
            return "Adam";
        } else {
            throw new UnsupportedOperationException();
        }
    }
}
```