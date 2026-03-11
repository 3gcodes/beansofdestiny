package com.beansofdestiny.entity.items.plants;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.beansofdestiny.entity.EntityIds;

public class Tulip extends Plant {

    public Tulip(TextureRegion[][] tiles, float x, float y) {
        super(EntityIds.TULIP, tiles[3][1], tiles[3][2], x, y);
    }
}
