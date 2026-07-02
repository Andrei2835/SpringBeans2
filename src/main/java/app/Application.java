package app;

import app.config.AppConfig;
import app.model.AnimalCage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.util.Timer;

public class Application {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        AnimalCage cage = context.getBean(AnimalCage.class);

        for (int i = 0; i < 3; i++) {
            System.out.println("--- Вызов #" + (i + 1) + " ---");
            cage.performAction();
        }

        Timer timerFromContext = context.getBean(Timer.class);

        System.out.println("\n=== Проверка singleton-скоупа ===");
        System.out.println("Timer из AnimalCage: " + cage.getTimerBean());
        System.out.println("Timer из контекста:  " + timerFromContext);
        System.out.println("Это один и тот же объект? " + (timerFromContext == cage.getTimerBean()));

        context.close();
    }
}
