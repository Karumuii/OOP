# OOP (Object-Oriented Programming) — Java

Class exercises for an OOP course in Java (NetBeans project — `nbproject/`, `build.xml`). Each folder corresponds to one class session/meeting, and the actual topic covered (note: `Topics.txt` is outdated — the list below reflects the code).

## Folders & Topics

| Folder | Topic | Coursepack page |
|--------|-------|-----------------|
| `src/firstmeet1/` | **Classes & Objects** — defining a class (`Business`) with attributes and methods, instantiating multiple objects, accessing fields directly. | p. 28 |
| `src/secondMeet2/` | **Procedural vs. Object-Oriented Programming** — same program written procedurally, then restructured OOP-style; also simple method abstraction (`Classification`, `Population`). | pp. 13–16 |
| `src/thirdmeet3/` | **Control Flow (Loops)** — `for`, `while`, and `do-while` loops (a prerequisite refresher before OOP proper). | pp. 18–24 |
| `src/fourthmeet4/` | **Methods & Fields inside a class** — a `Calculator` class with `add()`/`sub()` methods operating on instance fields; includes a package/access sample in `sample2/`. | p. 30 |
| `src/fifthMeet5/` | **Constructors** — constructors with parameters (`this.data = data`) demonstrated with a binary tree build-and-traverse example (recursion). | p. 32 |
| `src/sixthMeeth6/` | **Encapsulation & Getters/Setters** — `private` fields accessed through read/write methods (`Bank`), plus validation inside setters (`Student.setGrade()` checks 0–100). | pp. 37–46 |
| `src/seventhdiscusiion7/` | **Polymorphism (Upcasting) & Abstract Classes** — an abstract parent `Classification` with abstract methods, instantiated through a `Population` reference. | p. 48 |
| `src/eightdiscusion8/` | **Abstract Classes (applied)** — abstract `Bank` with a parameterized constructor and abstract `ModeOfPayment()`, implemented by `BDO`, `Gcash`, `CreditCard`. | pp. 48–54 |
| `src/FinalsFirstMeet1/` | **Inheritance & `super`** — `Student extends Persons`, passing values up with `super(...)` and extending behavior with `super.display()`. | pp. 55–61 |
| `src/FinalsSecondMeet2/` | **Inheritance + Encapsulation (project)** — a water delivery ordering system: private fields with getters/setters, a parent `WaterOrder`, and a child `DeliveryOrder` extending its behavior. | pp. 55–61 & 37–46 |
| `src/FinalsThirdMeet3/` | **Method Overriding (`@Override`)** — an `Employee` hierarchy where `FullTime` and `PartTime` each override `CalculateSalary()`. | pp. 63–68 |
| `src/FinalsFourthMeet4/` | **File Handling** — creating, writing to, and reading back a text file (`File`, `FileWriter`, `Scanner`), per page 76 of the Coursepack. | pp. 74–78 |

## Related files

- `Coursepack_Object-Oriented-Programming-Version-2.pdf` — the course material the exercises reference. Pages above are PDF viewer pages (the printed page numbers in its Table of Contents are 11 lower, e.g. Encapsulation is printed p. 26 = PDF p. 37).
- `Data.txt` — sample data file used by the file-handling exercise.

## Running

Open the project in NetBeans and run a class's `Main`/entry class, or compile a package manually:

```bash
javac -d out src/<folder>/*.java
java -cp out <package>.<MainClass>
```
