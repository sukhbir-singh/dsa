
double scientificValue = 1e6; // Represents 1 * 10^6
double result = Math.pow(10, 6);


// checking if divisible double numbers are perfectly divisible or not

public static boolean isPerfectDivision(double dividend, double divisor) {
    // Check for division by zero or invalid inputs (NaN, Infinity)
    if (divisor == 0.0 || Double.isNaN(dividend) || Double.isNaN(divisor) || Double.isInfinite(dividend) || Double.isInfinite(divisor)) {
        return false; // Or handle as appropriate for your use case
    }

    double remainder = dividend % divisor;
    
    // Define a small tolerance (epsilon)
    double epsilon = 1e-9; // 0.000000001
    
    // Check if the remainder is close enough to zero
    return Math.abs(remainder) < epsilon;
}

// Example Usage:
System.out.println(isPerfectDivision(10.0, 5.0)); // true
System.out.println(isPerfectDivision(1.0, 0.1));   // true (handles precision error)
System.out.println(isPerfectDivision(10.0, 3.0)); // false

// For dynamic string and characters concatinations. use string builder.

StringBuilder sb = new StringBuilder();
sb.append(ch);
sb.toString();

// java substring method - remember that endIndex is excluded.
str.substring(int beginIndex, int endIndex)

// Java method reference
The :: syntax is a method reference operator introduced in Java 8. It provides a concise way to refer to a method without executing it immediately or providing its implementation details (which is the purpose of a lambda expression).
The :: operator allows you to treat a method name as a value that can be passed around to methods that expect a functional interface (like the function expected by Comparator.comparingInt()).

Comparator<Movie> yearDescendingComparator = Comparator.comparingInt(Movie::getYear).reversed();

Remember, Strings are Immutable!

Character.isDigit(ch) -> To check if character is digit or not.

- (Very Important) In Java, -5%2 == -1 and not 1. Please remember this.

- In m^n power question, remember to handle case when power is zero.

- Maths: In a string of digits, there are n/2 odd places and (n+1)/2 even places. both with floor value.

- In java, one good way to write big integers those are powers of 10 is by using e. But remember that it will always return double.
Shortcut for remembering e = 10^

So in this Example:-

1e9 has value: 1 x 10^9 (one billion, or 1,000,000,000). Data Type: By default, it is a double.
10e9 has value: 10 x 10^9 (ten billion, or 10,000,000,000).

So if question asked -  answer modulo 10^9 + 7 => You should do ans % (1e9 + 7)

- Very nice way to initialize an array
int[] lastPos = { -1, -1, -1 };

- In Java, a TreeMap is a specialized collection used to store key-value pairs in a sorted order based on their keys. It is part of the java.util package and implements the NavigableMap and SortedMap interfaces.
- Maintaining Sorted Data: Keys are automatically sorted in their natural order (e.g., alphabetically for Strings or numerically for Integers) or according to a custom comparator provided at creation.
- Internal Structure: It uses a Red-Black Tree (a self-balancing binary search tree) to store data.
- Time Complexity: Basic operations like put(), get(), and remove() have a guaranteed O(log n) time complexity.

Example: Map<Integer, String> studentMap = new TreeMap<>();

- Priority queue with customer comparator:
// Create a priority queue (min-heap) to store nodes
PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);

- Useful method for filling an array with constant number:
Arrays.fill(row, -1);

- enum is also very useful in many implementations. use it like this: Index.GOOD
enum Index {
    GOOD,
    BAD,
    UNKNOWN,
}

- Good code using helper method:
int[] jumps = new int[len];
Arrays.fill(jumps, Integer.MAX_VALUE);

- Jshell is the program used for executing line by line java on terminal.

- Do not use Pair in java, as it requires additional library and is not present bydefault.

> How to check java version in code?
String version = System.getProperty("java.version");
System.out.println("Java Version: " + version);


## Important
Use records instead of POJO class in java. Remember it is immutable.
Java Records, introduced in Java 16, are built directly into the language. They are designed for "data carrier" classes where the data is not intended to change after the object is created.

Otherwise in production systems, prefer Lombok library, which provides lots of useful annotations like @Data, @NoArgConstruction, etc.

Example: 
// That's it! One line defines everything.
public record User(String name, int age) {}

// --- How to use it ---
public class RecordDemo {
    public static void main(String[] args) {
        User user = new User("Alice", 30);

        // Accessors do NOT use 'get' prefix
        System.out.println(user.name()); // Output: Alice
        System.out.println(user.age());  // Output: 30

        // Records automatically provide useful toString(), equals(), and hashCode()
        System.out.println(user); // Output: User[name=Alice, age=30]
    }
}

// Useful built-in method for converting given Integer to binary format
Integer.toBinaryString(num)


Important: In java you can also have a record with 3 elements. like this - 

// Defining a record with 3 fields
public record Point3D(int x, int y, int z) {}

// Alternative example with mixed data types
public record Product(String id, String name, double price) {}


public class Main {
    public static void main(String[] args) {
        // 1. Initialize the record with three values
        Point3D point = new Point3D(10, 20, 30);

        // 2. Access values using the auto-generated getter methods
        System.out.println("X coordinate: " + point.x());
        System.out.println("Y coordinate: " + point.y());
        System.out.println("Z coordinate: " + point.z());

        // 3. Built-in toString() automatically formats all three values
        System.out.println(point); // Prints: Point3D[x=10, y=20, z=30]
    }
}


// Learning - each on right side has to be explicitely converted to long otherwise they will default adds up as int and integer overflow will be observed.
long sum = (long)nums[i] + (long)nums[j] + (long)nums[k] + (long)nums[l];

- You can use like this when you have to save multiple integers together. I mean int[]
private Map<int[], List<int[]>> graph;

- Two ways to convert number to long:
(long)nums[i]*2  OR  nums[i]*2L

- Useful shortcut in many questions
long modValue = (long) 1e9 + 7;

- useful util method.
public int hashCode() {
    return java.util.Objects.hash(r, c);
}


