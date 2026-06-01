import decorator.*;
import models.*;
import strategy.*;
import singleton.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Student s1 = new RegularStudent("Иван (Вундеркинд)", StudentType.WUNDERKIND, new TeleportStrategy());
        s1 = new HyperConcentrationDecorator(s1);
        s1 = new FastWritingDecorator(s1);

        Student s2 = new RegularStudent("Георги (Фитнес маниак)", StudentType.FITNESS_MANIAC, new RunAndSkipStrategy());

        Student s3 = new RegularStudent("Петър (Калитко)", StudentType.KALITKO, new SleepInBusStrategy());
        s3 = new TelepathyDecorator(s3);

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println("--- Пристигане на студентите ---");
        for (Student student : students) {
            student.arrive();
        }

        University university = University.getInstance();
        university.startExam(students);
    }
}
