## SDLC Models
### 2.1a Introduction to SDLC Process Models
We can follow different process models in software development.
> [!note] Code-and-fix
> Code-and-fix is the process of building software by coding and then keep fixing what breaks, without explicit stages.
> - no overhead, works well for small program by one person and in a short period

> [!warning] Remark
> Code-and-fix stops working when software dev team grows since there is:
> - no way to tell the progress of the work $\implies$ cannot effectively divide the work.
> - no record of decisions being made $\implies$ cannot divide work without developers writing over each other.

> [!note] Software Development Lifecycle (SDLC)
> The **SDLC** consists of different stages such as requirements. analysis, design, implementation and testing.
> 
> There are several software development lifecycle models (a.k.a. ***software process models***) that describe the different ways to go through the SDLC.
> - process models can be thought of as a roadmap for development $\textemdash$ relating to development stages, outcomes and interrelations of stages.

Lifecycle activities can include deployment, operations and maintenance of the software.
- require effort to operate, keep working and improved

Software process models differ in how the stages are named

User feedback and defect reporting goes back into development process (spends the longest in this stage).
### 2.1b Sequential / Waterfall model
> [!note] Waterfall model
> The **waterfall model** (a.k.a. sequential model) views software development as a linear process where the project progresses through stages *in order*.
> - drawn to look like a waterfall flowing downwards
> - the model is divided into ***sequential phases***
> 
> 	![waterfall-model|450](../assets/SDLC-waterfall-model.png)

> [!example] Properties of waterfall model
> 1. After a stage is complete, it produces artifacts that flow into the next stage
> 	- i.e. requirements stage produces comprehensive requirements list for use in the design stage
> 	 ![sequential-model-analogy|300](../assets/sequential-model-analogy.png)
> <br>
> 2. Strict sequential model moves only in the forward direction ($\not\exists$ any backtracking and every stage is **complete** before the next is started)
> 	- i.e. no provisions for revising the requirements at a later stage.
> 	- in reality, the strict model is often relaxed to allow stages to work back to their predecessor
> <br>
> 3. Works well for a project solving a well-understood problem $\textemdash$ requirements remain relatively stable with effort required estimated accurately.
> 	- each stage has a well defined and measurable outcome $\textemdash$ easy to track and transparency is present (know exactly about current state)
> 	- progress within a long stage, where overruns are common is harder to see

> [!error] Disadvantages of waterfall model
> 1. Real-world projects have problems which are *not always well-understood* (at the beginning)
> 	- if users cannot state requirements accurately if they have not used a similar product previously
> <br>
> 2. Feedback arrives late: output of each stage is checked by the stage directly succeeding it. Integration and contact with actual users are delayed to near the end.
> 	- Mistakes made while gathering requirements or designing surfaces at points where reverting or amending the solution is the most costly
> <br>
>   3. Vulnerable to **budget or deadlines overruns**; **cutting down on certain later stages** of the project like testing.
>      - higher risk of overruning deadlines or non-delivery
>      - due to underestimating efforts or unanticipated problems
><br>
>4. Risk that we might not have a product at all if there is a hard deadline.
>	- unlike iterative where we can have intermediate products.

Sequential model is preferred for a beginner Software Engineering course, but we still need to learn the iterative model as it is also used (i.e. during internships).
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
| Breadth-first                                                                                                                                                                                                                | Depth-first                                                                                                                                                                                                                                           |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| A little progress across everything                                                                                                                                                                                          | Substantial progress in certain areas                                                                                                                                                                                                                 |
| Evolves all major components and all functionality areas concurrently to produce a **working product** at the end of each iteration.<br><br>Each subsequent iteration becomes closer and closer to the actual final product. | Creating certain components or functionality areas (i.e. build a while, then the chassis etc.).  Each iteration ***may not*** always produce working products, but rather a **complete component**.<br><br>We keep adding to the existing components. |
| ![iterative-breadth-first-approach\|500](../assets/iterative-breadth-first-approach.png)                                                                                                                                     | ![iterative-depth-first-approach\|300](../assets/iterative-depth-first-approach.png)                                                                                                                                                                  |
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
- breadth-first iterations: deliver fully playable version early
	- primitive functionalities (rudimentary UI, fixed board size and limited layouts or options) included with initial playable version
	- functionality and components to be improved in later iterations

- depth-first iteration: full UI without game logic or just the logic for a specific functionality
	- neither is a playable version but can be used to collect early feedback
	- feedback guides the development of future iterations

> [!tip] Tips
> - Projects can use a mixture of breath-first and depth-first iterations, up to us to order them.
> - Using iterations allows us to find mistakes early where the costs of changing course are still low. Ordering iterations by the risk of making costly course-changing decisions follows the **spiral model**.
> - deciding what to build and confirming the correctness of solutions have not become cheaper because of AI advancements $\implies$ there is still high value about being precise about what we want

> [!success] Advantage of iterative model
> - risk of overrunning the deadline is lower as compared with sequential model

> [!error] Disadvantages of iterative model
> - higher wastage and overhead for intermediate efforts, not very efficient
>   
>   

Iterative approach is better suited for *fuzzy and evolving requirements*.

> [!warning] Remark: use of models in industry
> Both process models are used in industry
> - first version built using sequential approach, then subsequent versions can be built using the iterative approach
### 2.1(extra) Greenfield vs Brownfield
Greenfield (`iP`) is building a new system from the ground up.
- iterative breadth-first chatbot application. Slowly add features, working at all stages

Brownfield (`tP`) is building on an existing system, but it is harder since it has a steeper learning curve.
- iterative breadth-first as well
- start with existing codebase Address Book Level 3 (AB3) then we improve that code iteratively

Iterative approach requires more prior knowledge.
- each topic is taught iteratively rather than at one shot.

Iterative approach is harder to manage
## Getting started with GitHub

### T2L1: Remote Repositories
> [!note] Remote Repository
> A **remote repository** is hosted on a remote computers such that other computers can also access it. Use cases include:
> - backup of local repo
> - intermediary repo to work on same files from multiple computers
> - sharing of revision history of the codebase amongst different members
>   
>  One can setup the remote repo on one's server or use a remote hosting service like GitHub.

### T2L2: Preparing to use GitHub
> [!note] GitHub
> **GitHub** is a web-based service that hosts Git repositories and adds collaboration features on top of Git.
> - used to access additional features like shared access to repositories, issue tracking, code reviews and permission controls
> - widely used for open-source software (OSS) and closed source software projects

#### Ownership of Repositories
Can be either owned by
- **GitHub user account** (i.e. individual user) $\textemdash$ created when users sign up for GitHub. Includes username, profile page and personal settings.
	- creating and contributing to repos, managing collaboration settings for repos that one owns
	- must have their own user account, even if they are added to an organisation (see below)

- **GitHub organization** (or org) $\textemdash$ shared account used by a group or open source project.
	- own and manage access to repos through teams, toles and permissions
	- useful when managing repos with shared ownership or when working at scale.

### T2L3: Creating a repo on GitHub
We can create a new remote repository based on an existing local repository such that the local version would be "backed up" in the cloud.

The other parts of this section are practical work (i.e. trying to create an empty remote repository without a `README` file).

### T2L4: Linking a local repo with a remote repo
Linking the local repo to the remote one on GitHub is the second step of backing it up.

> [!note] Git Remote
> A **Git remote** is a reference to a repository hosted elsewhere, usually on a server such as GitHub, GitLab or BitBucket.
> - allows local Git repo to communicate with its remote copy (i.e. upload local commits that are missing in the remote copy).

By adding a remote, we provide the local repo with details required to communicate with the remote repo (i.e. location and name for the remote repo). We can do so in two ways:
- HTTPS
```bash
https://github.com/username/repo-name.git
```
- SSH
```bash
git@github.com:username/repo-name.git
```

 > [!warning] Remark: Remotes
 > A single Git repo can have ***multiple remotes***. We just need to specify different names to uniquely identify each of the remotes.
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
> 3. Delete remote using: `git remote remove <remote-name>`
> 	```bash
> 	git remote remove origin
> 	```
> <br>
> 4. Check current remotes and URLs, use: `git remote -v`

### T2L5: Updating the remote repo
Pushing local commits to a branch in a remote repo is the third step of backing it up.

> [!note] Git push
> **Git push** allows us to send commits and update a branch in a remote repository. It only pushes **recorded Git history**, so unstaged changes and untracked files are not sent.
#### Requirements for pushing
- write access to the remote repository
- a branch being specified, since pushing is perform on a per-branch basis
#### Configuring Git
Able to configure Git to **remember** which remote corresponds to which local branch that pushing should occur (don't have to respecify subsequently).
- i.e. configure local `main` branch to use `main` on the remote `origin` as its corresponding branch (i.e. `main` $\rightarrow$ `main`)

| Refs on local only                                                   | Refs after connecting to remote (and no changes)                                                                                                                                                                                                                                      |
| -------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| ![revision-graph-sample\|130](../assets/revision-graph-sample.png)   | ![revision-graph-w-remote\|230](../assets/revision-graph-w-remote.png)                                                                                                                                                                                                                |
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
| ![revision-graph-w-remote\|230](../assets/revision-graph-w-remote.png) | ![revision-graph-after-commit-w-remote\|140](../assets/revision-graph-after-commit-w-remote.png) |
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
> One can push to multiple repos, as long as the target repos and one's local repo has the same shared history.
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
> 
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
> 	- **negations:** use of `!` to ignore something, i.e. `*.log\n!important.txt` means ignore all log files besides important.
> 
> 3. is a hidden file that is not shown usually. Need to enable hidden files to locate it.

> [!warning] Tip: recommended files to omit from version control
> 1. Binary build files (i.e. `*.class`, `*.jar`, `*.exe`) $\textemdash$ can be generated again by compiling, RCS are not optimized for binary files
> 2. Temporary files (i.e. logs when testing product)
> 3. Local files (i.e. local `.idea` settings)
> 4. Auto-fetched files by build tools and package managers
> 5. Sensitive content

> [!tip] Optional: Ignoring previously tracked files
> Adding a file to `.gitignore` is **not enough** if the file was already tracked in previous commits. We need to do the following:
> 1. Untrack the file, i.e. remove from staging area and stop tracking in future using `git rm --cached <file>`
> 2. Add it to `.gitignore` as usual.
## IDE Features
IDEs support most development-related work within the same tool (hence they are integrated). IDEs consist of:
- **source code editor** with syntax colouring, auto-complete, code navigation, error highlighting and code-snippet generation.
- **compiler / interpreter** (w build automation support) facilitating compilation, linking, running and deployment of programs
- **debugger** to execute and step through the program and observe the runtime to locate bugs.
- other aids to support various aspects like automated testing, drag/drop construction of UI elements, version management support, peer development, documentation, code analysis etc.