package by.strukov.springcourse;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@Data
public class ClassicalMusic implements Music {
    private List<String> songs;

    public ClassicalMusic() {
        songs = new ArrayList<>(3);
        fillListSongs();
    }

    private void fillListSongs() {
        songs.add("П.И. Чайковский - Щелкунчик");
        songs.add("А.С. Грибоедов - Вальс ми минор");
        songs.add("Михаил Глинка - \"Руслан и Людмила\"");
    }

    @Override
    public String getSong() {
        Integer randomSongIndex = new Random().nextInt(0, 3);
        return songs.get(randomSongIndex);
//        return "П.И. Чайковский - Щелкунчик";
    }
}
