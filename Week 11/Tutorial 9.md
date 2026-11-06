
### Task 1
Part 1
- Valid day, i.e. 1 to 31
- Invalid day: everything that is an int that is outside of the range.

Part 2
- Invalid day on non-leap year (Feburary): 29
- Valid day on leap year (Feburary): 29
- Invalid day (integer, but not valid): Anything below 1 and everything above 32.

### Task 3
Add an observer interface `ProcessStatus`, with an `updateProcessor()` method.

Within the abstract `Job` interface, create a `boolean isFinished` attribute for each `Job`. Also add a `notifyProcess()` private method to update the `Process` and `addJob()` method such that additional jobs can be added to `ProcessStatus`.


### Equivalence Partition


#### Question 1
`null` and non-`int` are not valid values.

#### Question 3
ideally, want to take values from different EPs.



Could potentially violate façade property.

Facade is dependent on watcher.
### Heuristic
Each valid input should appear at least once in a positive test case.
