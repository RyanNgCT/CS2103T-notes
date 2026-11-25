## 2.1 SDLC Models
### 2.1a Introduction to SDLC Process Models
We can follow different process models in software development.
> [!note] Code-and-fix
> **Code-and-fix** is the process of building software by coding and then keep fixing what breaks, without explicit stages.
> - no overhead, works well for small program by one person and in a short period

> [!warning] Remark
> Code-and-fix ***stops working*** when software dev team grows since there is:
> - no way to tell the progress of the work $\implies$ cannot effectively divide the work.
> - no record of decisions being made $\implies$ cannot divide work without developers writing over each other.

> [!note] Software Development Lifecycle (SDLC)
> The **SDLC** consists of different stages such as requirements, analysis, design, implementation and testing.
> 
> There are several software development lifecycle models (a.k.a. ***software process models***) that describe the different ways to go through the SDLC.
> - process models can be thought of as a roadmap for development $\textemdash$ relating to development stages, outcomes and interrelations of stages.

Lifecycle activities can include deployment, operations and maintenance of the software.
- require effort to operate, keep working and improved

Software process models differ in how the stages are named

User feedback and defect reporting go back into the development process (where the project spends the most time).
### 2.1b Sequential / Waterfall model
> [!note] Waterfall model
> The **waterfall model** (a.k.a. sequential model) views software development as a linear process where the project progresses through stages *in order*.
> - drawn to look like a waterfall flowing downwards
> - the model is divided into ***sequential phases***
> 
> 	![waterfall-model|450](../assets/SDLC-waterfall-model.png)


$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
> [!example] Properties of waterfall model
> 1. After a stage is complete, it produces artifacts that flow into the next stage
> 	- i.e. requirements stage produces comprehensive requirements list for use in the design stage
> 	 ![sequential-model-analogy|300](../assets/sequential-model-analogy.png)
> <br>
> 2. Strict sequential model <u>moves only in the forward direction</u> ($\not\exists$ any backtracking and every stage is **complete** before the next is started)
> 	- i.e. no provisions for revising the requirements at a later stage.
> 	- in reality, the strict model is often relaxed to allow stages to work back to their predecessor
> <br>
> 3. Works well for a project solving a **well-understood problem** $\textemdash$ requirements remain relatively stable with effort required estimated accurately.
> 	- each stage has a well defined and measurable outcome $\textemdash$ easy to track and transparency is present (know exactly about current state)
> 	- progress within a long stage, where overruns are common is harder to see

> [!fail] Disadvantages of waterfall model
> 1. Real-world projects have problems which are *not always well-understood* (at the beginning)
> 	- users cannot state requirements accurately if they have not used a similar product previously
> <br>
> 2. **Feedback arrives late**: output of each stage is checked by the stage directly succeeding it. Integration and contact with actual users are delayed to near the end.
> 	- Mistakes made while gathering requirements or designing surfaces at points where reverting or amending the solution is the most costly
> <br>
>  3. Vulnerable to **budget or deadlines overruns**; **cutting down on certain later stages** of the project like testing.
>      - higher risk of overrunning deadlines or non-delivery
>      - due to underestimating efforts or unanticipated problems
><br>
>4. Risk that we **may not have a product** at all if there is a hard deadline.
>	- unlike iterative where we can have intermediate products.

Sequential model is *preferred* for a beginner Software Engineering course, but we still need to learn the **iterative model** as it is also used (i.e. during internships).
### 2.1c Iterative model
> [!note] Iterative Model
> The **iterative model** advocates *producing software* through *several iterations*, consisting of some or all of the stages of the SDLC, from requirements gathering to deployment.
> 
> ![SDLC-iterative-model|500](../assets/SDLC-iterative-model.png)
> 
> Each iteration produces a ***new version of the product*** that builds upon previous versions. We can use outputs from each iteration to get feedback. The feedback is then factored into subsequent iterations.
> - *knowledge and learning* (which parts are difficult, how much effort some stage takes) + *feedback* can be useful in subsequent iterations
> - i.e. adjustments on estimates of implementing some functionality; removal or tweaking of unpopular features in the current iteration
#### Differences between Sequential and Iterative
|                         | Sequential                                                                                                                       | Iterative                                                                                                                                                                                                                                                                               |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Division of project by: | *==Activity:==* stages are discrete (i.e. `requirements` or `testing`) and end when activity is fully complete for full product. | *==Bounded cycles:==* iteration runs through several activities that ends in a result the team can learn from.<br><br>Each iteration is usually **slice of functionality**, or may instead target a particular component, risky assumption or level of completeness across the product. |
#### Iterative Approaches
| Breadth-first                                                                                                                                                                                                                                                                                    | Depth-first                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| A little progress across everything                                                                                                                                                                                                                                                              | Substantial progress in certain areas                                                                                                                                                                                                                 |
| Evolves all major components and all functionality areas concurrently to produce a **working product** at the end of each iteration.<br><br>Each subsequent iteration becomes closer and closer to the actual final product.<br><br>At every stage, we have the flexibility to change direction. | Creating certain components or functionality areas (i.e. build a while, then the chassis etc.).  Each iteration ***may not*** always produce working products, but rather a **complete component**.<br><br>We keep adding to the existing components. |
| ![iterative-breadth-first-approach\|500](../assets/iterative-breadth-first-approach.png)                                                                                                                                                                                                         | ![iterative-depth-first-approach\|350](../assets/iterative-depth-first-approach.png)                                                                                                                                                                  |
#### Iterating vs Incrementing
Most projects do both iterating and incrementing in what is an *iterative and incremental* approach.

| Iterating                                                     | Incrementing                    |
| ------------------------------------------------------------- | ------------------------------- |
| reworking something that already exists (because of feedback) | adding to something that exists |
> [!note] Increment
> An **increment** is a *usable improvement or addition* to the existing product, rather than "whatever code changed during the iteration". It is what an iteration delivers.
> 
> | Iteration                                                    | Increment                    |
| ------------------------------------------------------------- | ------------------------------- |
| development cycle or process | usable product improvement outputted from the iteration |

An iteration should ***produce evidence*** that helps the team learn and make a decision. 

#### Metrics
Before starting, define **how success will be measured** (i.e. a test or user demo to be passed, conditions to be met) and **what decision the result will inform**.
- ==🟠breadth-first iteration:== deliver fully playable version early
	- primitive functionalities (rudimentary UI, fixed board size and limited layouts or options) included with initial playable version
	- functionality and components to be improved in later iterations

- ==🟠depth-first iteration:== full UI without game logic or just the logic for a specific functionality
	- neither is a playable version but can be used to collect early feedback
	- feedback guides the development of future iterations

$$
\begin{align}
\\\\\\
\end{align}
$$
> [!tip] Tips
> - Projects can use a mixture of breadth-first and depth-first iterations; it is up to us to order them.
> - Using iterations allows us to find mistakes early where the costs of changing course are still low. Ordering iterations by the risk of making costly course-changing decisions follows the **spiral model**.
> - deciding what to build and confirming the correctness of solutions have not become cheaper because of AI advancements $\implies$ there is still high value about being precise about what we want

> [!success] Advantage of iterative model
> - risk of **overrunning** the deadline is **lower** as compared with sequential model

> [!fail] Disadvantages of iterative model
> - **higher wastage and overhead** for intermediate efforts, not very efficient. Breadth-first approach is the model with the most wastage (we throw everything away)

Iterative approach is better suited for projects with ***fuzzy and evolving requirements***, unlike the Waterfall approach.

> [!warning] Remark: use of models in industry
> Both process models are used in industry
> - first version built using sequential approach, then subsequent versions can be built using the iterative approach
> - there is no single model that is always better; the answer is that **it depends**.
### 2.1d Greenfield vs Brownfield
**Greenfield** (`iP`) is building a new system from the ground up.
- iterative breadth-first chatbot application. Slowly add features, working at all stages
- even though code was given for `iP` to give structure, in spirit, it is a Greenfield project.

**Brownfield** (`tP`) is building on an existing system, but it is harder since it has a steeper learning curve.
- iterative *breadth-first* as well
- start with existing codebase Address Book Level 3 (AB3) then we improve that code iteratively

Iterative approach requires ***more prior knowledge***.
- each topic is taught iteratively rather than at one shot.

Iterative approach is harder to manage in general.
## 2.2 Getting started with GitHub

### T2L1: Remote Repositories
> [!note] Remote Repository
> A **remote repository** is hosted on a remote computer such that other computers can also access it. Use cases include:
> - backup of local repo
> - intermediary repo to work on same files from multiple computers
> - sharing of revision history of the codebase amongst different members
>   
>  One can setup the remote repo on one's server or use a remote hosting service like GitHub.

Enables us to create a backup of the repository on Git servers and enables both repos to be in sync.

$$
\begin{align}
\\
\end{align}
$$
### T2L2: Preparing to use GitHub
> [!note] GitHub
> **GitHub** is a web-based service that hosts Git repositories and adds collaboration features on top of Git.
> - used to access additional features like shared access to repositories, issue tracking, code reviews and permission controls
> - widely used for open-source software (OSS) and closed source software projects
#### Ownership of Repositories
Can be either owned by:
- **GitHub user account** (i.e. individual user) $\textemdash$ created when users sign up for GitHub. Includes username, profile page and personal settings.
	- creating and contributing to repos, managing collaboration settings for repos that one owns
	- must have their own user account, even if they are added to an organisation (see below)

- **GitHub organization** (or org) $\textemdash$ shared account used by a group or open source project.
	- own and manage access to repos through teams, roles and permissions
	- useful when managing repos with shared ownership or when working at scale.

### T2L3: Creating a repo on GitHub
We can create a new remote repository based on an existing local repository such that the local version would be "backed up" in the cloud.

The other parts of this section are practical work (i.e. trying to create an empty remote repository without a `README` file).

### T2L4: Linking a local repo with a remote repo
Linking the local repo to the remote one on GitHub is the second step of backing it up.
- a local repo can sync with a remote repo on a service like GitHub

> [!note] Git Remote
> A **Git remote** is a reference to a repository hosted elsewhere, usually on a server such as GitHub, GitLab or BitBucket.
> - allows local Git repo to communicate with its remote copy (i.e. upload local commits that are missing in the remote copy).
> - it is a pointer to the remote repo and not the remote repo itself.

#### Authentication
By adding a remote, we provide the local repo with details required to communicate with the remote repo (i.e. location and name for the remote repo). We can do so in two ways:
- HTTPS
```bash
https://github.com/username/repo-name.git
```
- SSH
```bash
git@github.com:username/repo-name.git
```

$$
\begin{align}
\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!warning] Remark: Remotes
> A single Git repo can have ***multiple remotes***. We just need to specify different **names** and **locations** (usually in the form of URLs) to uniquely identify each of the remotes.
>
> Adding a remote essentially allows us to communicate with new remote repositories.
>
> We can add remotes using the command: `git remote add <remote-name> https://github.com/<owner>/<remote-repo>.git`.
> ```bash
> git remote add origin https://github.com/user/repo.git
> git remote add upstream https://github.com/org/repo.git
> ```
>
> When using SSH, we instead use: `git remote add <remote-name> git@github.com:<owner>/<remote-repo>.git`.

> [!tip] *Optional:* Other Git Remote Commands
> 1. Changing remote URL, use: `git remote set-url <remote-name> <new-url>`
> 	```bash
> 	git remote set-url origin https://github.com/user/repo.git
> 	```
> <br>
> 2. Renaming a remote, use: `git remote rename <old-name> <new-name>`
> 	```bash
> 	git remote rename origin upstream
> 	```
> <br>
> 3. Delete a remote using: `git remote remove <remote-name>`
> 	```bash
> 	git remote remove origin
> 	```
> <br>
> 4. Check current remotes and URLs, use: `git remote -v`

### T2L5: Updating the remote repo
Pushing local commits to a branch in a remote repo is the third step of backing it up.

> [!note] Git push
> **Git push** allows us to send commits and update a branch in a remote repository. It only pushes **recorded Git history**, so unstaged changes and untracked files are not sent.
> - pushing is done one branch at a time.
#### Requirements for pushing
- write access to the remote repository
- a branch being specified, since pushing is performed on a per-branch basis
#### Configuring Git
Able to configure Git to **remember** which remote corresponds to which local branch that pushing should occur (don't have to respecify subsequently).
- i.e. configure local `main` branch to use `main` on the remote `origin` as its corresponding branch (i.e. `main` $\rightarrow$ `main`)

> [!note] Remote-tracking branch
> A **remote-tracking branch** represents the last known state of a corresponding branch in a remote repository. An example is *`origin/main`*.

| Refs on local only                                                   | Refs after connecting to remote (and no changes)                                                                                                                                                                                                                                      |
| -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ![revision-graph-sample\|150](../assets/revision-graph-sample.png)   | ![revision-graph-w-remote\|260](../assets/revision-graph-w-remote.png)                                                                                                                                                                                                                |
| Only have `main` (latest commit) and `HEAD` (curr branch) refs here. | *`origin/main`* is a local reference (like a bookmark) to the latest known state of the remote `main` branch<br>- *`origin/main`* is stored in `.git/refs/remotes/origin/main`<br>- latest known state is based on either latest `fetch` or `pull` action or successful `push` action |

We can push our code using the command: `git push -u <remote-name> <branch-name>`. 
- `-u` is short for `--set-upstream` such that `origin/main` is the **upstream branch** of the local branch being pushed in question. Set upstream only required once per local branch.

For example:
```bash
git push -u origin main
```

Then the git log output will look as follows:
```bash
git log --oneline --graph
* c879923 (HEAD -> main, origin/main) Add colours.txt, shapes.txt
* cdf7b3f Insert figs into fruits.txt
* 71daf0e Add fruits.txt
```
##### New commit / updates
After a new commit is made, a new commit `C4` is added, with both *`main`* and *`HEAD`* moving to point to it. However, *`origin/main`* remains at `C3` (since remote has not been updated, i.e. remote `origin` is one commit behind local `main` branch).

| Before Commit                                                          | After Commit                                                                                     |
| ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| ![revision-graph-w-remote\|300](../assets/revision-graph-w-remote.png) | ![revision-graph-after-commit-w-remote\|180](../assets/revision-graph-after-commit-w-remote.png) |
##### Sample Exercise
Notice how *`origin/main`* remains at the 3rd commit, similar to the above.
```bash
echo "Elderberries" >> fruits.txt
git commit -am "Update fruits list"    # stages and commits TRACKED files
...
git log --oneline --graph
* 6c10742 (HEAD -> main) Update fruits.txt
* c879923 (origin/main) Add colours.txt, shapes.txt
* cdf7b3f Insert figs into fruits.txt
* 71daf0e Add fruits.txt
```

Commits can be pushed using any of the following shorthands:
- **`git push origin`**: git will push the current branch (i.e. `main`) to remote `origin`
- **`git push`:** allowed because of the tracking setup earlier.

Resultant graph will have *`main`, `HEAD`* and *`origin/main`* on `C4` **after pushing** the new commit.

> [!warning] Remark: pushing from one repo to another
> When pushing to an existing remote branch, your local history should **build on the remote branch’s current history**. If the repositories have unrelated histories, Git will normally reject the push.

> [!tip] Pushing to multiple repos
> One can push to multiple repos, as long as the target repos and one's local repo have the same shared history.
> 1. Add the GitHub repo URL as a remote with a unique name
> 2. Push to the target repo (remember to select the correct remote name when pushing)
### T2L6: Omitting files from Revision Control
> [!note] `.gitignore`
> **`.gitignore`** is a *repo-specific file ignore list*. We can specify which files that Git should ignore when deciding what to track. In this way, Git will simply not stage these files that are not suited for revision control or files that you want to avoid accidentally committing.
> - stored in the root of the repo folder (should not be contained within subfolders)

#### The `.gitignore` file
> [!example]  Properties of `.gitignore`
> 1. `.gitignore` can either be tracked or ignored
> 	- add it to revision control, per committing any other file $\textemdash$ can track `.gitignore` changes over time.
> 	- ignore it by simply adding its name to the `.gitignore` file itself.
> <br>
> 2. supports file patterns to prevent or allow Git from tracking stuff
> 	- **blank lines** are **ignored**
> 	- **comments** begin with `#`
> 	- **wildcards:** 
> 		- `*` (match any character besides one forward slash `/`), 
> 		- `**` (match any number of characters including `/`), 
> 		- `?` (match a single character), 
> 		- `[<pattern>]` (matches a specified character pattern)
> 	- **directories**: 
> 		- `logs/` (add trailing forward slash to match directories)
> 		- patterns starting with `/` are relative to location of `.gitignore` $\implies$ relative pathing
> 	- **negations:** use of `!` to re-include something that was previously ignored, i.e. `*.log\n!important.log` means ignore all log files besides the "important" log file.
> <br>
> 3. is a hidden file that is not shown usually. Need to enable hidden files to locate it.


> [!warning] Tip: recommended files to omit from version control
> 1. Binary **build files** (i.e. `*.class`, `*.jar`, `*.exe`) $\textemdash$ can be generated again by compiling, RCS is not optimized for binary files
> 2. **Temporary** files (i.e. logs when testing product)
> 3. **Local files** (i.e. local `.idea` settings)
> 4. **Auto-fetched files** by build tools and package managers
> 5. **Sensitive content**

$$
\begin{align}
\\\\
\end{align}
$$
> [!tip] Optional: Ignoring previously tracked files
> Adding a file to `.gitignore` is **not enough** if the file was already tracked in previous commits. We need to do the following steps:
> 1. Untrack the file, i.e. remove from staging area and stop tracking in future using `git rm --cached <file>`
> 2. Add it to `.gitignore` as usual.
>    

### T3L1: Duplicating a remote repo on the Cloud
> [!note] Fork
> GitHub allows one to create a remote copy of another repo through the process of **forking**.
> 
> A **fork** is a copy of a remote repository (owned by another user or organization in one's space) created *on the same hosting service* and on one's own account
> - allows one to create a new remote and then local repo with full access to it (including `push` rights).
> - useful when we want to experiment with a repo but don't have write permissions to the original.
> - forking is not only a feature of GitHub, but also provided by other hosted Git services.

> [!warning] Remark: Forking
> We are not allowed to fork the same repo **more than once**, based on the same definition. We will need to delete previous forks as such.

### T3L2: Create a local copy of a repo
> [!note] Clone
> We can **clone** a repository to create a local copy of it on our computer. A normal clone *downloads the repo history* and *populates the working directory with files from the latest commit of the default branch*, providing us with a local working copy.
> 
> Cloning a repo automatically **creates a remote named `origin`**, which points to the remote repository.
> - cloned repo is only aware of one's forked remote and not the original (but we can add this as a second remote).

> [!example] Cloning Conventions
> Here are some conventions when cloning repos:
> 1. `origin` $\textemdash$ repo which we **clone from** is usually named `origin`, which is *set by Git automatically* (but can be changed to something else).
> 2. `upstream` $\textemdash$ refers to the repo that we **forked from**. This repo is added as a second remote named `upstream` and is a convention chosen by developers (i.e. not set by Git).

$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
> [!note] Upstream
> Separate from remote names, `upstream` can  describe the *relationship between an original repo and its duplicates*.
> 
> The original repository is an `upstream` of a new repository **created by cloning or forking** it.
> 
> ![upstream-diagram|360](../assets/upstream-diagram.png)
> - fork $R1$ to create $R2$, then clone $R2$ to create $R3$ (local on computer), then:
> 	- $R1$ is upstream of $R2$
> 	- $R1$ and $R2$ are upstream of $R3$

Clone remote repo into a specifically named folder with the following syntax
```bash
git clone <url>.git <name-of-folder>
```

We can add a remote after cloning using the `git remote add <remote-name> <url>`.
### T3L3: Downloading data into a local repo
Pulling new commits allows us to retrieve changes in the remote repo down to the local repo.

> [!note] Fetch and Merge
> There are two steps in bringing changes from a remote repository down into a local repository.
> - **`fetch`** is the act of downloading the latest changes from the remote, but **without** applying them into one's current branch. 
> 	- `fetch` updates metadata in the local repo so that Git knows what has changed in the remote repo (i.e. remote tracking branches), but one's local branch remains untouched.
> <br>
> - **`merge`** incorporates the fetched changes into one's local branch. It combines the local branch with changes from the corresponding branch in the remote repo.

To fetch changes (i.e. update remote metadata locally), we run the `fetch` command.
- will create **new remote-tracking branch** locally *if* fetching from a **new remote**.
```bash
git fetch <remote-name>
```

After fetching the changes, we can use the `git status` command to verify that the local repo is behind the remote and then merge in the remote branch.
- `git status` only reports that we are behind if upstream tracking has been set up using `git push -u`
```bash
git status     # shows that we are x number of commits behind
...            # some more actions
git merge <remote-name>/<branch-name>   # assuming no new local commits
```
We can then verify all the changes have been retrieved with `git status`
```bash
git status
On branch main
Your branch is up to date with 'origin/main'.
```
#### Pulling
> [!note] Pull
> **`pull`** is a shortcut combining **`fetch` and `merge`** as it downloads the latest changes from the remote and immediately merges them into the current branch.
> - usually used in practice instead of doing `fetch` and `merge` separately.
> - able to configure how `pull` behaves aside from the default behaviour mentioned above.

We can use the `pull` command in the following ways:
```bash
git pull <remote-name> <branch-name>

# or

git pull
```

#### Pulling from multiple remote repos*
One is able to pull from multiple remote repos as long as they have a shared history.
- use case when we previously forked a repo and would like to bring upstream changes made by the other author downstream to both
	- fork on GitHub (remote) and
	- local repository

> [!example] Steps for pulling from multiple remotes
> 1. Add the GitHub repo URL as repo with a suitable name using `git remote add <remote-name> <url>`
> 2. Pull (or fetch) from that remote by selecting it (i.e. `git pull <remote-name> <branch-name>`).
#### Fork Syncing

> [!tip] Fork Syncing steps
> The following describes the steps required to sync the fork, i.e. to pull from upstream + update remote repo.
>  1. *Optional:* Fetch from upstream (to check if behind)
> ```bash
> git fetch <upstream-name>
> ```
> 2. Pull changes from upstream repo
> ```bash
> git pull <upstream-name> <branch-name>
> ```
> 3. Push to remote fork
> ```bash
> git push <remote-name> <branch-name>
> ```

Can also be done using GitHub's **sync fork feature** (provided by GitHub and not Git).
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
### T3L3a: Distributed vs Centralized Revision Control
Revision control can follow one of two models $\textemdash$ centralized or distributed.
- Git is a distributed revision control system since it maintains multiple copies of a repository.

> [!note] Centralized RCS
> **Centralized RCS** uses a single central server-hosted repository shared by the team.
> - devs check out **working copy**, make local changes and commit directly to the central repository.
> - devs **don't have a copy of the entire repo history**, only a working copy of the files.
> - implemented by older RCS tools like CVS, Subversion and Perforce
>   
>   ![centralized-rcs|300](../assets/centralized-rcs.png)

> [!success] Advantage of Centralized RCS
> **Single source of truth**.

> [!fail] Disadvantage of Centralized RCS
> Central server is a **single point of failure**. Commits and history queries beyond the local copy are blocked if it is down.

> [!note] Distributed RCS
> **Distributed RCS** (or *decentralized RCS*) allows multiple remote and local repositories to work together. The workflows will vary by team.
> - i.e. each team member has their own remote repo + local repo
> - implemented by Git and Mercurial RCS
> 
> ![distributed-rcs|300](../assets/distributed-rcs.png)

> [!success] Advantages of Distributed RCS
> - enables **offline work**, fast local operations and more flexible workflows
> - supports **multiple integration points** (i.e. forks or alternative remotes) and use of checksums to ensure integrity.

> [!fail] Disadvantages of Distributed RCS
> - more conceptual complexity (multiple repos, remotes and sync patterns)
> - requirement to establish conventions for authoritative integration flow

## 2.3 Doing more with Revision History
### T4L1: Examining a commit
When we look at a commit, what we typically see is a diff of the changes made when compared with the previous commit (as revealed by tools used for commit examination, as these changes are the most informative).
- changes shown in a commit are calculated dynamically based on the differences between the target commit and its parent, since Git stores full snapshots of the working directory.

However, the commit can contain other changes.
#### Space Optimization
Git uses space efficiently by:
- ==🟡**reusing unchanged data:**== if file is unchanged since previous commit, the new commit simply points to the already stored version of the file instead of making a copy $\implies$ only newly tracked or modified files take up extra space
- ==🟡**compression:**== Git compresses all data and files using the `zlib` algorithm $\implies$ all objects stored take up less disk space than they would uncompressed.
#### SHA and diffing
We can address a specific commit using:
1. its **SHA value** or the first few characters of the hash (or **partial SHA**).
2. any **ref that points to it** (i.e. `HEAD`, `main`, `origin/main` etc.)
3. We can also use the **commit's relative reference offsets**, i.e. *`<ref>~<n>` notation* to address a commit that is positioned $n$ commits before the reference `<ref>`.
	- `HEAD~` $=$ `HEAD~1` $=1$  commit before `HEAD`
	- `HEAD~~` $=$ `HEAD~2` $=2$ commits before `HEAD`
		![commit-relative-offsets|440](../assets/commit-relative-offsets.png)

> [!note] Git diff
> Git uses the `diff` format to show file changes in a commit, containing metadata about the commits.
> 
> A Git diff consists of multiple file diffs (one diff per changed file). Each file diff can contain one or more hunks which are localized groups of changes within the file (i.e. line additions, deletions and unchanged lines)
##### Example of hunk changes

| Hunk Header         | Description                                                                                                       |
| ------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `@@ -20,2 +20,3 @@` | Hunk header showing that lines 20-21 in the old file were compared with lines 20-22 in the new file.              |
| `@@ -0,0 +1 @@`     | Hunk header, which says: "0 lines in the old file were replaced with 1 line in the new file, starting at line 1." |

#### `git show`
We can use `git show` to view specific details of commits (defaults to the latest)
```bash
git show <commit-SHA>

git show HEAD~2   # show two commits before HEAD
```
$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
### T4L2: Tagging Commits
> [!note] Tagging Commits
> We can tag commits with custom names to make them easy to reference later on.
> - useful for **marking specific commits** like releases or key milestones
> - can use tags as a reference instead of SHA hashes
> - unlike refs, tags don't move automatically as new commits are made.
>   
>   | Before Commit                                                          | After Commit                                                                                     |
| ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| ![tag-before-commit\|250](../assets/tag-before-commit.png) | ![tag-after-commit\|210](../assets/tag-after-commit.png) |
#### Tag Types
1. **Lightweight tag** $\textemdash$ ref that points directly to a commit, like a branch that does not move
	- preferred for informal purposes (i.e. way for self to reference a commit)

2. **Annotated tag** $\textemdash$ Git object storing a reference to a commit together with metadata like tagger's name, date and a message.
	- generally the preferred option for versioning and public releases

#### Adding tags
**Lightweight tag**
Add a lightweight tag for the most recent commit with:
```bash
git tag <tag-name>
```

Or for a specific commit, use `git tag <tag-name> [reference]`
```bash
git tag <tag-name> HEAD~1
git tag <tag-name> <SHA-value>
```

Verify the tag has been added using:
```bash
git tag  # shows all tags

# or

git log --oneline --decorate --graph --all  # use the gloga alias
```

Then use  `git show <tag-name>` to show the commit referred to by the tag.

**Annotated tag**
Add an annotated tag using: `git tag -a <tag-name> <reference> -m <message>`.
- `-a` indicates an annotated tag is to be added.
```bash
git tag -a v0.9 HEAD~2 -m "First beta release"
```

Again we can use `git show <tag-name>` to ***show the details*** of the commit.

#### Moving or Deleting tags
We can delete tags with the `-d` flag as follows:
```bash
git tag -d <tag-name>
```

To move a tag, delete the existing tag and recreate it pointing to the desired commit with `git tag <tag-name> [reference]`.

> [!warning] Remark: Tags vs Commit Messages
> Tags **differ** from commit messages, in both purpose and form. A commit message is a description of the commit that is *part of the commit itself*. Meanwhile, a tag is a short name for a commit used to reference said commit.

#### Pushing tags
Pushing commits to a remote (repository) doesn't push tags automatically.
1. Pushing a specific tag using `git push <remote-name> <tag-name>`
```bash
git push origin v1.0
```

2. Verify the tag's presence using either **GitHub GUI** or the **`ls-remote` command**
```bash
git ls-remote --tags <remote-name>
de97f08164f04ff1910a9ff7df80b110f596b93c        refs/tags/v1.0  # sample output
```

3. Delete a tag from remote using `git push --delete <remote-name> <tag-name>`
```bash
git push --delete origin v1.0
```

4. Pushing all tags to remote repo using `git push <remote-name> --tags`
```bash
git push origin --tags
```

### T4L3: Comparing points of history
We can use Git's `diff` feature to compare changes between two points in the revision history. Some use cases include:
- comparing two commits
- examining staged and unstaged changes
- examining changes to a specific file between two points in version history

#### Comparing two commits
Use the `git diff <commit1> <commit2>` command to compare the two commits.
- can use any other valid way to refer to commits (i.e. SHA, tags, `HEAD~n`)
- can also use the `..` notation to specify the commit range (i.e. `0023cdd..fcd6199`, `HEAD~2..HEAD`).

> [!warning] Remark: directionality of `diff`
> `diff` is directional: `git diff <commit1> <commit2>` shows the changes to get from `<commit1>` to `<commit2>`. If we swap this around, the lines previously shown as added will now be shown as deleted.
> - to see forward history, then the older commit should come first.
> - to see what you will lose by reverting to an older commit, then the newer commit should come first.
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Examining changes in the working directory
Useful when we want to verify that the next commit will include exactly what we want to include.

**Unstaged changes**
```bash
git diff
```

**Staged Changes** (using the `--staged` or `--cached` flag)
```bash
git diff --staged  # or git diff --cached
```

For both **staged and unstaged changes**, use the following:
```bash
git diff HEAD
```
#### Examining changes to a specific file
We can use the `-- <path/to/file>` to narrow down the output to a specific file only.
- `--` tells git that the following argument should be interpreted as a file path.
```bash
git diff -- andy/history.txt          # unstaged changes to andy/history.txt
git diff --staged -- list.txt         # staged changes to list.txt
git diff HEAD~2..HEAD -- list.txt     # changes to list.txt between commits
```
### T4L4: Traversing to a specific commit
Good for determining the moment that an old feature broke / was still working so that we can fix it.

> [!note] Check out
> To view the working directory at a specific point in history, we can **check out** the commit created at that point.

When doing a check out, Git
- **updates the working directory** to match the snapshot in that commit (i.e. overwrites current files).
- **moves the `HEAD` ref** to **that commit** to mark it as the current state being viewed.

| Checkout commit (detached `HEAD`)                                                                                                                                                                                                                                                                                                              | Checkout `<branch-name>` (reattached `HEAD`)                     |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- |
| ![git-detached-HEAD\|450](../assets/git-detached-HEAD.png)                                                                                                                                                                                                                                                                                     | ![git-reattached-head\|575](../assets/git-reattached-head.png)   |
| `HEAD` no longer points to a branch, but directly at the commit being checked out.<br><br>Any commits made in this state can be lost unless there are follow-up actions <br>- i.e. creating branch pointing to commits so $\exists$ a ref pointing to them<br><br>Fine if we just use it to examine state of working directory at said commit. | Reattaches the `HEAD` to the (current) branch being checked out. |
Able to checkout commits with either commit hash, tag or relative offset from `HEAD`.
- replace `<commit>` with the corresponding item.
```bash
git checkout <commit>
```

$$
\begin{align}
\\
\end{align}
$$
We can verify that new commits made after the target are still in the repo using the `--all` and `--date-order` flags.
- `--all`: show commits from all refs, not just those reachable by `HEAD`
- `--date-order`: order commits by commit date and ensure a child commit doesn't appear before its parent (chronological order)
```bash
git log --oneline --decorate --all --date-order
```
#### Uncommitted changes
If there are uncommitted changes, Git only proceeds with the `checkout` action if doing so will not overwrite or remove the changes.

If $\exists$ a new uncommitted file in working directory, Git will perform the following based on the state of the file.
- **unstaged (or untracked) file** $\textemdash$ Git proceeds with checkout and keeps that file (since file does not conflict with staged files in previous commits)
- **staged file** $\textemdash$  Git only proceeds if the checkout will not overwrite or remove this staged version of the uncommitted file.
	- no conflict, no overwrite: proceed
	- conflict, will overwrite: abort checkout

> [!warning] Remark: Key Idea
> `checkout` is allowed as long as Git can switch commits/branches without destroying your uncommitted work.

> [!note] Stashing*
> We can stash uncommitted changes using these commands.
> - `git stash`: stash both staged and unstaged changes
> - `git stash pop`: reapply latest stashed changes

> [!tip] Dealing with uncommitted conflicting changes at checkout
> To proceed with checkout when there are uncommitted conflicting changes, we can either:
> - commit the changes (so $\exists$ a ref)
> - stash the changes (for use later)
> - discard the changes
### T4L5: Rewriting history to start over
> [!note] Reset
> Git **`reset`** moves the tip of the current branch to a specific commit, with the option to adjust staged and unstaged changes to match.
> - effectively rewrites the branch's history by discarding any commits after that specific commit / point.
> - unlike *checkout*, we **rewrite history and start over from a past state** by moving the branch ref to a new location.
>   
>   ![git-reset-diagram|550](../assets/git-reset-diagram.png)
$$
\begin{align}
\\\\\\\\\\\\\\\\\\\\
\end{align}
$$
#### Types of `reset`
| Command                   | `HEAD` / branch  | Staging area (index)    | Working directory       | Result                                                                                            | Use Case                                                                                                                  |
| ------------------------- | ---------------- | ----------------------- | ----------------------- | ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `git reset --soft <ref>`  | Moves to `<ref>` | Unchanged               | Unchanged               | Changes from discarded commits remain staged. Existing staged and unstaged changes are preserved. | To change recent commit message or combine multiple commits.                                                              |
| `git reset --mixed <ref>` | Moves to `<ref>` | Resets to match `<ref>` | Unchanged               | Changes between the working directory and `<ref>` become unstaged.<br><br>No staged changes here. | To unstage changes and make new commits.                                                                                  |
| `git reset --hard <ref>`  | Moves to `<ref>` | Resets to match `<ref>` | Resets to match `<ref>` | Discards tracked staged and unstaged changes.                                                     | Completely discard uncommitted work to start afresh                                                                       |
| `git reset [HEAD]`        | Stays at `HEAD`  | Resets to `HEAD`        | Unchanged               | Equivalent to `git reset --mixed HEAD`; usually unstages staged changes.                          | Unstage all currently staged changes while preserving working-directory changes, so files or hunks can be selected again. |
- **Soft reset** $\textemdash$ moves the cumulative changes from all discarded commits into the staging area. Any *staged and unstaged changes* before the `reset` remain unchanged.
	- as if we did the changes in discarded commits and staged but never committed them.
	- both  staging area and working directory files are unchanged.

```bash
git reset --soft <commit-reference>
```

- **Mixed reset** $\textemdash$ *cumulative changes from discarded commits* and *existing staged changes are moved into the working directory*. All changes become **unstaged** (i.e. $\not\exists$ staged changes).
	- as if we did the changes in the discarded commits, but neither staged nor committed them.
	- resets the index (staging area) but leaves the working directory unchanged.

```bash
git reset --mixed <commit-reference>
```

> [!warning] Remark: no arguments
> Mixed reset is the **default** when we run `git reset` *without arguments*.
> ```bash
> git reset         # equiv to git reset --mixed HEAD
> 
> git reset HEAD~2  # equiv to git reset --mixed HEAD~2
> ```

- **Hard reset**  $\textemdash$ all staged and unstaged changes are discarded. Both the working directory and staging area are aligned with the target commit
	- as if no changes were made after target commit.

```bash
git reset --hard <commit-reference>
```
#### Repository divergence and force push
Resetting history can cause the local repo to **diverge** from its remote counterpart.
- discarding earlier commits + adding new ones causes the local branch to not match the corresponding remote branch $\implies$ have **diverged history**.
- Git will reject attempts to push to a diverged branch using a normal `push` command. We need to **use a `force push`** to **overwrite the remote history** with our local version.

| Command                                   | Behavior                                                              | Risk                                       |
| ----------------------------------------- | --------------------------------------------------------------------- | ------------------------------------------ |
| `git push origin main`                    | Normal push; rejects non-fast-forward updates                         | Safe, but fails after history was reset    |
| `git push --force origin main`            | Overwrites the remote branch                                          | Unsafe; may discard other people’s commits |
| `git push --force-with-lease origin main` | Force-pushes only if the remote branch is still at the expected state | Safer, but still rewrites remote history   |
**Force push command (unsafe):**  `git push --force <remote-name> <branch-name>` or with `-f` flag
- ⚠️ force push is required when we need to **change the history** (i.e. for a squash commit)
```bash
git push -f origin main
```

**Force push command (safer):** `git push --force-with-lease <remote-name> <branch-name>`
- overwrites the remote only if it has not changed since the last fetch (i.e. doesn't have new commits made by teammates).
```bash
git push --force-with-lease origin main
```
#### Resetting the reset: `reflog`
> [!note] `reflog` 
> Reference log or `reflog` tracks the changes of a branch and other references, i.e. `HEAD`.
> - used to look at how `HEAD` has transitioned over time.

We can recover stuff using `reflog`, which tells us where `HEAD` was before.
- git commits are read-only
- orphaned commits are kept for 30 days (using `reflog`)
```bash
git reflog

git reset --hard HEAD@{<number>}
```
#### Resetting uncommitted changes*
We can use `git reset` to get rid of uncommitted changes such that we have a fresh start for the next commit.
- `git reset [--mixed]`: unstages staged changes (staging area is empty, working directory files preserved)
- `git reset --hard`: rids all staged and unstaged changes (nothing in staging area and working directory). Untracked files usually remain.
#### Undoing recent commits*
**hard** $\textemdash$ Delete recent `n` commits and discard changes entirely
```bash
git reset --hard HEAD~n
```

**mixed** $\textemdash$ Undo recent `n` commits, move changes to working directory (i.e. unstage everything)
```bash
git reset HEAD~n
```

**soft** $\textemdash$ Undo recent `n` commits, keep changes staged
```bash
git reset --soft HEAD~n
```
$$
\begin{align}
\\
\end{align}
$$
#### Resetting a remote-tracking branch ref
Making the local repo "forget" about commits.
```bash
git reset --hard HEAD~n          # reset to n commits before HEAD

git update-ref refs/remotes/<remote-name>/<branch-name> HEAD    # reset tracking of remote branch
```
#### `update-ref`
`update-ref` command resets the remote-tracking branch to follow the current `HEAD` in the local repo.
- `update-ref` is a **plumbing command** that is used internally by Git to do low-level work


> [!warning] Remark: Porcelain Commands
> Day-to-day commands that users interact with (i.e. `commit`, `log` and `push`) are **porcelain commands** unlike the lower-level plumbing commands.
### T4L6: Reverting a specific commit
> [!note] Revert
> We can **revert** a past commit that introduced a bug or unwanted change, but don't want to modify that commit.
> 
> Reverting creates a new commit and cancels out the changes of the earlier one by computing the opposite of the changes introduced by said commit and applying the new opposing commit on the top of the current branch.
> - allows us to preserve the full history, including the bad commit and the fix.
>
> 	![git-revert|400](../assets/git-revert.png)

We can specify a particular commit to revert.
- can be more than `1` commit before `HEAD`.
```bash
git revert <commit-reference>
```

> [!warning] Remark: conflicts
> A `revert` can result in a **conflict** if the new changes that reverse the previous commit conflict with later changes. We will need to address the conflict before the `revert` can proceed (taught later).

### T5L1: Controlling what goes into a commit
Crafting a commit has two aspects.
1. **What to include in the commit** $\textemdash$ deciding which changes belong in a single commit, relates to **commit granularity** to ensure that each commit represents a *meaningful, self-contained change*.
2. **How to include the changes** $\textemdash$ carefully and precisely staging just the changes to be included.

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
> [!tip] Commit Best Practices
> A good commit represents a single, logical unit of change that can be described clearly in one sentence. Each commit tells a clear story of changes made and what it achieves
> - fixing a specific bug
> - adding a specific new feature
> - refactoring a specific function
> 1. **No more than one change per commit** $\textemdash$ avoid lumping unrelated changes together since it makes commit history harder to understand, review or revert (make sure reverting one change doesn't affect any of the other parts)
> 2. **Make the commit standalone** $\textemdash$ avoid splitting a single logical change across commits.
> 3. **Small enough to review easily, but large enough to stand on its own** $\textemdash$ can do $5$ files in one commit if they relate to a single feature or fix. Break down a big feature into a series of smaller meaningful steps to the final goal (i.e. implement the feature).

Git allows one to choose specific files and specific changes within those files to include in a commit.
- able to **select hunks** or even individual lines of a file (being part of a single logical change) to stage
- able to **separate unrelated changes** and avoid committing unnecessary edits.

This level of control is useful when:
- *fixing small, unrelated issues* while working on another feature
- only want to *commit the final clean solution* after various experiments
- want commit history to have *separation of concerns*, even when edits touch the same files.
#### `add patch`
Command that enables us to stage specific hunks by going through a sort of menu with all the hunks listed.
```bash
git add --patch

# or

git add -p
```
- to remove lines from the edited hunk, we can simply remove the line in Vim by pressing `Esc`, then `dd`

Some GUI tools do selective staging better than CLI tools.

### T5L2: Writing good commit messages
> [!note] Commit Message
> Every commit made in Git includes a **commit message** explaining the change made.
> 
> A ***commit message*** is meant to *explain the intent* behind the changes, not just what was changed. A complete commit message can include a **subject** (short summary line / concise description of change) and a more detailed **body** (context, rationale, side effect elaboration) where required.

> [!example] Properties of well-written commit messages
> - are an important source of **information** to help others understand the **rationale** behind a specific change.
> - makes collaboration, code reviews, debugging and future maintenance easier $\implies$ enables you and other devs to quickly understand the project's history. 

$$
\begin{align}
\\\\\\\\\\
\end{align}
$$
#### Structure of a Commit Message
```bash
Subject line
<blank line>
Body

# lines starting with '#' are ignored (will not be included in the commit message)
```

Example:
```shell
Find command: make matching case-insensitive

Find command is case-sensitive.

A case-insensitive find is more user-friendly because users cannot be
expected to remember the exact case of the keywords.

Let us:
* update the search algorithm to use case-insensitive matching
* add a script to migrate stress tests to the new format
```

Running `git commit` without arguments opens up the default text editor to enter a commit message.


> [!warning] Style Guide for commit messages
> - keep the subject line under $72$ characters
> - write the subject in the imperative mood
> - leave a blank line between the subject and the body (if $\exists$ a body)
> - wrap the body at $\sim 72$ characters per line for readability
### (Opt.) T5L3: Reorganizing commits*
> [!note] Rebase
> Git has a powerful tool called **interactive rebasing** to review and reorganize commits.
> - reword commit messages
> - change order of commits
> - delete commits
> - combine several commits into one (squash)
> - split a single commit into pieces

> [!warning] Remark: Rebasing rewrites history
> Do not rebase commits that one has already shared with others! (i.e. only commits that have not been pushed).

When rebasing, we specify the base commit with the `-i` or `--interactive` flag.
- the base commit should be the commit *directly before* the first one to be changed
```bash
git rebase -i <commit-reference>
```

Then when we edit the file, we specify the **earliest** commit at the **top** and the **latest** commit at the **bottom**. 
- `pick` is the default, meaning that the commit will not be changed

We can also perform actions like dropping commits with `drop`, renaming with `reword` and combining commits with `squash` or `fixup`.

$$
\begin{align}
\\\\\\
\end{align}
$$
An example:
```bash
pick 774f636 C2: Add Stuart.txt    # earliest commit
pick 60ec907 C3: Add Sheldon.txt
drop c1b3752 X: Incorrectly update Stuart.txt
reword a9c1870 C4: Add Howard.txt  # latest commit
```
Once we save and exit the file, we will see the message:
```bash
Successfully rebased and updated refs/heads/main.
```
#### Combining commits with `squash`*
We can meld a commit into the commit right before it in the list using `squash`.
- i.e. if `X: Incorrectly update Stuart.txt` had been an unfinished part of `C2: Add Stuart.txt` rather than a mistake, we can squash it into C2.
```
pick 60bd28d C2: Add Stuart.txt
squash 8b9a36f X: Incorrectly update Stuart.txt
pick 97a8c4a C3: Add Sheldon.txt
reword 8ab6941 C4: Adddd Howard.txt
```


> [!success] Advantage of interactive rebasing's squash
> - preserves commit history in the feature branch while allowing us to "tidy up" history in the `main` branch
#### Splitting commits into smaller ones using `edit`*
We can mark the commit to split with `edit`, then when the rebase pauses on it, we can undo the commit with `git reset [--mixed] HEAD~1` and restage the commit in smaller pieces before continuing to rebase with:
```bash
git rebase --continue
```
#### Updating the last commit
The last commit can be updated if we need to change something.

**Updating the commit message**
- changing the commit message subject only
```bash
git commit --amend -m "<new commit message>"
```

- changing the entire commit message (subject + body)
```bash
git commit --amend
# <opens up text editor for changes>
```

**Updating the commit itself**
Perform a soft reset so that the staging area and working directory are restored.
- can update the staging area and then commit again.
- by updating, we mean creating a new commit and "throwing away" the old one in the repo for garbage collection.

$$
\begin{align}
\\\\\\\\\\\\\\\\
\end{align}
$$
## 2.4 Basic IDE Features
IDEs support most development-related work within the same tool (hence they are integrated).
- ==🟣**source code editor**== with syntax colouring, auto-complete, code navigation, error highlighting and code-snippet generation.
- ==🟣**compiler / interpreter**== (with build automation support) facilitating compilation, linking, running and deployment of programs
- ==🟣**debugger**== to execute and step through the program and observe the runtime to locate bugs.
- other aids to support various aspects like automated testing, drag/drop construction of UI elements, version management support, peer development, documentation, code analysis etc.

## 2.5 Introduction to Automated Testing
### 2.5a Definitions
> [!note] Testing
> **Testing** involves operating a system or component under a specified condition, then observing or recording the results and making an evaluation of some aspect of said system or component.

> [!note] Test cases and Software under test
> We execute a set of **test cases** which specify how to perform a given test.
> 
> *At a minimum*, the test case specifies the **input** to the **software under test (SUT)** and the **expected behaviour**.
> - *input:* load `longfile.html` in the `data` folder using an opened browser page.
> - *expected behaviour:* scroll bar should be automatically enabled after loading said html file.
> - test can also contain unique id, description, objectives, classification and cleanup information.

Test cases can be derived from the specification, reviewing similar existing systems or comparing to past behaviour of the SUT.

> [!note] Test case failure
> A **test case failure** is a mismatch between the expected behaviour and the actual behaviour *(and vice versa)*. A failure indicates a potential defect or bug.
> - potential only because there could instead be an issue with the test case itself.

> [!example] Some properties of software testing
> - **dynamic** $\textemdash$ testing involves dynamically executing the software, not just static analysis
> - **finite, selected** $\textemdash$ resource constraints mean that we can only test a finite number of scenarios and so we should choose which to test
> - **expected** $\textemdash$ testing requires some knowledge of how the software is expected to behave.
### 2.5b,c Regression and Automated Testing
> [!note] Regression
> A **regression** is an undesirable side-effect of modifications made to the code.
> - i.e. when a bug fix breaks some other code.
> - should be avoided, detected and fixed

$$
\begin{align}
\\\\\\\\\\\\
\end{align}
$$
> [!note] Regression Testing
> **Regression Testing** is the re-testing of software (and all of its components) to detect regressions (regardless of whether they have been tested before).
> - is more effective when done frequently and after each small change
> - more practical when automated (*which is recommended*), though can be done manually

> [!tip] Automated Testing
> An *automated test case* can be run programmatically and its result can also be determined programmatically.
> - reduces effort required to run tests repeatedly and increases precision (due to lower susceptibility to human error).
> 	- test data entered automatically
> 	- comparison of actual vs expected (if $\exists$ a test case failure)
> 	- generate detailed test reports
> <br>
> - involves using automation software or tools to run test cases.

Cases where *Manual $\gt$ Automated*
- Newly designed test cases
- Test cases for which requirements frequently change
- Test cases automated on an ad-hoc basis

> [!success] Benefits of Automated Testing
> - reduction in time and monetary resources (from manual testing)
> - does not require human intervention (can be done overnight)
> - increased test coverage and execution speed
> - reduction of errors due to human error

### 2.5d Automated testing of CLI apps
1. AI greatly reduces the effort needed to automate tasks including the steps needed to:
	- draft test cases and write test code
	- set up supporting mechanisms

2. However, an AI agent cannot know the expected behaviour unless it is defined
	- the expected behaviour must come from someone who understands what the software should do $\implies$ prone to mistakes if the agent writes both code and test cases (false sense of correctness)

3. Regression testing becomes even more valuable
	- since AI agents don't automatically know which behaviours matter most
	- use of an automated regression test suite provides the confidence in accepting changes not written by hand.


