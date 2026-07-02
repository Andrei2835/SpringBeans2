package app.model;

import org.springframework.stereotype.Component;

@Component
public class Cat {
    @Override
    public String toString() {
        String s = "Im a Cat";
        return s;
    }
}
