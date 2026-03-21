# Data Structures from Scratch

A Java implementation of well-known data structures built from the ground up, without relying on standard library collections.

## Project

- **Language:** Java 25
- **Build:** Maven
- **Package:** `com.hanci.data`

## Implemented Data Structures

### Array

| Structure | Class | Package |
|-----------|-------|---------|
| Dynamic Array | `DynamicArray` | `com.hanci.data.array` |

### Stack

| Structure | Class | Package |
|-----------|-------|---------|
| Min Stack | `MinStack` | `com.hanci.data.stack` |

#### DynamicArray

A resizable array backed by a fixed-size primitive `int[]`. Automatically grows (2x) when full and shrinks (0.5x) when usage drops to 25% of capacity.

**Operations:**

| Method | Description | Time Complexity |
|--------|-------------|-----------------|
| `get(index)` | Get element at index (supports negative indexing) | O(1) |
| `set(index, value)` | Set element at index | O(1) |
| `pushBack(value)` | Append element to end | O(1) amortized |
| `popBack()` | Remove and return last element | O(1) amortized |
| `insertAt(index, value)` | Insert element at given index | O(n) |
| `removeAt(index)` | Remove and return element at index | O(n) |
| `size()` | Number of elements | O(1) |
| `capacity()` | Current internal capacity | O(1) |
| `isEmpty()` | Whether the array is empty | O(1) |
| `print()` | Print array contents with size and capacity | O(n) |

**Resizing strategy:**
- Doubles capacity when `size == capacity`
- Halves capacity when `size == capacity / 4` (minimum capacity: 4)

---

#### MinStack

A stack that supports retrieving the minimum element in constant time, using an auxiliary stack to track minimums.

**Operations:**

| Method | Description | Time Complexity |
|--------|-------------|-----------------|
| `push(val)` | Push element onto the stack | O(1) |
| `pop()` | Remove top element | O(1) |
| `top()` | Return top element without removing | O(1) |
| `getMin()` | Return the minimum element | O(1) |

**Implementation detail:** A secondary `minimumElements` stack stores the current minimum at each state. On `push`, the value is added to the min stack only if it is less than or equal to the current minimum. On `pop`, if the removed value equals the current minimum, it is also popped from the min stack.

---

## Planned Data Structures

- [ ] Linked List (Singly, Doubly)
- [ ] Queue
- [ ] Hash Table
- [ ] Binary Search Tree
- [ ] Heap / Priority Queue
- [ ] Graph

## Getting Started

```bash
# Build the project
mvn compile

# Run tests
mvn test
```

## Structure

```
src/
└── main/
    └── java/
        └── com/hanci/data/
            ├── array/
            │   └── DynamicArray.java
            └── stack/
                └── MinStack.java
```
