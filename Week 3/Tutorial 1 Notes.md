![tutorial-1-qn|657](../assets/tutorial-1-qn.png)

Line 1: No package statement

Line 1: Imported classes should always be listed explicitly instead of using wildcards.

Line 1: There should be a header comment for each class that we write.

Line 4: Constant names must be all uppercase and using underscores to separate words, instead of camelCase.

Line 6: `boolean` should sound like a `boolean`, i.e. rename it to `isImportant`.

Lines 4-7: Instance variables not in order of public, protected, package then private (i.e. package is placed before protected).

Line 7: `pastDescriptions` (it is a collection, so it should sound like a plural word)

Lines 10 and 12: `this` keyword is not needed since variable `d` does not shadow `description` and `important`

Line 12: single statement conditions should still be wrapped by curly braces.

Missing header comment

Line 15: the method name should be `getAsXml()` (i.e. not have `XML` capitalized)

Line 18: Docstring summary should start with `Prints ...`

---
Trailing comments are allowed, may be redundant, but are **not a coding standard violation**.