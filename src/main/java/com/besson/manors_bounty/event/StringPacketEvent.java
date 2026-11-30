package com.besson.manors_bounty.event;

import net.minecraft.world.entity.Entity;
import net.minecraftforge.eventbus.api.Event;

public class StringPacketEvent
extends Event {
    private final String msg;
    private final Entity entity;

    public StringPacketEvent(String msg, Entity entity) {
        this.msg = msg;
        this.entity = entity;
    }

    public String getMsg() {
        return this.msg;
    }

    public Entity getEntity() {
        return this.entity;
    }
}

