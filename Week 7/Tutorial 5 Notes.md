### Question 1
##### Must-have User Story
- tutor can view the code in a PR
- tutor can login to the system

Make sure main features all have user stories.

| As a `<User>` | I want to `<Action/Goal>`                                                                   | So that `<Benefit>`                              |
| ------------- | ------------------------------------------------------------------------------------------- | ------------------------------------------------ |
| As a Tutor    | I want to search for open PRs that have been assigned to me.                                | So that I can quickly find PRs to review.        |
| As a Manager  | I want to see how many mentee PRs each tutor has reviewed and how many are awaiting review. | So that I can track each tutor's review progress |
##### Nice-to-have User Story

| As a `<User>` | I want to `<Action/Goal>`                                | So that `<Benefit>`                                                               |
| ------------- | -------------------------------------------------------- | --------------------------------------------------------------------------------- |
| As a Tutor    | I want to be able to mention/tag other tutors in PRs.    | So that I can get additional opinions for mentee's PRs, where required.           |
| As a Manager  | I want to be able to reassign tutors with PRs to review. | So that tutors can cover for each other, in the event that one of them falls ill. |
##### NFRs
- When a tutor searches for PRs requiring review, the PRT should display results within 0.1 seconds, for up to 100 PRs.
- Tutors must sign in with a code on an Authenticator app before being granted access to their account, including when they sign in on a new device.


For NFRs, we can specify the scope boundaries.
- for functional requirement, should **not** have `will not perform` or `should not`

Number of users must be quantifiable.
##### Glossary
- GitHub API $=$ the application interface that PRT uses to retrieve and update pull request information on GitHub.
- PR $=$ a proposed set of changes to a codebase that others can review before changes are applied to the codebase.
- Mentee $=$ A student whose PRs are reviewed by an assigned tutor.

##### Use Case Scenario
System: PRT  
Use Case: U3. Add comments to mentee PRs  
Actor: Tutor
Precondition: Tutors is logged in to PRT and has mentee PRs assigned to them.
1. Tutor opens the assigned PRs interface.
2. Tutor applies the filter for open PRs without the "Reviewed" tag.
3. PRT returns the list of open PRs pending tutor's review.
4. Tutor <u>sorts the open PRs by their size, in ascending order (U1)</u>.
5. Tutor opens the next smallest PR for review, at the top of the sorted view.
6. PRT displays the details of the PR in question.
7. Tutor reads the PR description and clicks on the `Files Changed` tab to see the diff.
8. Tutor <u>adds comments to the PR (U2)</u>.
9. Tutor clicks on `Start a review` button to initialize the PR review.
10. Tutor repeats step 8 a few times to add more comments to the code.
11. Tutor finishes the review by providing an overall comment and then Submitting the review.
12. PRT submits the reviewed comments through GitHub API and tags the PR as "Reviewed".
13. Repeat steps 5 to 12 until all open PRs have been reviewed.
Use case ends.

Extension:
3a. If there are no PRs displayed, then the use case ends.

11a. Tutors can choose to remove all comments and cancel their review by selecting `Discard Review`
	11ai. PRT discards all the draft comments.
	11aii. Tutor returns to the sorted list and continues at Step 5.



