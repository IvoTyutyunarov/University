package singleton;

import factory.TaskFactory;
import models.Student;
import tasks.Task;
import java.util.List;

public class University {
    private static University instance;

    private University() {}

    public static University getInstance() {
        if (instance == null) {
            instance = new University();
        }
        return instance;
    }

    public void startExam(List<Student> students) {
        System.out.println("\n--- Контролното започва ---");
        for (Student student : students) {
            System.out.println("\nСистемата сканира: " + student.getName());
            Task task = TaskFactory.createTask(student.getType());
            task.solve();
            student.showPowers();
        }
    }
}
