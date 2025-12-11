package by.strukov.springcourse;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Data
@Scope("prototype")
public class MusicPlayer {
    @Value("aimp v3.0")
    private String name;
    @Value("75")
    private Integer volume;
    @Autowired
    @Qualifier("classicalMusic")
    private Music music1;
    @Autowired
    @Qualifier("rockMusic")
    private Music music2;

    public void playMusic(GenresMusic genre) {
        switch (genre) {
            case CLASSICAL -> System.out.println(music1.getSong());
            case ROCK -> System.out.println(music2.getSong());
        }
    }

    public String getNamePlayingMusic() {
        return "Playing: " + music1.getSong() + ", " + music2.getSong();
    }

    @PostConstruct
    private void doMyInit(){
        System.out.println("Мой init метод для проверки его работы");
    }

    @PreDestroy
    private void doMyDestroy(){
        System.out.println("Мой destroy метод для проверки его работы");
    }
}
