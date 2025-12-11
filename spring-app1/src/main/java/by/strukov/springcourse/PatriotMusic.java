package by.strukov.springcourse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class PatriotMusic implements Music {
    @Override
    public String getSong() {
        return "Татьяна Картукова - Матушка земля";
    }
}
