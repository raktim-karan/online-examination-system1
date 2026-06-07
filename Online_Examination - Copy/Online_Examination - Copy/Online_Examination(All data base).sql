use onlineexamdb;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    username VARCHAR(100),
    password VARCHAR(100),
    role VARCHAR(20)
);

INSERT INTO users (name, username, password, role)
VALUES ('Amit Kumar Shaw', 'Amit_admin', 'admin123', 'admin');

UPDATE users SET role='admin' WHERE username='Amit_admin';
UPDATE users SET role='student' WHERE role IS NULL;

SELECT * FROM users;

CREATE TABLE results (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100),
    score INT
);

SELECT * FROM results;

INSERT INTO results (username, score)
VALUES
('amit123', 85),
('rahul456', 60),
('riya789', 30);

ALTER TABLE results ADD exam_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE results ADD subject VARCHAR(100);

SELECT users.name, users.username, results.score FROM users JOIN results ON users.username = results.username;

CREATE TABLE questions (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question TEXT,
    option1 VARCHAR(255),
    option2 VARCHAR(255),
    option3 VARCHAR(255),
    option4 VARCHAR(255),
    correct_answer VARCHAR(255),
    subject VARCHAR(50)
);


INSERT INTO questions (question, option1, option2, option3, option4, correct_answer, subject) VALUES

("Which of the following is the correct way to declare a variable in Java?",
 "int x = 5;","x int = 5;","integer x = 5;","var x: int = 5;","int x = 5;","Java"),
 
 ("What is the default value of a boolean variable in Java?",
 "true","false","null","0","false","Java"),

("Which keyword is used to define a constant in Java?",
 "const","constant","final","static","final","Java"),

("Which of the following is NOT a primitive data type in Java?",
 "int","boolean","String","char","String","Java"),

("What does the 'static' keyword mean in Java?",
 "The method cannot be overridden",
 "The member belongs to the class rather than any instance",
 "The variable cannot be changed",
 "The class cannot be inherited",
 "The member belongs to the class rather than any instance",
 "Java"),

("Which method is the entry point of a Java program?",
 "public void start()",
 "public static void main(String[] args)",
 "public int main()",
 "static void run()",
 "public static void main(String[] args)",
 "Java"),

("What is the result of 10 % 3 in Java?",
 "3","1","0","3.33","1","Java"),

("Which of the following is used to create an object in Java?",
 "create","object","new","alloc","new","Java"),

("What is the parent class of all Java classes?",
 "Base","Super","Object","Root","Object","Java"),

("Which access modifier makes a member accessible only within the same class?",
 "public","protected","default","private","private","Java"),

("What is the size of an int in Java?",
 "8 bits","16 bits","32 bits","64 bits","32 bits","Java"),

("Which loop is guaranteed to execute at least once in Java?",
 "for loop","while loop","do-while loop","foreach loop","do-while loop","Java"),

("What is the correct syntax for a single-line comment in Java?",
 "# comment","/* comment */","// comment","-- comment","// comment","Java"),

("Which interface must be implemented to allow a class to be used in a for-each loop?",
 "Iterable","Serializable","Comparable","Cloneable","Iterable","Java"),

("What will 'System.out.println(5 + 3 + \"Java\")' print?",
 "53Java","8Java","Java53","Java8","8Java","Java"),

("Which exception is thrown when dividing an integer by zero in Java?",
 "NullPointerException","ArithmeticException","IllegalArgumentException","NumberFormatException","ArithmeticException","Java"),

("What does JVM stand for?",
 "Java Variable Machine","Java Visual Manager","Java Virtual Machine","Java Verified Module","Java Virtual Machine","Java"),

("Which collection class allows duplicate elements and maintains insertion order?",
 "HashSet","TreeSet","ArrayList","HashMap","ArrayList","Java"),

("What is polymorphism in Java?",
 "Hiding the implementation details",
 "Creating multiple classes",
 "The ability of an object to take many forms",
 "Dividing a program into methods",
 "The ability of an object to take many forms",
 "Java"),

("Which keyword is used to inherit a class in Java?",
 "implements","extends","inherits","super","extends","Java"),

("What is the difference between '==' and '.equals()' when comparing strings?",
 "There is no difference",
 "'==' compares references; '.equals()' compares content",
 "'.equals()' compares references; '==' compares content",
 "Both compare memory addresses",
 "'==' compares references; '.equals()' compares content",
 "Java"),

("Which of the following is an abstract data type in Java?",
 "int","double","Interface","char","Interface","Java"),

("What is the purpose of the 'super' keyword in Java?",
 "To call the current class constructor",
 "To reference the parent class members",
 "To override a method",
 "To create a static method",
 "To reference the parent class members",
 "Java"),

("Which Java keyword is used to handle exceptions?",
 "handle","catch","rescue","except","catch","Java"),

("What is autoboxing in Java?",
 "Automatically casting between classes",
 "Automatic conversion between primitive types and their wrapper classes",
 "Automatically creating objects",
 "Packaging code into modules",
 "Automatic conversion between primitive types and their wrapper classes",
 "Java"),

("Which method is called when an object is about to be garbage collected?",
 "destroy()","delete()","finalize()","dispose()","finalize()","Java"),

("What does the 'transient' keyword do in Java?",
 "Prevents a variable from being serialized",
 "Makes a variable thread-safe",
 "Declares a constant variable",
 "Marks a variable as volatile",
 "Prevents a variable from being serialized",
 "Java"),

("Which of the following correctly declares a two-dimensional array in Java?",
 "int arr[][] = new int[3][3];",
 "int arr = new int[3,3];",
 "int[3][3] arr;",
 "array int[3][3] arr;",
 "int arr[][] = new int[3][3];",
 "Java"),

("What is the output of: int x = 5; System.out.println(x++);",
 "6","5","4","Compile error","5","Java"),

("Which of the following is used to implement multiple inheritance in Java?",
 "extends","abstract class","implements (with interfaces)","super","implements (with interfaces)","Java"),

("What is the default value of an int array element in Java?",
 "null","undefined","1","0","0","Java"),

("Which of the following is a checked exception in Java?",
 "NullPointerException",
 "ArrayIndexOutOfBoundsException",
 "IOException",
 "StackOverflowError",
 "IOException",
 "Java"),

("What is a lambda expression in Java?",
 "A type of loop",
 "An anonymous function that can be used as a value",
 "A special constructor",
 "A type of variable declaration",
 "An anonymous function that can be used as a value",
 "Java"),

("Which collection does not allow null keys or null values?",
 "HashMap","LinkedHashMap","TreeMap","Hashtable","Hashtable","Java"),

("What is the purpose of the 'synchronized' keyword in Java?",
 "To speed up execution",
 "To ensure only one thread executes a block at a time",
 "To connect to a database",
 "To import a package",
 "To ensure only one thread executes a block at a time",
 "Java");
 
 INSERT INTO questions (question, option1, option2, option3, option4, correct_answer, subject) VALUES

("What is a data structure?",
 "A way to store and organize data efficiently",
 "A programming language feature",
 "A type of database",
 "A hardware component",
 "A way to store and organize data efficiently",
 "Data Structure"),

("Which data structure uses LIFO principle?",
 "Queue","Stack","Linked List","Tree","Stack","Data Structure"),

("Which data structure uses FIFO principle?",
 "Stack","Tree","Queue","Graph","Queue","Data Structure"),

("What is time complexity of accessing array element?",
 "O(n)","O(log n)","O(n^2)","O(1)","O(1)","Data Structure"),

("In singly linked list, node contains:",
 "Only data",
 "Data and pointer to next",
 "Data and previous pointer",
 "Only pointer",
 "Data and pointer to next",
 "Data Structure"),

("Worst case of Binary Search?",
 "O(1)","O(n)","O(log n)","O(n log n)","O(log n)","Data Structure"),

("Traversal root-left-right is:",
 "Inorder","Postorder","Preorder","Level-order","Preorder","Data Structure"),

("BST property is:",
 "Left > parent > right",
 "Left < parent < right",
 "All equal",
 "Level sorted",
 "Left < parent < right",
 "Data Structure"),

("Max nodes in binary tree height h?",
 "2h","2h-1","2^h","2^(h+1)-1","2^(h+1)-1","Data Structure"),

("Best for recursion?",
 "Queue","Array","Stack","Linked List","Stack","Data Structure"),

("Hash table insertion avg complexity?",
 "O(n)","O(log n)","O(n^2)","O(1)","O(1)","Data Structure"),

("Best avg sorting?",
 "Bubble","Selection","Merge","Insertion","Merge","Data Structure"),

("Heap is:",
 "Sorted array",
 "Complete binary tree",
 "Hash table",
 "Linked list",
 "Complete binary tree",
 "Data Structure"),

("Min heap root?",
 "Largest","Median","Smallest","Random","Smallest","Data Structure"),

("Bubble sort worst case?",
 "O(n)","O(n log n)","O(n^2)","O(log n)","O(n^2)","Data Structure"),

("Graph traversal using queue?",
 "DFS","BFS","Dijkstra","Prim","BFS","Data Structure"),

("AVL tree is:",
 "No cycle graph",
 "Self balancing BST",
 "Two child tree",
 "Insertion tree",
 "Self balancing BST",
 "Data Structure"),

("Circular linked list?",
 "No nodes",
 "Last points to first",
 "Circular data",
 "Circle arranged",
 "Last points to first",
 "Data Structure"),

("Not stack application?",
 "Expression eval","Undo","CPU scheduling","Backtracking","CPU scheduling","Data Structure"),

("Merge sort space?",
 "O(1)","O(log n)","O(n)","O(n^2)","O(n)","Data Structure"),

("Graph without cycles?",
 "Complete","Connected","DAG","Bipartite","DAG","Data Structure"),

("BST inorder gives?",
 "Random","Descending","Ascending","Level","Ascending","Data Structure"),

("Priority queue uses?",
 "Array","Stack","Linked List","Heap","Heap","Data Structure"),

("Hashing is:",
 "Sorting",
 "Mapping keys",
 "Tree traversal",
 "Balancing",
 "Mapping keys",
 "Data Structure"),

("Collision means?",
 "Same index",
 "Not found",
 "Table full",
 "Duplicate",
 "Same index",
 "Data Structure"),

("Shortest path algo?",
 "DFS","BFS","Dijkstra","Kruskal","Dijkstra","Data Structure"),

("Degree of node?",
 "Depth","Children count","Height","Level","Children count","Data Structure"),

("Quick sort uses?",
 "DP","Greedy","Divide & Conquer","Backtracking","Divide & Conquer","Data Structure"),

("Sparse matrix?",
 "All non-zero","Mostly zero","One row","Sorted","Mostly zero","Data Structure"),

("In-place sort?",
 "Merge","Counting","Quick","Radix","Quick","Data Structure"),

("Balanced BST search?",
 "O(1)","O(n)","O(log n)","O(n^2)","O(log n)","Data Structure"),

("Linked list preferred when?",
 "Random access",
 "Frequent insert/delete",
 "Low memory",
 "Sorting",
 "Frequent insert/delete",
 "Data Structure"),

("Hierarchical structure?",
 "Queue","Stack","Tree","Array","Tree","Data Structure"),

("Deque is?",
 "Front insert only",
 "Both ends",
 "Priority queue",
 "Sorted queue",
 "Both ends",
 "Data Structure"),

("Insertion sort best case?",
 "O(n^2)","O(n log n)","O(log n)","O(n)","O(n)","Data Structure");

SELECT * FROM questions;

SELECT * FROM results;

INSERT INTO results (username, score)
VALUES ('Amit_admin', 85);

SELECT username FROM users;
SELECT username FROM results;