package decorator;

import models.Student;

public class TelepathyDecorator extends StudentDecorator {
    public TelepathyDecorator(Student student) {
        super(student);
    }

    @Override
    public void showPowers() {
        super.showPowers();
        System.out.println(getName() + " активира телепатия!");
    }
}
