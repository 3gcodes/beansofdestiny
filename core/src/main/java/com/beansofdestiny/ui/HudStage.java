package com.beansofdestiny.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class HudStage extends Stage {

    private static final int TILE_SIZE = 16;
    private static final int SLOT_SIZE = 40;
    private static final int SLOT_COUNT = 5;
    private static final int SLOT_PADDING = 4;

    private final Table bar;

    public HudStage(Texture spritesheet) {
        super(new ScreenViewport());

        TextureRegion[][] tiles = TextureRegion.split(spritesheet, TILE_SIZE, TILE_SIZE);
        TextureRegion slotRegion = tiles[3][0];

        bar = new Table();
        // bar.setDebug(true);

        for (int i = 0; i < SLOT_COUNT; i++) {
            Table slot = new Table();
            slot.setBackground(new TextureRegionDrawable(slotRegion));
            bar.add(slot).size(SLOT_SIZE).pad(SLOT_PADDING);
        }
        bar.pack();
        addActor(bar);
        getViewport().update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        positionBar();

    }

    public void resize(int width, int height) {
        getViewport().update(width, height, true);
        positionBar();
    }

    private void positionBar() {
        bar.setPosition((getWidth() - bar.getWidth()) / 2f, 10);
    }
}
