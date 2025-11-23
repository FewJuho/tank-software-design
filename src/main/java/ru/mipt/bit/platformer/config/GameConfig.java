package ru.mipt.bit.platformer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.GridPoint2;

@Configuration
@ComponentScan("ru.mipt.bit.platformer")
public class GameConfig {

    @Bean
    public Batch batch() {
        return new SpriteBatch();
    }

    @Bean
    public float movementSpeed() {
        return 0.4f;
    }

    @Bean
    @Scope("prototype")
    public GridPoint2 playerStartPosition() {
        return new GridPoint2(1, 1);
    }
}