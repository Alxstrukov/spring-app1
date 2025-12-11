package by.strukov.springcourse;

import jakarta.annotation.PreDestroy;

public class PatriotMusic implements Music {

    @PreDestroy
    public void doMyInit(){
        System.out.println("Мой инит метод для проверки его работы");
    }

    @Override
    public String getSong() {
        return "Татьяна Картукова - Матушка земля";
    }
}
