package com.beansofdestiny.entity;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.ObjectMap;

public class Collider {
    private final Actor owner;
    private float offsetX, offsetY;
    private float width, height;

    private static final ObjectMap<Actor, Collider> colliders = new ObjectMap<>();

    public Collider(Actor owner, float offsetX, float offsetY, float width, float height) {
        this.owner = owner;
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.width = width;
        this.height = height;
        colliders.put(owner, this);
    }

    public static Collider get(Actor actor) {
        return colliders.get(actor);
    }

    public void remove() {
        colliders.remove(owner);
    }

    public Rectangle getBounds(Rectangle out) {
        return out.set(owner.getX() + offsetX, owner.getY() + offsetY, width, height);
    }
}
