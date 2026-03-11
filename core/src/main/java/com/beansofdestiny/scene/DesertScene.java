package com.beansofdestiny.scene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.beansofdestiny.npcs.Enemy;
import com.beansofdestiny.entity.player.Player;
import com.beansofdestiny.tilemap.TileMap;

public class DesertScene extends GameScene {

    private static final float WIDTH = 600;
    private static final float HEIGHT = 300;

    public DesertScene() {
        super(WIDTH, HEIGHT);
    }

    @Override
    public void create(SpriteBatch batch, OrthographicCamera camera) {
        FitViewport viewport = new FitViewport(320, 180, camera);
        stage = new Stage(viewport, batch);

        tileMap = new TileMap(new Texture(Gdx.files.internal("desert.png")), 38, 19);

        stage.addActor(new Enemy(100, 50, 16));
        stage.addActor(new Enemy(300, 150, 16));
    }

    @Override
    public SceneTransition checkTransitions(float delta) {
        Player player = findPlayer();
        if (player == null) return null;

        float px = player.getX();

        if (px < 0) {
            return new SceneTransition("home", Direction.EAST);
        }

        return null;

    }

    @Override
    public void render(SpriteBatch batch, OrthographicCamera camera) {
        stage.getViewport().apply();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        tileMap.draw(batch);
        batch.end();

        stage.draw();
    }

    @Override
    public void dispose() {
        for (Actor actor : stage.getActors()) {
            if (actor instanceof Enemy) {
                ((Enemy) actor).dispose();
            }
        }
        stage.dispose();
        tileMap.dispose();
    }
}
