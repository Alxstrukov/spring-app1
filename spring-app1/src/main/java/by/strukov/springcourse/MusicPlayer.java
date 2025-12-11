package by.strukov.springcourse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class MusicPlayer {
    //    private List<Music> musicList = new ArrayList<>();
//    private String name;
//    private Integer volume;
//    private Music music;
    @Autowired
    @Qualifier("classicalMusic")
    private Music music1;
    @Autowired
    @Qualifier("rockMusic")
    private Music music2;

    /*@Autowired
    public MusicPlayer(Music music) {
        this.music = music;
    }*/


    public void playMusic(GenresMusic genre) {
        switch (genre) {
            case CLASSICAL -> System.out.println(music1.getSong());
            case ROCK -> System.out.println(music2.getSong());
        }


//        System.out.println("Воспроизводится: " + music.getSong());
        /*for (Music music : musicList) {
            System.out.println("Воспроизодится: " + music.getSong());
        }*/
    }

    public String getNamePlayingMusic() {
        return "Playing: " + music1.getSong() + ", " + music2.getSong();
    }
}
