package com.beansofdestiny.entity.items.plants;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Timer;
import com.beansofdestiny.entity.Entity;

public class Plant extends Entity {

    private TextureRegion currentRegion;
    private boolean bloomed = false;

    public Plant(String id, TextureRegion seedRegion, TextureRegion bloomedRegion, float x, float y) {
        super(id);
        this.currentRegion = seedRegion;

        setBounds(x, y, seedRegion.getRegionWidth(), seedRegion.getRegionHeight());

        Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                currentRegion = bloomedRegion;
                bloomed = true;
            }
        }, 10f);
    }

    public boolean isBloomed() {
        return bloomed;
    }

    @Override
    public float getSortY() {
        return Float.MAX_VALUE;
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        batch.draw(currentRegion, getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void dispose() {

    }
}
