// TinyTasks Frontend Logic
// Connects to the Spring Boot API

document.addEventListener('DOMContentLoaded', () => {

    // API Base URL
    const API_URL = 'http://localhost:8080/api/todos';

    // DOM Elements
    const taskList = document.getElementById('task-list');
    const taskForm = document.getElementById('task-form');
    const taskInput = document.getElementById('task-input');
    const errorDisplay = document.getElementById('error-display');

    // Fetches all tasks from the API and renders them.
    const fetchAndRenderTasks = async () => {
        try {
            const response = await fetch(API_URL);
            if (!response.ok) {
                throw new Error('Could not fetch tasks.');
            }
            const tasks = await response.json();
            renderTaskList(tasks);
        } catch (error) {
            showError(error.message);
        }
    };

    // Renders the list of tasks into the UL element.
    const renderTaskList = (tasks) => {
        // Clear current list
        taskList.innerHTML = '';

        if (tasks.length === 0) {
            taskList.innerHTML = '<li class="list-group-item text-center text-muted p-3">No tasks yet. Add one!</li>';
            return;
        }

        tasks.forEach(task => {
            const li = document.createElement('li');
            li.className = 'list-group-item d-flex justify-content-between align-items-center';
            li.dataset.id = task.id; // Store ID on the element

            // Add 'done' style if completed
            const span = document.createElement('span');
            span.textContent = task.title;
            if (task.done) {
                span.classList.add('task-done');
            }

            // Button container
            const div = document.createElement('div');

            // Toggle Button
            const toggleButton = document.createElement('button');
            toggleButton.className = `btn btn-sm ${task.done ? 'btn-outline-secondary' : 'btn-outline-success'} me-2`;
            toggleButton.innerHTML = task.done ? '<i class="bi bi-arrow-counterclockwise"></i>' : '<i class="bi bi-check-lg"></i>';
            toggleButton.classList.add('toggle-btn'); // Add class to identify

            // Delete Button
            const deleteButton = document.createElement('button');
            deleteButton.className = 'btn btn-sm btn-outline-danger';
            deleteButton.innerHTML = '<i class="bi bi-trash"></i>';
            deleteButton.classList.add('delete-btn'); // Add class to identify

            div.appendChild(toggleButton);
            div.appendChild(deleteButton);

            li.appendChild(span);
            li.appendChild(div);
            taskList.appendChild(li);
        });
    };

    // Handles the new task form submission (POST).
    const handleFormSubmit = async (e) => {
        e.preventDefault(); // Stop default form submission
        const title = taskInput.value.trim();

        if (!title) return; // redundant, but safe

        try {
            const response = await fetch(API_URL, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({ title: title })
            });

            if (response.status === 400) {
                // Handle validation error
                const errorData = await response.json();
                throw new Error(errorData.error);
            }
            if (!response.ok) {
                throw new Error('Failed to create task.');
            }

            // Success
            taskInput.value = ''; // Clear input
            hideError();
            await fetchAndRenderTasks(); // Refresh list
        } catch (error) {
            showError(error.message);
        }
    };

    // Handles clicks on the task list (for Toggle and Delete).
    // Uses event delegation.
    const handleListClick = async (e) => {
        // Find the button that was clicked, or its parent button
        const toggleBtn = e.target.closest('.toggle-btn');
        const deleteBtn = e.target.closest('.delete-btn');

        if (!toggleBtn && !deleteBtn) return; // Clicked elsewhere

        // Find the parent <li> element to get the ID
        const li = e.target.closest('li');
        const id = li.dataset.id;

        try {
            let response;
            if (toggleBtn) {
                // Handle Toggle (PUT)
                response = await fetch(`${API_URL}/${id}/toggle`, {
                    method: 'PUT'
                });
            } else if (deleteBtn) {
                // Handle Delete (DELETE)
                response = await fetch(`${API_URL}/${id}`, {
                    method: 'DELETE'
                });
            }

            if (!response.ok) {
                // Handle 404 Not Found (or other errors)
                const errorData = await response.json();
                throw new Error(errorData.error || 'Operation failed.');
            }

            hideError();
            await fetchAndRenderTasks(); // Refresh list

        } catch (error) {
            showError(error.message);
        }
    };

    // Shows an error message in the error display.
    const showError = (message) => {
        errorDisplay.textContent = message;
        errorDisplay.classList.remove('d-none');
    };

    // Hides the error display.
    const hideError = () => {
        errorDisplay.classList.add('d-none');
    };


    // --- Initialization ---

    // Add event listeners
    taskForm.addEventListener('submit', handleFormSubmit);
    taskList.addEventListener('click', handleListClick);

    // Initial load
    fetchAndRenderTasks();
});