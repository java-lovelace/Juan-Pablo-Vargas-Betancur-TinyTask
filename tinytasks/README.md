
# TinyTasks - A Full-Stack To-Do App

`TinyTasks` is a simple, full-stack To-Do list application built for the "Crudzaso TinyTasks" challenge. The primary goal is to practice a complete vertical slice of development: from a native frontend, through a REST API, to the business logic, and finally to an in-memory data layer.

This project emphasizes clarity, separation of concerns, and testability within a minimal Spring Boot and Vanilla JavaScript architecture.

---

## ✨ Features

* **List Tasks (HU-01):** View all current tasks.
* **Create Task (HU-02):** Add a new task. Includes validation (title must be $\ge 3$ characters).
* **Toggle Task (HU-03):** Mark a task as complete or incomplete.
* **Delete Task (HU-04):** Remove a task from the list.
* **Unit Tested (HU-05):** Backend logic is validated with JUnit 5.

---

## 🛠️ Tech Stack & Architecture

This project is divided into two main components: a backend REST API and a native frontend UI.

### 1. Backend (Spring Boot)

* **Language:** Java 21
* **Framework:** Spring Boot 3.x (using Spring Web, Spring Validation)
* **Build Tool:** Maven
* **Testing:** JUnit 5 & Mockito
* **Persistence:** In-memory persistence. No database is used. Data is stored in a `ConcurrentHashMap` within a Spring `@Repository` bean and lives only as long as the application is running.

#### Backend Architecture
The backend follows a standard 3-layer architecture:

1.  **`controller`:** `TodoController` handles all incoming HTTP requests (e.g., `GET /api/todos`), validates input using DTOs (`CreateTodoRequest`), and calls the service layer.
2.  **`service`:** `TodoService` contains the core business logic (e.g., creating a new `Todo` with `done=false`, toggling the status). It is completely decoupled from the HTTP layer.
3.  **`repository`:** `TodoRepository` manages the data. It uses a `Map` for storage and an `AtomicLong` to generate unique, thread-safe IDs.
4.  **`exception`:** `GlobalExceptionHandler` intercepts custom exceptions (`TodoNotFoundException`) and validation errors, translating them into proper `404` and `400` JSON error responses.
5.  **`config`:** `WebConfig` enables CORS, allowing the frontend (on `localhost:5500`) to communicate with the backend (on `localhost:8080`).

### 2. Frontend (Vanilla JS)

* **Technologies:** HTML5, Bootstrap 5 (via CDN), and Vanilla JavaScript (ES6+).
* **No Frameworks:** The frontend is built without React, Angular, or Vue to focus on native web APIs.
* **Logic:** `app.js` handles all DOM manipulation and API communication. It uses the `fetch` API to make `GET`, `POST`, `PUT`, and `DELETE` requests to the backend.

---

## 📁 Project Structure

```

tinytasks/ (Project Root)
├─ .idea/
├─ frontend/
│   ├─ index.html     (The main UI page)
│   └─ app.js         (Frontend logic, API calls)
│
├─ tinytasks/         (The Spring Boot Backend Module)
│   ├─ src/main/java/com/crudzaso/tinytasks/
│   │   ├─ controller/  (TodoController.java)
│   │   ├─ service/     (TodoService.java)
│   │   ├─ repository/  (TodoRepository.java)
│   │   ├─ model/       (Todo.java)
│   │   ├─ dto/         (CreateTodoRequest.java)
│   │   ├─ exception/   (GlobalExceptionHandler.java, etc.)
│   │   └─ config/      (WebConfig.java)
│   ├─ src/main/resources/
│   │   └─ application.properties (server.port=8080)
│   ├─ src/test/java/com/crudzaso/tinytasks/
│   │   ├─ repository/  (TodoRepositoryTest.java)
│   │   └─ service/     (TodoServiceTest.java)
│   └─ pom.xml          (Maven dependencies)
│
└─ README.md        (You are here\!)

````

---

## 🚀 Getting Started

Follow these instructions to clone and run the project locally.

### Prerequisites

You must have the following tools installed:
* **Java 21** (or newer)
* **Maven** (usually included with IDEs like IntelliJ)
* **Node.js** (required to serve the frontend)

### Step 1: Clone the Repository

```bash
git clone https://github.com/java-lovelace/Juan-Pablo-Vargas-Betancur-TinyTask.git
cd Juan-Pablo-Vargas-Betancur-TinyTask
````

### Step 2: Run the Backend (Spring Boot)

You can run the backend from your IDE or the command line.

**From IntelliJ IDEA:**

1.  Open the project.
2.  Navigate to `tinytasks/src/main/java/com/crudzaso/tinytasks/TinytasksApplication.java`.
3.  Click the green "play" (▶️) button to run the application.

**From the Terminal:**

1.  Navigate to the backend module's root folder:
    ```bash
    cd tinytasks
    ```
2.  Run the application using the Maven wrapper:
    ```bash
    ./mvnw spring-boot:run
    ```

✅ **Check:** The backend is now running at `http://localhost:8080`.

### Step 3: Run the Frontend (Node.js)

You must serve the frontend files from a web server to avoid CORS errors.

1.  Open a **new terminal** (keep the backend terminal running\!).
2.  Navigate to the frontend folder:
    ```bash
    cd frontend
    ```
3.  Install a simple static server (we'll use `serve`):
    ```bash
    npm install -g serve
    ```
4.  Serve the files on port `5500` (as configured in the backend CORS):
    ```bash
    serve -l 5500
    ```

✅ **Check:** The frontend is now being served at `http://localhost:5500`.

### Step 4: Verify in Your Browser

Open your web browser and go to `http://localhost:5500`.

You should see the TinyTasks application. Try adding, toggling, and deleting tasks to confirm that the frontend is successfully communicating with the backend.

-----

## 🧪 Running Tests (HU-05)

The project includes unit tests for the `Repository` and `Service` layers to ensure the business logic is correct.

You can run the tests from your IDE or the command line.

**From IntelliJ IDEA:**

1.  Right-click on the `tinytasks/src/test/java` directory.
2.  Select "Run 'All Tests'".

**From the Terminal:**

1.  Make sure you are in the backend module's root folder:
    ```bash
    cd tinytasks
    ```
2.  Run the Maven test command:
    ```bash
    ./mvnw test
    ```

✅ **Check:** You should see a `BUILD SUCCESS` message, indicating all tests passed.

```
```