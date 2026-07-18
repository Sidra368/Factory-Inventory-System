# Smart Factory & Inventory Management System

A comprehensive Java desktop application designed to manage, track, and simulate automated factory operations and warehouse inventory levels. Built using Java Swing, this system bridges a graphical management dashboard with advanced Java concepts like multi-threading (concurrency) to simulate live production line tasks and inventory reservations safely.

The project models the interaction between production lines, required raw items, pending tasks, and finished products.

## 🚀 Key Features

* **Inventory CRUD Operations:** Add, update, delete, and view warehouse items dynamically through specialized GUI forms.
* **Automated Task Scheduling:** Add production tasks with structural tracking including dates, dynamic text filtering by status, and full task cancellation workflows.
* **Thread-Safe Material Reservation:** Uses `synchronized` methods to inspect raw item levels, lock ingredients required for production, dynamically deduct stock during operations, and increment finished product totals upon task completion.
* **Multi-threaded Production Simulation:** Simulates time-consuming product manufacturing asynchronously using `Thread.sleep()` to represent operations on physical lines.
* **Robust File Logging & Exception Handling:** Features a custom `ExceptionLogger` that automatically catches errors programmatically and appends structured time-stamped descriptions into an external `error.txt` file.

## 🛠️ Tech Stack & Architecture

* **Language & Framework:** Java & Java Swing / AWT (GridBagLayout, BorderLayout).
* **Concurrency:** Java Threads, Synchronized Resource Locking, and Concurrent State Control.
* **Core Logic Patterns:** Singleton-like data management via the `Factory` orchestration class.
* **Data Persistence:** File I/O reading automated `.csv` layout states upon launch.
