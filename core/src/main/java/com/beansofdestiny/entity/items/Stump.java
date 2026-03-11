package com.beansofdestiny.entity.items;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.beansofdestiny.entity.Collider;

public class Stump extends Actor {
    private final Texture texture;

    private final Collider collider;

    public Stump(Texture texture, float x, float y) {
        this.texture = texture;

        setBounds(x, y, texture.getWidth(), texture.getHeight());

        this.collider = new Collider(this, 3f, 0f, 10f, 10f);
    }

    public Collider getCollider() {
        return collider;
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(texture, getX(), getY(), getWidth(), getHeight());
    }

    public void dispose() {
        collider.remove();
        texture.dispose();
    }
}
