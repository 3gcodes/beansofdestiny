package com.beansofdestiny.scene;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.beansofdestiny.entity.player.Player;
import com.beansofdestiny.ui.HudStage;

public class SceneManager implements Disposable {

    private final SpriteBatch batch;
    private final OrthographicCamera camera;
    private final FitViewport viewport;
    private final Player player;
    private final HudStage hudStage;

    private GameScene currentScene;

    private Music titleMusic;
    private float musicFadeElasped = 0;

    public SceneManager(Music titleMusic) {
        camera = new OrthographicCamera();
        viewport = new FitViewport(320, 180, camera);
        batch = new SpriteBatch();
        player = new Player(new Texture(Gdx.files.internal("player.png")), 0, 0);
        this.titleMusic = titleMusic;

        Texture homeSpritesheet = new Texture(Gdx.files.internal("home.png"));
        hudStage = new HudStage(homeSpritesheet);
    }

    private GameScene createScene(String sceneId) {
        switch (sceneId) {
        case "home":
            return new HomeScene();
        case "desert":
            return new DesertScene();
        default:
            throw new IllegalArgumentException("Unknown scene: " + sceneId);
        }
    }

    @Override
    public void dispose() {
        if (currentScene != null) {
            currentScene.dispose();
        }
        player.dispose();
        hudStage.dispose();
        batch.dispose();
    }

    private void positionPlayer(Direction entryDirection) {
        float w = currentScene.getSceneWidth();
        float h = currentScene.getSceneHeight();
        float pw = player.getWidth();
        float ph = player.getHeight();
        float margin = 4f;

        switch (entryDirection) {
        case WEST:
            player.setPosition(margin, h / 2f - ph / 2f);
            break;
        case EAST:
            player.setPosition(w - pw - margin, h / 2f - ph / 2f);
            break;
        case SOUTH:
            player.setPosition(w / 2f - pw / 2f, margin);
            break;
        case NORTH:
            player.setPosition(w / 2f - pw / 2f, h - ph - margin);
        }

        camera.position.set(player.getX() + pw / 2f, player.getY() + ph / 2f, 0);
        camera.update();
    }

    public void render() {
        currentScene.render(batch, camera);
        hudStage.getViewport().apply();
        hudStage.act(Gdx.graphics.getDeltaTime());
        hudStage.draw();
    }

    public void resize(int width, int height) {
        viewport.update(width, height);
        hudStage.resize(width, height);
    }

    public void setScene(GameScene scene, Direction entryDirection) {
        if (currentScene != null) {
            player.remove();
            currentScene.dispose();
        }

        currentScene = scene;
        currentScene.create(batch, camera);
        currentScene.initInput();

        positionPlayer(entryDirection);
        player.setSceneBounds(scene.getSceneWidth(), scene.getSceneHeight());

        currentScene.getStage().addActor(player);
        // player.setZIndex(Integer.MAX_VALUE);
    }

    public void update(float delta) {
        SceneTransition transition = currentScene.update(delta);
        if (transition != null) {
            GameScene nextScene = createScene(transition.targetSceneId);
            setScene(nextScene, transition.entryDirection);
        }

        if (titleMusic != null && titleMusic.isPlaying()) {
            musicFadeElasped += delta;
            float volume = 1f - (musicFadeElasped / 10f); // 1.0 -> 0.0 over 10s
            if (volume <= 0f) {
                titleMusic.stop();
                titleMusic.dispose();
                titleMusic = null;
            } else {
                titleMusic.setVolume(volume);
            }

        }
    }
}
