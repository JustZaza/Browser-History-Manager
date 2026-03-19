# 🌐 Browser History Manager (Doubly Linked List – Java)

## 📌 Project Overview

The **Browser History Manager** is a Java application that simulates how a web browser handles navigation between pages using a **Doubly Linked List**.

It allows users to:

* Visit new web pages
* Navigate backward and forward
* View browsing history

This project demonstrates how **linked lists are used in real-world systems**, such as browser navigation.

---

# 🧠 Data Structure Used

## Doubly Linked List

A **Doubly Linked List** allows traversal in both directions using two pointers:

```id="y8n8i7"
[Page A] ⇄ [Page B] ⇄ [Page C] ⇄ [Page D]
```

Each node contains:

```id="6gclx7"
PageNode
│
├── url
├── next  → next page
└── prev  → previous page
```

---

# ⚙️ Features

### 🔹 Visit Page

Adds a new page to the history.

* Clears forward history
* Inserts the page after the current position

---

### 🔹 Go Back

Moves to the previous page in history.

---

### 🔹 Go Forward

Moves to the next page in history (if available).

---

### 🔹 Get Current Page

Returns the current page the user is viewing.

---

### 🔹 Display History

Displays all pages from the beginning, highlighting the current page.

---

# 📂 Project Structure

```id="mbg0l6"
BrowserHistoryManager
│
├── PageNode.java
├── BrowserHistory.java
└── Main.java
```

---

# 🖥️ Example Output

```id="m5p1vl"
Initial History:
google.com -> youtube.com -> [github.com] -> null

Going back:
Current: youtube.com
Current: google.com

Check current page:
Current Page: google.com

Going forward:
Current: youtube.com

Visit new page:
(Forward history cleared)

Trying forward again:
No forward page

Final History:
google.com -> youtube.com -> [stackoverflow.com] -> null
```

---

# ⚠️ Key Logic

### Forward History Deletion

When visiting a new page after going back:

```id="r6d86e"
Before:
A ⇄ B ⇄ C ⇄ D
        ↑
     current

Visit E

After:
A ⇄ B ⇄ C ⇄ E
```

👉 All forward pages are removed.

---

# ⏱️ Time Complexity

| Operation       | Complexity |
| --------------- | ---------- |
| Visit Page      | O(1)       |
| Go Back         | O(1)       |
| Go Forward      | O(1)       |
| Display History | O(n)       |

---

# 🚀 How to Run

1. Clone the repository:

```id="e2mnb7"
git clone https://github.com/JustZaza/browser-history-manager.git
```

2. Open in your preferred IDE (IntelliJ, Eclipse, VS Code)

3. Compile and run:

```id="d4i0qg"
Main.java
```

---

# 🎯 Learning Objectives

This project helps you understand:

* Doubly Linked Lists
* Pointer manipulation (prev & next)
* Real-world navigation systems
* Efficient O(1) operations
* Edge case handling (no previous / no forward page)

---

# 🔮 Future Improvements

* Limit history size (e.g., last 10 pages)
* Add multiple browser tabs
* Store timestamps for each visit
* Implement search functionality
* Convert to GUI application

---

# 📚 Concepts Practiced

* Data Structures (Linked Lists)
* Java OOP
* Algorithm design
* Memory references

---

# 👨‍💻 Author

Developed by **Azande Chamu** as part of learning **Data Structures and Algorithms in Java**.
