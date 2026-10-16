**Problem:** use CCDs
- avoid words like `design`, `variable` and `implementation`.
- no need to draw the method box as it has to do with implementation.
- attributes can be shown as classes, but if they can be shown more naturally as classes instead.
- don't show navigability.
- cannot show `{abstract}`, because it is technically an implementation detail.

- not advised to put variable types, but it is not a violation $\implies$ boolean is a very technical term (use generic ones like `text`, `number`, `flag` etc.)

- `Grade` and `Feedback` has always be tied to a student through an `Attempt`.

**Solution:** use Class Diagrams

### Branch Nodes
Branch node should be empty (have no comments).
- Only one path must be `true` in a branch.
- think of a case where both paths can true or none can be true
