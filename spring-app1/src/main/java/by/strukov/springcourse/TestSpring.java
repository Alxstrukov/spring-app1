package by.strukov.springcourse;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestSpring {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(
                "applicationContext.xml");

       /* Music music = context.getBean("musicBean", Music.class);
        MusicPlayer player = new MusicPlayer(music);
        player.playMusic();*/

        /*MusicPlayer player = context.getBean("musicPlayer", MusicPlayer.class);
        System.out.println(player.getName());
        System.out.println(player.getVolume());
        player.playMusic();
        context.close();*/
        /*MusicPlayer mp = context.getBean("musicPlayer", MusicPlayer.class);
        mp.playMusic();*/


        /*Computer computer = context.getBean("computer", Computer.class);
        System.out.println(computer);
        context.close();*/

        MusicPlayer player = context.getBean("musicPlayer", MusicPlayer.class);
        player.playMusic(GenresMusic.ROCK);
        context.close();
    }
}
