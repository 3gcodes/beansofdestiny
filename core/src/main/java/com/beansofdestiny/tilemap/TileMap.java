package com.beansofdestiny.tilemap;

import java.util.Random;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class TileMap {

    private final Texture tilesheet;
    private final TextureRegion[][] tiles;
    private final int[][] tileMap;
    private final int cols;
    private final int rows;
    private final int TILE_SIZE = 16;

    public TileMap(Texture tilesheet, int widthInTiles, int heightInTiles) {
        this.tilesheet = tilesheet;
        this.cols = widthInTiles;
        this.rows = heightInTiles;
        tiles = TextureRegion.split(tilesheet, TILE_SIZE, TILE_SIZE);
        Random random = new Random();
        tileMap = new int[rows][cols];
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                tileMap[y][x] = random.nextInt(2) * 2 + random.nextInt(2);
            }
        }
    }

    public void draw(SpriteBatch batch) {
        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                int encoded = tileMap[y][x];
                int row = encoded / 4;
                int col = encoded % 4;
                batch.draw(tiles[row][col], x * TILE_SIZE, y * TILE_SIZE);
            }
        }
    }

    public void setTile(int tileX, int tileY, int encoded) {
        if (tileX >= 0 && tileX < cols && tileY >= 0 && tileY < rows) {
            tileMap[tileY][tileX] = encoded;
        }
    }

    public int getTile(int tileX, int tileY) {
        if (tileX >= 0 && tileX < cols && tileY >= 0 && tileY < rows) {
            return tileMap[tileY][tileX];
        }
        return -1;
    }

    public TextureRegion getTileRegion(int row, int col) {
        return tiles[row][col];
    }

    public int getTileSize() {
        return TILE_SIZE;
    }

    public TextureRegion[][] getTiles() {
        return tiles;
    }

    public void dispose() {
        tilesheet.dispose();
    }
}
