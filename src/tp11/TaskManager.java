package tp11;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    public static void main(String[] args) {

        List<Task> tasks = new ArrayList<>();

        // Ajouter des tâches
        tasks.add(new Task("Apprendre Java Collections"));
        tasks.add(new Task("Faire les courses"));

        // Marquer la première tâche comme terminée
        tasks.get(0).setCompleted(true);

        // Afficher les tâches
        System.out.println("Liste des tâches :");

        for (Task t : tasks) {
            System.out.println(t);
        }
    }
}
