package decorator;

import models.Student;

public class FastWritingDecorator extends StudentDecorator {
    public FastWritingDecorator(Student student) {
        super(student);
    }

    @Override
    public void showPowers() {
        super.showPowers();
        System.out.println(getName() + " активира бързопис!");
    }
}
