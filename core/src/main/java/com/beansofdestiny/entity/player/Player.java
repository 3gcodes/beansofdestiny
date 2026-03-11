package com.beansofdestiny.entity.player;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.beansofdestiny.entity.Collider;
import com.beansofdestiny.entity.items.Apple;

public class Player extends Actor {

    private final Texture texture;
    private final float SPEED = 100f;
    private final Rectangle bounds = new Rectangle();
    private final Rectangle otherBounds = new Rectangle();
    private float sceneBoundsWidth;
    private float sceneBoundsHeight;

    private final Collider collider;

    public Player(Texture texture, float x, float y) {
        this.texture = texture;

        setBounds(x, y, texture.getWidth(), texture.getHeight());

        this.collider = new Collider(this, 4f, 0f, 8f, 6f);
    }

    public void setSceneBounds(float width, float height) {
        this.sceneBoundsWidth = width;
        this.sceneBoundsHeight = height;
    }

    public Collider getCollider() {
        return collider;
    }

    @Override
    public void act(float delta) {
        super.act(delta);

        float dx = 0;
        float dy = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            dy += SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            dy -= SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            dx -= SPEED * delta;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            dx = SPEED * delta;
        }

        moveBy(dx, 0);
        if (collidesWithOthers()) {
            moveBy(-dx, 0);
        }
        moveBy(0, dy);
        if (collidesWithOthers()) {
            moveBy(0, -dy);
        }

        for (int i = getStage().getActors().size - 1; i >= 0; i--) {
            Actor actor = getStage().getActors().get(i);
            if (actor instanceof Apple) {
                otherBounds.set(actor.getX(), actor.getY(), actor.getWidth(), actor.getHeight());
                bounds.set(getX(), getY(), getWidth(), getHeight());
                if (bounds.overlaps(otherBounds)) {
                    ((Apple) actor).dispose();
                    actor.remove();
                }
            }
        }

        Camera camera = getStage().getCamera();
        float targetX = getX() + getWidth() / 2;
        float targetY = getY() + getHeight() / 2;
        float lerp = 3f * delta;

        camera.position.x += (targetX - camera.position.x) * lerp;
        camera.position.y += (targetY - camera.position.y) * lerp;

        // clamp camera to scene bounds
        float halfViewW = camera.viewportWidth / 2f;
        float halfViewH = camera.viewportHeight / 2f;
        camera.position.x = Math.max(halfViewW, Math.min(sceneBoundsWidth - halfViewW, camera.position.x));
        camera.position.y = Math.max(halfViewH, Math.min(sceneBoundsHeight - halfViewH, camera.position.y));


        camera.update();


    }

    private boolean collidesWithOthers() {
        Stage stage = getStage();
        if (stage == null) {
            return false;
        }

        collider.getBounds(bounds);

        for (Actor actor : stage.getActors()) {
            if (actor == this) continue;

            Collider other = Collider.get(actor);
            if (other == null) continue;
            // if (actor instanceof Apple) continue;
            other.getBounds(otherBounds);
            if (bounds.overlaps(otherBounds)) {
                return true;
            }
        }

        return false;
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
