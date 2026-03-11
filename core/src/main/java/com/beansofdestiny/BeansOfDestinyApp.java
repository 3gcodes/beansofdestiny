package com.beansofdestiny;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.beansofdestiny.scene.Direction;
import com.beansofdestiny.scene.HomeScene;
import com.beansofdestiny.scene.SceneManager;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class BeansOfDestinyApp extends ApplicationAdapter {

    private enum State { TITLE, GAME }
    private State state = State.TITLE;
    private SpriteBatch titleBatch;
    private Texture titleTexture;
    private OrthographicCamera titleCamera;
    private FitViewport titleViewport;
    private float elapsed = 0f;
    private float alpha = 1f;
    private SceneManager sceneManager;
    private Music titleMusic;

    @Override
    public void create() {
        titleCamera = new OrthographicCamera();
        titleViewport = new FitViewport(320, 180, titleCamera);
        // move camera from default 0,0 position to center image
        titleCamera.position.set(160, 90, 0);
        titleCamera.update();
        titleBatch = new SpriteBatch();
        titleTexture = new Texture(Gdx.files.internal("title.png"));
        titleMusic = Gdx.audio.newMusic(Gdx.files.internal("title.mp3"));
        titleMusic.setVolume(1f);
        titleMusic.play();
        // sceneManager = new SceneManager();
        // sceneManager.setScene(new HomeScene(), Direction.SOUTH);
    }

    @Override
    public void resize(int width, int height) {
        if (state == State.TITLE) {
            titleViewport.update(width, height);
        } else {
            sceneManager.resize(width, height);
        }
    }

    @Override
    public void pause() {
        super.pause();
    }

    @Override
    public void resume() {
        super.resume();
    }

    @Override
    public void dispose() {
        if (state == State.TITLE) {
            titleTexture.dispose();
        } else {
            sceneManager.dispose();
        }

    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (state == State.TITLE) {
            renderTitle(delta);
        } else {
            sceneManager.update(delta);
            sceneManager.render();
        }
    }

    private void renderTitle(float delta) {
        elapsed += delta;

        // Start fading during the last second (4s to 5s)
        if (elapsed >= 4f) {
            alpha = 1f - (elapsed - 4f);  // goes from 1.0 → 0.0
        }

        // Transition to game after 5 seconds
        if (elapsed >= 5f) {
            titleTexture.dispose();
            titleBatch.dispose();

            sceneManager = new SceneManager(titleMusic);
            sceneManager.setScene(new HomeScene(), Direction.SOUTH);
            state = State.GAME;
            return;
        }

        titleViewport.apply();
        titleBatch.setProjectionMatrix(titleCamera.combined);
        titleBatch.begin();
        titleBatch.setColor(1, 1, 1, alpha);
        titleBatch.draw(titleTexture, 0, 0, 320, 180);
        titleBatch.end();
    }
}
