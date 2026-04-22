const BASE_URL = "http://localhost:8080/tasks";

async function addTask() {
    const title = document.getElementById("title").value;
    const description = document.getElementById("description").value;
    const priority = document.getElementById("priority").value;

    const task = {
        title: title,
        description: description,
        priority: priority,
        completed: false
    };

    await fetch(BASE_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(task)
    });

    clearInputs();
    loadTasks();
}

async function loadTasks() {
    const res = await fetch(BASE_URL);
    const tasks = await res.json();

    displayTasks(tasks);
}

async function loadPriorityTasks() {
    const res = await fetch(BASE_URL + "/priority");
    const tasks = await res.json();

    displayTasks(tasks);
}

async function deleteTask(id) {
    await fetch(BASE_URL + "/" + id, {
        method: "DELETE"
    });

    loadTasks();
}

async function undoDelete() {
    await fetch(BASE_URL + "/undo", {
        method: "POST"
    });

    loadTasks();
}

function displayTasks(tasks) {
    const list = document.getElementById("taskList");
    list.innerHTML = "";

    tasks.forEach(task => {
        const div = document.createElement("div");

        // Assign class based on priority
        let priorityClass = "";
        if (task.priority === "HIGH") priorityClass = "high";
        else if (task.priority === "MEDIUM") priorityClass = "medium";
        else priorityClass = "low";

        div.className = "task " + priorityClass;

        div.innerHTML = `
            <h3>${task.title}</h3>
            <p>${task.description}</p>
            <p><b>Priority:</b> ${task.priority}</p>
            <button class="delete-btn" onclick="deleteTask(${task.id})">Delete</button>
        `;

        list.appendChild(div);
    });
}


function clearInputs() {
    document.getElementById("title").value = "";
    document.getElementById("description").value = "";
}