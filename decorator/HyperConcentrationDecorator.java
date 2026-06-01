package decorator;

import models.Student;

public class HyperConcentrationDecorator extends StudentDecorator {
    public HyperConcentrationDecorator(Student student) {
        super(student);
    }

    @Override
    public void showPowers() {
        super.showPowers();
        System.out.println(getName() + " активира свръхконцентрация!");
    }
}
