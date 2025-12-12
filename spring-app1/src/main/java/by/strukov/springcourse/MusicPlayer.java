package by.strukov.springcourse;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;


@AllArgsConstructor
@Data
public class MusicPlayer {
    @Value("AIMP 3.0")
    private String name;
    @Value("78")
    private Integer volume;
    private List<Music> musics;

    public MusicPlayer(List<Music> musics) {
        this.musics = musics;
    }

    public void playMusic() {
        System.out.println(musics.get(new Random().nextInt(0, 3)).getSong());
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
