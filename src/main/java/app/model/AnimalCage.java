package app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import java.util.Timer;

@Component
public class AnimalCage {

    private final Animal animal;
    private final Timer timer;

    @Autowired
    public AnimalCage(@Qualifier("dog") Animal animal, Timer timer) {
        this.animal = animal;
        this.timer = timer;
    }

    public void performAction() {
        animal.makeSound();
        System.out.println("Timer: " + timer);
        System.out.println("Current time: " + System.currentTimeMillis());
    }

    public Animal getAnimal() {
        return animal;
    }
    public long getTimer() {
        return System.currentTimeMillis();
    }
    public Timer getTimerBean() {
        return timer;
    }
}