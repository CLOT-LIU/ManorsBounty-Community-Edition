package com.besson.manors_bounty.client.connected;

import com.besson.manors_bounty.client.connected.SpriteShiftEntry;

public class CTSpriteShiftEntry
extends SpriteShiftEntry {
    private final int sheetSize;

    public CTSpriteShiftEntry(int sheetSize) {
        this.sheetSize = sheetSize;
    }

    public int getSheetSize() {
        return this.sheetSize;
    }

    public float getTargetU(float localU, int index) {
        float uOffset = index % this.sheetSize;
        return this.getTarget().getU((double)((CTSpriteShiftEntry.getUnInterpolatedU(this.getOriginal(), localU) + uOffset * 16.0f) / (float)this.sheetSize));
    }

    public float getTargetV(float localV, int index) {
        float vOffset = index / this.sheetSize;
        return this.getTarget().getV((double)((CTSpriteShiftEntry.getUnInterpolatedV(this.getOriginal(), localV) + vOffset * 16.0f) / (float)this.sheetSize));
    }
}

