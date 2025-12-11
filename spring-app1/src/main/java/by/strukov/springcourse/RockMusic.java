package by.strukov.springcourse;

import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
@Data
public class RockMusic implements Music {
    private List<String> songs;

    public RockMusic() {
        songs = new ArrayList<>(3);
        fillListSongs();
    }

    private void fillListSongs() {
        songs.add("Кино - Кукушка");
        songs.add("Кино - Песня без слов");
        songs.add("Кино - Атаман");
    }

    @Override
    public String getSong() {
        Integer randomSongIndex = new Random().nextInt(0,3);
        return songs.get(randomSongIndex);
//        return "Цой - Атаман";
    }

}
