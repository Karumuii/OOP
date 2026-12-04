# OOP (Object-Oriented Programming) — Java

Class exercises for an OOP course in Java (NetBeans project — `nbproject/`, `build.xml`). Each folder corresponds to one class session/meeting, and the actual topic covered (note: `Topics.txt` is outdated — the list below reflects the code).

## Folders & Topics

| Folder | Topic |
|--------|-------|
| `src/firstmeet1/` | **Classes & Objects** — defining a class (`Business`) with attributes and methods, instantiating multiple objects, accessing fields directly. |
| `src/secondMeet2/` | **Procedural vs. Object-Oriented Programming** — same program written procedurally, then restructured OOP-style; also simple method abstraction (`Classification`, `Population`). |
| `src/thirdmeet3/` | **Control Flow (Loops)** — `for`, `while`, and `do-while` loops (a prerequisite refresher before OOP proper). |
| `src/fourthmeet4/` | **Methods & Fields inside a class** — a `Calculator` class with `add()`/`sub()` methods operating on instance fields; includes a package/access sample in `sample2/`. |
| `src/fifthMeet5/` | **Constructors** — constructors with parameters (`this.data = data`) demonstrated with a binary tree build-and-traverse example (recursion). |
| `src/sixthMeeth6/` | **Encapsulation & Getters/Setters** — `private` fields accessed through read/write methods (`Bank`), plus validation inside setters (`Student.setGrade()` checks 0–100). |
| `src/seventhdiscusiion7/` | **Polymorphism (Upcasting) & Abstract Classes** — an abstract parent `Classification` with abstract methods, instantiated through a `Population` reference. |
| `src/eightdiscusion8/` | **Abstract Classes (applied)** — abstract `Bank` with a parameterized constructor and abstract `ModeOfPayment()`, implemented by `BDO`, `Gcash`, `CreditCard`. |
| `src/FinalsFirstMeet1/` | **Inheritance & `super`** — `Student extends Persons`, passing values up with `super(...)` and extending behavior with `super.display()`. |
| `src/FinalsSecondMeet2/` | **Inheritance + Encapsulation (project)** — a water delivery ordering system: private fields with getters/setters, a parent `WaterOrder`, and a child `DeliveryOrder` extending its behavior. |
| `src/FinalsThirdMeet3/` | **Method Overriding (`@Override`)** — an `Employee` hierarchy where `FullTime` and `PartTime` each override `CalculateSalary()`. |
| `src/FinalsFourthMeet4/` | **File Handling** — creating, writing to, and reading back a text file (`File`, `FileWriter`, `Scanner`), per page 76 of the Coursepack. |

## Related files

- `Coursepack_Object-Oriented-Programming-Version-2.pdf` — the course material the exercises reference (folder comments cite its page numbers).
- `Data.txt` — sample data file used by the file-handling exercise.

## Running

Open the project in NetBeans and run a class's `Main`/entry class, or compile a package manually:

```bash
javac -d out src/<folder>/*.java
java -cp out <package>.<MainClass>
```
