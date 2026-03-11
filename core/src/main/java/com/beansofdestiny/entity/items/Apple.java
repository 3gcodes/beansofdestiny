package com.beansofdestiny.entity.items;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class Apple extends Actor {

    private final Texture texture;
    private final Animation<TextureRegion> animation;
    private float stateTime;

    public Apple(Texture texture, float x, float y) {
        this.texture = texture;

        TextureRegion[][] split = TextureRegion.split(texture, texture.getWidth() / 4, texture.getHeight());
        animation = new Animation<>(0.15f, split[0]);
        animation.setPlayMode(Animation.PlayMode.LOOP);

        setBounds(x, y, split[0][0].getRegionWidth(), split[0][0].getRegionHeight());
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        stateTime += delta;
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(animation.getKeyFrame(stateTime), getX(), getY(), getWidth(), getHeight());
    }

    public void dispose() {
        texture.dispose();
    }
}
