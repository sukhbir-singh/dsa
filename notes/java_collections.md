
(a, b) -> Integer.compare(b, a) is a Java lambda expression

// Good method to print array
Arrays.toString(arr)

// sorting of array
Arrays.sort(arr);

// comparing array
Arrays.equals(arr1, arr2);

Remember that in Java type is boolean and not bool.

PriorityQueue<Double> pq = new PriorityQueue<>();
Note: by default priority queue is min heap.

To make it max heap, you have to pass the comparator.
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));

// making a priority queue where each element in 2 size array
PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

Collections.reverse(wordList);

// This is how you reset stringBuilder
StringBuilder word = new StringBuilder();
word.setLength(0);

--------------------------------------------------------------------------------
// Looping over Java Map

>> Approach 1
Map<String, Integer> map = new HashMap<>();
map.put("Apple", 1);
map.put("Banana", 2);
map.put("Orange", 3);

map.forEach((key, value) -> {
    System.out.println("Key: " + key + ", Value: " + value);
});

Note: in this first approach - remember that you cannot use local variable of method. 
You will get error like this => Line 14: error: local variables referenced from a lambda expression must be final or effectively final;

>> Approach 2

// Source - https://stackoverflow.com/a
// Posted by ScArcher2, modified by community. See post 'Timeline' for change history
// Retrieved 2025-12-13, License - CC BY-SA 4.0

Map<String, String> map = ...
for (Map.Entry<String, String> entry : map.entrySet()) {
    System.out.println(entry.getKey() + "/" + entry.getValue());
}

// Source - https://stackoverflow.com/a
// Posted by ScArcher2, modified by community. See post 'Timeline' for change history
// Retrieved 2025-12-13, License - CC BY-SA 4.0

// most useful
for (var entry : map.entrySet()) {
    System.out.println(entry.getKey() + "/" + entry.getValue());
}

>> Approach 3: You can also pass comparator as lambda directly in the collections.sort method as argument.

List<String> charStrings = new ArrayList<String>();

// Our comparator is (a, b) -> b.length() - a.length().
// If a is longer than b, then a negative number will be returned
// telling the sort algorithm to place a first. Otherwise, a positive
// number will be returned, telling it to place a second.
// This results in a longest to shortest sorted list of the strings.

Collections.sort(charStrings, (a, b) -> b.length() - a.length());   // sort by decending order of length

--------------------------------------------------------------------------------

// This is also a good example: we can also sort directly using frequency map

// Count up the occurances.
Map<Character, Integer> counts = new HashMap<>();
for (char c : s.toCharArray()) {
    counts.put(c, counts.getOrDefault(c, 0) + 1);
}

// Make a list of the keys, sorted by frequency.
List<Character> characters = new ArrayList<>(counts.keySet());        
Collections.sort(characters, (a, b) -> counts.get(b) - counts.get(a));

- Remember that valueSet() method does not exist in java for hash map. Only keyset and entryset exists.

- ArrayList has one useful method to remove the last element. This is quite useful in recursion questions.
Useful Method: list.removeLast(); // Introduced in Java 21, so it won't work in older java versions
Instead of this method use: list.remove(list.size()-1);


--------------------------------------------------------------------------------

- This is important for priority queue implementation in questions. For using it as maxHeap:
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

- Remember this: The LinkedList class provided in the Java Collections Framework (specifically java.util.LinkedList) is a doubly linked list implementation. 

- How to sort two dimentional array?
> int[][] intervals;
> Arrays.sort(intervals, (arr1, arr2) -> arr1[0] - arr2[0]);

Important:
- In Java, you can define List<int[]> res = new ArrayList<>(); because arrays are objects, which makes them reference types. 
- While Java Generics do not allow primitive types (like int) as type parameters, they fully support reference types, including array types.


- You can directly convert list to array using helper method.
List<int[]> res = new ArrayList<>();
res.add(new int[]{1,4});
int[][] final = res.toArray(new int[res.size()][]);

List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
Integer[] objArray = list.toArray(new Integer(list.size()));

Note: In list.toArray method you have to pass the new array as argument because by default this method return Object array if you don't pass the argument. If argument is passed that type array is returned.

- SimpleEntry
java.util.AbstractMap.SimpleEntry<K,V> is a mutable implementation of the Map.Entry interface in Java, used to store a single key-value pair. It provides methods like getKey(), getValue(), and setValue(V value) to access and modify pair data, facilitating custom map implementations or returning map entries.
- AbstractMap.SimpleEntry<K, V> is used to maintain a key and a value entry. The value can be changed using the setValue method.


--------------------------------------------------------------------------------

- (Research this point) I read somewhere that Stack is deprecated in Java after Java 11. So instead you should use newer collection libraries like 
Deque<Integer> stack = new ArrayDeque<>();
See: https://leetcode.com/problems/flatten-nested-list-iterator/solutions/80147/Simple-Java-solution-using-a-stack-with-explanation/comments/165585/


- Yes, I'm sure! While Deque stands for "double-ended queue," the interface was specifically designed to replace the legacy Stack class, so it includes push(e), pop(), and peek() as part of its official API.
In the Deque interface:
push(e) is an alias for addFirst(e).
pop() is an alias for removeFirst().
peek() is an alias for peekFirst().

https://docs.oracle.com/javase/8/docs/api/java/util/ArrayDeque.html

--------------------------------------------------------------------------------

#### Important Learning For Set with Custom Class

- We need to implement two methods: equals and hashCode, then only two objects places in the set will be recognized as same. See Example below.

@Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Point)) return false;
    Point point = (Point) o;
    return r == point.r && c == point.c;
}

@Override
public int hashCode() {
    return java.util.Objects.hash(r, c);
}

Note: For hashcode method implementation, this is a good method: java.util.Objects.hash(...obj); You can pass any number of arguments in this method. It behavours like you have added all those values in an array and called - Arrays.hashCode(arr)

--------------------------------------------------------------------------------

- Remember that java donot hava Pair class inbuilt. Pair class is present in JavaFX library which is GUI library and is not present by default.

--------------------------------------------------------------------------------

# How to convert List to Array

int[] result = new int[sequence.size()];
for (int i = 0; i < sequence.size(); i++) {
    result[i] = sequence.get(i);
}
return result;

return sequence.stream().mapToInt(Integer::intValue).toArray();

--------------------------------------------------------------------------------

Prefer using util class for arrays:
int[] color = new int[n];
Arrays.fill(color, -1);

--------------------------------------------------------------------------------

# Remember that Map.get returns null if key is not present and does not throw exception

jshell> Map<Integer, Integer> mp = new HashMap<>();
mp ==> {}

jshell> mp
mp ==> {}

jshell> mp.put(1,33)
$40 ==> null

jshell> mp.get(1)
$41 ==> 33

jshell> mp.get(34)
$42 ==> null

--------------------------------------------------------------------------------

- For deleting all keys from set use .clear method.

Set<Integer> prefixes = new HashSet<>();
prefixes.clear();

- Remember: I keep on doing this mistake. In map, for checking if a particular key is present or not, the method name is "containsKey()" and not "contains".

# Easiest way to reverse an string

String original = "Hello";
String reversed = new StringBuilder(original).reverse().toString();
System.out.println(reversed); // Output: olleH


# Remember: Collections.reverse(list) -> do not return any value. it just sorts list in-place.

# Example:
Sorting string of words by length

Arrays.sort(words, (w1, w2) -> w1.length() - w2.length());
System.out.println(Arrays.toString(words));


// better way to delete character from string
StringBuilder temp = new StringBuilder(word);
temp.deleteCharAt(i);
String predecessor = temp.toString();


- For storing unique combinations of few integers, you can use set of list type. 

Example:

Set<List<Integer>> st = new HashSet<>();

jshell> List<Integer> l1 = new ArrayList<>();
jshell> l1.add(1)
jshell> l1.add(2)
jshell> l1.add(3)
jshell> st.add(l1)
$7 ==> true

jshell> st
st ==> [[1, 2, 3]]

jshell> List<Integer> l2 = new ArrayList<>();
jshell> List<Integer> l3 = new ArrayList<>()
jshell> l2.add(3)
jshell> l2.add(23)
jshell> l3.add(1)
jshell> l3.add(2)
jshell> l3.add(3)

jshell> l1
l1 ==> [1, 2, 3]

jshell> l2
l2 ==> [3, 23]

jshell> l3
l3 ==> [1, 2, 3]

jshell> st
st ==> [[1, 2, 3]]

jshell> st.add(l2)
$20 ==> true

jshell> st
st ==> [[1, 2, 3], [3, 23]]

jshell> st.add(l3)
$22 ==> false

jshell> st
st ==> [[1, 2, 3], [3, 23]]


# Both Methods work for defining Array

jshell> int[] arr = new int[] {2,4}
arr ==> int[2] { 2, 4 }

jshell> int[] arr2 = {4,6,2}
arr2 ==> int[3] { 4, 6, 2 }


# Important: Different ways to convert array to list

int[] primitiveArray = {1, 2, 3};

List<Integer> list = Arrays.stream(primitiveArray)
                           .boxed() // Converts int to Integer
                           .collect(Collectors.toList());

Integer[] arr = {nums[i], nums[j], nums[k]}; // Make sure to use Integer[] and not int[]
List<Integer> list = new ArrayList<>();
Collections.addAll(list, arr);


# How to set particular character in a string

1. Using StringBuilder

String original = "Java";
StringBuilder sb = new StringBuilder(original);

// Change character at index 2 to 'v'
sb.setCharAt(2, 'v'); 

String result = sb.toString();
System.out.println(result); // Output: Java


2. Substring

String original = "Bate";
int index = 2;
char newChar = 't';

// Combine characters before and after the target index
String result = original.substring(0, index) + newChar + original.substring(index + 1);
System.out.println(result); // Output: Bite

# How to Define Double ended queue in Java
Deque<Integer> dq = new ArrayDeque<>();

>> Methods: (First, Last - remove, add, get)
addFirst, addLast, add, offerFirst, offerLast, offer, removeFirst, remove, removeLast, pollFirst, poll, pollLast, getFirst, element, getLast, peekFirst, peek, peekLast


# Binary Search exists in collections class
int index = Collections.binarySearch(list, num);

Returns:
the index of the search key, if it is contained in the list; otherwise,  (-(insertion point) - 1). The insertion point is defined as the point at which the key would be inserted into the list: the index of the first element greater than the key, or list.size() if all elements in the list are less than the specified key. Note that this guarantees that the return value will be >= 0 if and only if the key is found.

// If the element is not found, binarySearch returns: -(insertion_point) - 1
if (idx < 0) {
    idx = -(idx + 1);
}

- startsWith is useful in many string operations.
word1.startsWith(word2)

// How to create clone of array, here n = size of array
int[] temp = Arrays.copyOf(dist, n);

## Useful

This returns integer like 0, positive or negative showing comparision value of i and j. This is useful in comparator methods.
Integer.compare(i, j);


# TreeMap
Quite Useful Data Structure

In Java, TreeMap (java.util.TreeMap) is used to store unique key-value pairs in sorted key order using a self-balancing Red-Black tree. It guarantees O(log n) time complexity for put(), get(), remove(), and containsKey() operations

TreeMap mostly gets used for these methods -
Nearest-key lookups: Finds closest matches using floorKey(), ceilingKey(), lowerKey(), higherKey(), firstEntry(), and lastEntry().

- Remember: You should get hint when in question, you are asked to find ceiling key (just greater than or equal key) or floor key (just smaller or equal key). In these cases, utility methods of TreeMap are very useful.



