const tasks = []; 
let idCounter = 1; 
let running = true; 

console.log("--- Task Manager Console ---");

while (running) {
    const action = prompt("Escoje una acción: añadir / completar / listar / salir").toLowerCase();

    switch (action) {
        case 'añadir':
            const title = prompt("Task title:");
            if (title) {
               
                const newTask = {
                    id: idCounter++, 
                    title: title,    
                    done: false      
                };
                tasks.push(newTask);
                console.log(`Task added: "${title}" (ID: ${newTask.id})`);
            }
            break;

        case 'completar':
            const idToComplete = parseInt(prompt("Enter the ID of the task to complete:"));
            let found = false;
            
            for (const task of tasks) {
                if (task.id === idToComplete) {
                    task.done = true; 
                    console.log(`Task "${task.title}" marked as completed.`);
                    found = true;
                    break;
                }
            }
            if (!found) console.error("Error: Task ID not found.");
            break;

        case 'listar':
            console.log("\n--- TASK LIST ---");
            if (tasks.length === 0) {
                console.log("The list is empty.");
            } else {
                
                for (const task of tasks) {
                    const status = task.done ? "[X] DONE" : "[ ] TODO";
                    console.log(`${status} ID: ${task.id} - ${task.title}`);
                }
            }
            break;

        case 'salir':
            running = false;
            console.log("Exiting program...");
            break;

        default:
            console.error("Invalid action. Please try again.");
    }
}