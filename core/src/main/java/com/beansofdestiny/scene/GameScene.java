package com.beansofdestiny.scene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Disposable;
import com.beansofdestiny.entity.ColliderDebugRenderer;
import com.beansofdestiny.entity.Entity;
import com.beansofdestiny.entity.player.Player;
import com.beansofdestiny.tilemap.TileMap;

public abstract class GameScene implements Disposable {

    protected Stage stage;
    protected TileMap tileMap;

    private final float sceneWidth;
    private final float sceneHeight;

    protected ColliderDebugRenderer debugRenderer = new ColliderDebugRenderer();

    protected OrthographicCamera camera;

    public GameScene(float sceneWidth, float sceneHeight) {
        this.sceneWidth = sceneWidth;
        this.sceneHeight = sceneHeight;
    }

    public void initInput() {
        InputMultiplexer multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(new InputAdapter() {
            @Override
            public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.M) {
                    System.out.println("Turning on collider debug");
                    debugRenderer.toggle();
                    return true;
                }
                return false;
            }
        });


        multiplexer.addProcessor(stage);
        Gdx.input.setInputProcessor(multiplexer);
    }

    public SceneTransition update(float delta) {
        stage.act(delta);
        stage.getActors().sort((a, b) -> {
            float ay = (a instanceof Entity) ? ((Entity) a).getSortY() : a.getY();
            float by = (b instanceof Entity) ? ((Entity) b).getSortY() : b.getY();
            int cmp = Float.compare(by, ay);
            if (cmp != 0) return cmp;
            return Float.compare(a.getX(), b.getX());
        });
        return checkTransitions(delta);
    }

    public abstract void create(SpriteBatch batch, OrthographicCamera camera);
    public abstract SceneTransition checkTransitions(float delta);
    public abstract void render(SpriteBatch batch, OrthographicCamera camera);

    protected Player findPlayer() {
        for (Actor actor : stage.getActors()) {
            if (actor instanceof Player) return (Player) actor;
        }
        return null;
    }

    public Stage getStage() {
        return this.stage;
    }

    public float getSceneWidth() {
        return this.sceneWidth;
    }

    public float getSceneHeight() {
        return this.sceneHeight;
    }
}
