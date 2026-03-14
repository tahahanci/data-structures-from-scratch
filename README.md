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

## Planned Data Structures

- [ ] Linked List (Singly, Doubly)
- [ ] Stack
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
            └── array/
                └── DynamicArray.java
```
