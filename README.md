# Java Programming Fundamentals

A beginner-friendly collection of standalone Java examples for learning programming, algorithms, object-oriented programming and collections. These are AI-assisted starter examples intended for hands-on practice, modification and review.

## Requirements

- JDK 17 or later (no external dependencies)
- VS Code with Extension Pack for Java, or a terminal

## Running an example

Open the repository in VS Code and use the **Run** option above the `main` method. Alternatively, from the repository root:

```bash
cd 01_BasicPrograms
javac PrimeNumber.java
java PrimeNumber
```

Expected output:

```text
29 is prime: true
1 is prime: false
```

Each source file has its own main method and sample data. Change the inputs and run again to understand the behavior. Binary search expects a sorted array.

## Programs

| Topic | Program | Purpose |
| --- | --- | --- |
| BasicPrograms | [PrimeNumber](01_BasicPrograms/PrimeNumber.java) | Check whether an integer is prime. |
| BasicPrograms | [Factorial](01_BasicPrograms/Factorial.java) | Calculate factorial using a loop. |
| BasicPrograms | [Fibonacci](01_BasicPrograms/Fibonacci.java) | Generate the first n Fibonacci numbers. |
| BasicPrograms | [NumberPalindrome](01_BasicPrograms/NumberPalindrome.java) | Check if a non-negative integer reads the same backwards. |
| Arrays | [LinearSearch](02_Arrays/LinearSearch.java) | Find the first index of a target value. |
| Arrays | [BinarySearch](02_Arrays/BinarySearch.java) | Search a sorted array in logarithmic time. |
| Arrays | [BubbleSort](02_Arrays/BubbleSort.java) | Sort an array in ascending order by swapping adjacent values. |
| Arrays | [SecondLargest](02_Arrays/SecondLargest.java) | Find the second-largest distinct integer in one pass. |
| Strings | [ReverseString](03_Strings/ReverseString.java) | Reverse a string using StringBuilder. |
| Strings | [StringPalindrome](03_Strings/StringPalindrome.java) | Check a palindrome ignoring ASCII punctuation and case. |
| Strings | [AnagramCheck](03_Strings/AnagramCheck.java) | Compare two strings after sorting normalized characters. |
| Strings | [CharacterFrequency](03_Strings/CharacterFrequency.java) | Count non-space characters in encounter order. |
| ObjectOrientedProgramming | [StudentDemo](04_ObjectOrientedProgramming/StudentDemo.java) | Demonstrate classes, constructors and encapsulation. |
| ObjectOrientedProgramming | [InheritanceDemo](04_ObjectOrientedProgramming/InheritanceDemo.java) | Demonstrate inheritance and method overriding. |
| ObjectOrientedProgramming | [OverloadingDemo](04_ObjectOrientedProgramming/OverloadingDemo.java) | Demonstrate compile-time polymorphism using overloaded methods. |
| ObjectOrientedProgramming | [AbstractionDemo](04_ObjectOrientedProgramming/AbstractionDemo.java) | Demonstrate an interface and two implementations. |
| Collections | [ArrayListDemo](05_Collections/ArrayListDemo.java) | Add, update and remove elements from a dynamic list. |
| Collections | [HashMapDemo](05_Collections/HashMapDemo.java) | Store and retrieve key-value pairs. |
| Collections | [HashSetDemo](05_Collections/HashSetDemo.java) | Use a set to detect and remove duplicate values. |
| ExceptionHandling | [ExceptionHandlingDemo](06_ExceptionHandling/ExceptionHandlingDemo.java) | Handle built-in and custom exceptions. |

## Practice and verification

See [PRACTICE.md](PRACTICE.md) for expected outputs and exercises. Use these examples as learning material: run, modify, and explain them yourself before representing them as your hands-on work. No claim is made that the learner has already completed these exercises.

## Compile all programs

PowerShell (from the repository root):

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -d out $files
java -cp out PrimeNumber
```

Linux/macOS:

```bash
mkdir -p out
javac --release 17 -d out $(find . -name '*.java')
java -cp out PrimeNumber
```
