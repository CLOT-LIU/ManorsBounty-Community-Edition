package com.besson.manors_bounty.client.connected;

public class FullCTType {
    public static final int SHEET_SIZE = 8;

    public static int getTextureIndex(boolean up, boolean down, boolean left, boolean right, boolean topLeft, boolean topRight, boolean bottomLeft, boolean bottomRight) {
        int tileX = 0;
        int tileY = 0;
        int borders = (!up ? 1 : 0) + (!down ? 1 : 0) + (!left ? 1 : 0) + (!right ? 1 : 0);
        if (up) {
            ++tileX;
        }
        if (down) {
            tileX += 2;
        }
        if (left) {
            ++tileY;
        }
        if (right) {
            tileY += 2;
        }
        if (borders == 0) {
            if (topRight) {
                ++tileX;
            }
            if (topLeft) {
                tileX += 2;
            }
            if (bottomRight) {
                tileY += 2;
            }
            if (bottomLeft) {
                ++tileY;
            }
        }
        if (borders == 1) {
            if (!right && (topLeft || bottomLeft)) {
                tileY = 4;
                tileX = -1 + (bottomLeft ? 1 : 0) + (topLeft ? 1 : 0) * 2;
            }
            if (!left && (topRight || bottomRight)) {
                tileY = 5;
                tileX = -1 + (bottomRight ? 1 : 0) + (topRight ? 1 : 0) * 2;
            }
            if (!down && (topLeft || topRight)) {
                tileY = 6;
                tileX = -1 + (topLeft ? 1 : 0) + (topRight ? 1 : 0) * 2;
            }
            if (!up && (bottomLeft || bottomRight)) {
                tileY = 7;
                tileX = -1 + (bottomLeft ? 1 : 0) + (bottomRight ? 1 : 0) * 2;
            }
        }
        if (borders == 2 && (up && left && topLeft || down && left && bottomLeft || up && right && topRight || down && right && bottomRight)) {
            tileX += 3;
        }
        return tileX + 8 * tileY;
    }
}

