package factory;

import models.StudentType;
import tasks.*;

public class TaskFactory {
    public static Task createTask(StudentType type) {
        switch (type) {
            case WUNDERKIND: return new FunTask();
            case FITNESS_MANIAC: return new IncomprehensibleTask();
            case KALITKO: return new EasyTask();
            default: throw new IllegalArgumentException();
        }
    }
}
