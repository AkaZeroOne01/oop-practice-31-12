================================================================================
Comparison Table: Inheritance vs. Composition vs. Aggregation (Lecture 3)
================================================================================

+------------------------+----------------------------+----------------------------+----------------------------+
| Feature                | Inheritance                | Composition                | Aggregation                |
+------------------------+----------------------------+----------------------------+----------------------------+
| Relationship Type      | IS-A                       | IS-PART-OF ("owns")        | HAS-A ("uses")             |
| Java Syntax            | extends keyword            | private final field        | private field + setter     |
| Object Lifecycle       | Subclass is a specialized  | Dependent (part cannot     | Independent (both objects  |
|                        | version of superclass      | exist without whole)       | survive individually)      |
| Reusability            | Reuses superclass code     | Reuses via delegation      | Best for code reuse        |
|                        | (single inheritance only)  |                            |                            |
| Lecture 3 Example      | Student extends Person     | Car owns Engine            | Car uses Driver            |
+------------------------+----------------------------+----------------------------+----------------------------+