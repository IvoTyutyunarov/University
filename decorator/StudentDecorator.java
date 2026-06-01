package decorator;

import models.Student;
import models.StudentType;

public abstract class StudentDecorator implements Student {
    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public String getName() {
        return student.getName();
    }

    @Override
    public StudentType getType() {
        return student.getType();
    }

    @Override
    public void arrive() {
        student.arrive();
    }

    @Override
    public void showPowers() {
        student.showPowers();
    }
}
