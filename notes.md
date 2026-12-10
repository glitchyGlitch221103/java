Java Notes: Videos 1 and 2 (Coder Army)
Dec 8, 2026 · ARYAK
How to use these notes
Video 1 explains what Java is and how a Java program runs on any computer. Video 2
writes the first Java program and explains every word in it.
Watch the video first, then read the notes for that video.
Type every code example yourself. Do not copy and paste.
Try the practice questions at the end without looking at the answers.
What these notes are based on: YouTube could not be opened from here, so the videos
were not watched. The topics come from two public note sets that students made while
following this same Coder Army playlist (java-core-notes, Java_By_Coders_Army). If the
video covers something that is missing here, comment on that spot and it will be added.
Video 1: What Java is and how it runs
The big idea: you write Java code once, and it runs on Windows, Mac and Linux without
changing it. The trick that makes this possible is called bytecode.
1. What is Java?
Java is a programming language. A programming language is a way to give instructions to
a computer in words a human can read.
Made in 1995 by James Gosling and his team at Sun Microsystems. Oracle owns it now.
Its first name was Oak (there was an oak tree outside the office). It was later renamed
Java, after a type of coffee.
It is used for backend servers, banking systems, Android apps and big company
software.
Four words you will hear about Java, in simple terms:
Word Simple meaning
High-level You write in English-like words, not 0s and 1s.
Object-oriented You build programs out of "objects", like building
with Lego blocks. You learn this in detail later.
1 / 9
2. The problem Java solves
A computer's processor (CPU) only understands machine code, which is 0s and 1s.
Different computers understand different machine code.
In C or C++, your code is turned straight into machine code for one system. A Windows
.exe file does not run on a Mac. You must rebuild it for each system.
Java fixes this with a middle step. Its slogan is WORA: Write Once, Run Anywhere.
3. How a Java program runs (two steps)
Your code Step 1: compile Bytecode Step 2: run
Machine code
Hello.java ---> javac Hello.java ---> Hello.class ---> java Hello --->
JVM turns it into 0s and 1s
1. Compile: you run javac Hello.java . The compiler ( javac ) checks your code for
mistakes and turns it into bytecode, saved in a .class file.
2. Run: you run java Hello . The JVM reads the bytecode and turns it into machine
code for your computer. The CPU then runs it.
So Java is both compiled (step 1) and interpreted (step 2).
4. What is bytecode?
Bytecode is a middle language. A human can't easily read it, and a CPU can't run it directly.
Only the JVM understands it.
The same .class file works on Windows, Mac and Linux. This is why Java is platform
independent.
Analogy: bytecode is a book written in one common language. The JVM is a translator who
reads that book to you in your own language.
Word Simple meaning
Strongly typed Every value has a fixed type (number, text,
true/false). Java checks this before running, so
many mistakes are caught early.
Platform independent The same program runs on any operating system.
2 / 9


-------------------------------------------------------------------------------------------------

Java Notes: Videos 3 and 4 (Coder Army)
Dec 9, 2026 · ARYAK
How to use these notes
Video 3 explains variables (named boxes that hold values) and the 8 basic data types in
Java. Video 4 shows what those values look like inside the computer: bits, binary, and how
negative numbers, decimals and characters are stored.
Watch the video first, then read the notes for that video.
Type every code example yourself. Do not copy and paste.
Try the practice questions at the end without looking at the answers.
What these notes are based on: YouTube could not be opened from here, so the videos
were not watched. The lecture topics come from a public repo a student made while
following this same Coder Army playlist (Java_By_Coders_Army), where lecture 3 is
"Variables and Data Types" and lecture 4 is "How Numbers Are Stored". If the video covers
something that is missing here, comment on that spot and it will be added.
Video 3: Variables and data types
The big idea: a variable is a named box in memory that holds one value. The data type tells
Java what kind of value goes in the box and how big the box is.
1. What is a variable?
A variable is a name you give to a piece of memory so you can store a value and use it later.
Analogy: think of a labelled jar in a kitchen. The label is the variable name ( age ). What is
inside is the value ( 22 ). The jar's shape is the data type: a sugar jar can't hold milk.
int age = 22; // type: int, name: age, value: 22
Every variable line has three parts:
Part In the example Meaning
Data type int What kind of value it holds (here, a whole number)
Name age The label you use to reach the value
Value 22 What is stored right now
1 / 12
2. Declare, assign, update
int marks; // declare: make an empty box named marks
marks = 80; // assign: put 80 in the box
marks = 95; // update: throw out 80, put 95 in. Old value is gone.
int bonus = 5; // declare and assign in one line (most common)
System.out.println(marks + bonus); // prints 100
= does not mean "equals" like in maths. It means "put the value on the right into the
box on the left".
You write the type only once, when you create the variable. After that, use just the
name.
3. Rules for naming variables (identifiers)
A name you give to a variable, method or class is called an identifier.
Good habit (not a rule): use camelCase for variables. Start small, then capital letter for
each new word: totalMarks , studentName , isLoggedIn .
4. Keywords and literals
Keyword: a word Java has already reserved for itself, like int , class , public , if .
You can't use it as a name.
Literal: a fixed value written directly in code. In int age = 22; , the 22 is a literal.
Rule Allowed Not allowed
Can use letters, digits, _ and
$
total2 , user_id user-id , my name
Can't start with a digit marks1 1marks
Can't be a Java keyword myClass class , int ,
static
Case sensitive age and Age are two different
variables
2 / 12
